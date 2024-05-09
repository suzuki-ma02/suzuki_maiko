import React, {Component} from 'react';
import ChatHeader from "./components-page/ChatHeader";
import ChatBody from "./components-page/ChatBody";
import ChatFooter from "./components-page/ChatFooter";
import ChatPrivacy from "./components-page/ChatPrivacy";

export default class AppPage extends Component {
	constructor(props) {
		super(props);
		this.state = {
			messages: [{isBot: true, content: Liferay.Language.get('chat-start-message')}],
			historyChats: props.historyChats,
			currentChatId: null,
			isResizeTextArea: false,
			beforeYTextArea: null,
			beforeHeightTextArea: null,
			topBoxTextArea: null,
			minPageYTextArea: null,
			maxPageYTextArea: null,
			minHeightTextArea: null,
			maxHeightTextArea: 300,
			darkClass: props.darkClass
		};
	}
	
	componentDidMount() {
		if(!this.state.minHeightTextArea) this.setState({minHeightTextArea: this.chatFooter.textArea.clientHeight});
	}
	
	darkLight() {
		const isDark = this.state.darkClass == "chat-dark";
		this.setState({darkClass: isDark ? "" : "chat-dark"});
	}
	
	caculateTokensFromPrompt(messages, encoding) {
		let numTokens = 0;
		for (const message of messages) {
			numTokens += 4; // every message follows <im_start>{role/name}\n{content}<im_end>\n
		    for (const [key, value] of Object.entries(message)) {
		    	numTokens += encoding.encode(value).length;
		    	if (key === "name") numTokens -= 1; // role is always required and always 1 token
		    }
		}
	  		
		return numTokens;
	}
	
	sendMessage(content) {
		const {messages, currentChatId} = this.state;
		const {chatArea} = this.chatBody;
		messages.push({isBot: false, content});
		this.setState({messages});
		chatArea.scrollTop = chatArea.scrollHeight;
		let runningChatId = currentChatId;
		
		if(!runningChatId) {
			new Promise((resolve, reject)=>{
				Liferay.Service(
					'/comture.chat/add-chat-new',
					{
					  userId: themeDisplay.getUserId(),
					  title: content
					}, chatId=>resolve(chatId)
				);
			}).then(chatId=>{
				this.setState({currentChatId: chatId});
				runningChatId = chatId;
				
				Liferay.Service(
					'/comture.message/add-message-new',
					{
						chatId,
						openAiMessageId: 0,
						isBot: true,
						content: Liferay.Language.get('chat-start-message'),
						token: 0
					}, messageId=>{
						if(!messageId) console.error();
						this.sendChat(content, runningChatId);
					}
				);
			});
		}else {
			this.sendChat(content, runningChatId);
		}
	}
	
	async sendChat(content, runningChatId) {
		
		const {chatGptApiKey, endPoint, modelName, chatbotChatContext} = this.props;
		const {messages} = this.state;
		let initMessages;
		
		switch (chatbotChatContext) {
			case 0:
				initMessages = [
					{
						role: "system", //役割
						content: '人工知能として振る舞ってください。'
					},
					{
						role: "assistant", //AIからの回答
						content: Liferay.Language.get('chat-start-message')
					},
					{
						role: "user", // ユーザーからのメッセージ 
						content
					}
				];
				break;
			case 1:
				const {length} = messages;
				if(length >= 4) {
					initMessages = messages.slice(length - 3,length).map(message=>{
						let role;
						if(message.isBot)
							role = "assistant";
						else
							role = "user";
						
						return {role, content: message.content};
					});
				} else {
					initMessages = [
						{
							role: "assistant", //AIからの回答
							content: Liferay.Language.get('chat-start-message')
						},
						{
							role: "user", // ユーザーからのメッセージ 
							content
						}
					];
				}
				
				initMessages.unshift({
					role: "system", //役割
					content: '人工知能として振る舞ってください。'
				});
				break;
			case 2:
				initMessages = messages.map(message=>{
					let role;
					if(message.isBot)
						role = "assistant";
					else
						role = "user";
					
					return {role, content: message.content};
				});
				initMessages.unshift({
					role: "system", //役割
					content: '人工知能として振る舞ってください。'
				});
				break;
		}
		
		const {encodingForModel} = customElements.get("liferay-custom-element");
		const encoding = encodingForModel(modelName);
		const promptTokens = this.caculateTokensFromPrompt(initMessages, encoding);
		
		Liferay.Service(
				'/comture.message/add-message-new',
				{
					chatId: runningChatId,
					openAiMessageId: null, // TODO 
					isBot: false,
					content,
					token: promptTokens
				}, messageId=>{
					if(!messageId) console.error();
					this.refreshHistoryChats();
				}
		);
		
		// リクエストオプション
		const requestOptions = {
				method: "POST",
				headers: {
					"Content-Type": "application/json",
					Authorization: `Bearer ${chatGptApiKey}`
				},
				body: JSON.stringify({
					model: modelName,
					messages: initMessages,
					max_tokens: 700, //レスポンスのトークンの最大数
					stream: true
				})
		};
		
	    // fetch APIを使用してリクエストを送信
		const resp = await fetch(endPoint, requestOptions)
		const reader = resp.body.getReader();
		const decoder = new TextDecoder('utf-8');
		const _this = this;
		let openAiMessageId = null;
		let responseText = "";
		
		messages.push({isBot: true});
		const lastIndex = messages.length - 1;
		const {chatArea} = this.chatBody;
		
		reader.read().then(function process({done, value}) {
			if (done) return;

			const lineStrs = decoder.decode(value)
									.split("\n")
									.filter(line=>line.trim().startsWith("data: ") && line.trim() != "data: [DONE]");
			
			//console.log(lineStrs);
			
			lineStrs.forEach(lineStr=>{
				try{
					const lineJson = JSON.parse(lineStr.slice(6));
					
					if(!lineJson.choices[0].finish_reason) {
						
						if(!openAiMessageId) {
							openAiMessageId = lineJson.id;
						}
						
						const {content} = lineJson.choices[0].delta;
						responseText = responseText.concat(content);
						messages[lastIndex].content = responseText;
						
						const {currentChatId} = _this.state;
						if(runningChatId == currentChatId) {
							_this.setState({messages});
							chatArea.scrollTop = chatArea.scrollHeight;
						}
					}
				}catch(e) {
					console.error(e);
				}
			});
			  
			return reader.read().then(process);
		    
		})
		.catch(console.error)
		.finally(()=>{
			
			const completionTokens = encoding.encode(responseText).length;
			
			Liferay.Service(
				'/comture.message/add-message-new',
				{
					chatId: runningChatId,
					openAiMessageId, //TODO
					isBot: true,
					content: responseText,
					token: completionTokens
				}, messageId=>{
					if(!messageId) console.error();
					this.refreshHistoryChats();
				}
			);
		});
	}
	
	refreshHistoryChats() {
		Liferay.Service(
			'/comture.chat/get-history-chats-new',
			{
				userId: themeDisplay.getUserId()
			}, historyChatsStr=>{
				const historyChats = JSON.parse(historyChatsStr);
				this.setState({
					historyChats
				});
			}
		);
	}

	openDetail(chatId) {
		this.setState({currentChatId: chatId});
		
		Liferay.Service(
			'/comture.message/get-messages-new',
			{
				chatId
			},messagesStr=>{
				const messages = JSON.parse(messagesStr);				
				this.setState({
					messages
				});
				this.chatBody.chatArea.scrollTop = 0;
			}
		);
	}
	
	newChat() {
		this.chatHeader.setState({displayHistory: "none"});
		this.setState({
			messages: [{isBot: true, content: Liferay.Language.get('chat-start-message')}],
			currentChatId: null
		});
		this.chatBody.chatArea.scrollTop = 0;
	}
	
	handleMouseUp() {
		this.setState({
			isResizeTextArea: false
		});
	}
	
	handleMouseMove(event) {
		const {isResizeTextArea} = this.state;
		
		if (isResizeTextArea) {
			this.pauseEvent(event);
			const {beforeYTextArea, beforeHeightTextArea, topBoxTextArea, minPageYTextArea, maxPageYTextArea, maxHeightTextArea, minHeightTextArea} = this.state;
			const {textArea} = this.chatFooter;
			const {pageY} = event;
			let topTemp;
			let heightTemp;
			
			if(pageY >= minPageYTextArea && pageY <= maxPageYTextArea) {
				topTemp = pageY;
				heightTemp = beforeYTextArea - pageY + beforeHeightTextArea - topBoxTextArea;
			}else if(pageY < minPageYTextArea){
				topTemp = minPageYTextArea;
				heightTemp = maxHeightTextArea;
			}else {
				topTemp = maxPageYTextArea;
				heightTemp = minHeightTextArea;
			}

			textArea.style.top = topTemp + 'px';
			textArea.style.height = heightTemp + 'px';
		}
	}
	
	pauseEvent(e) {
		if (e.preventDefault) e.preventDefault();
		if (e.stopPropagation) e.stopPropagation();
		e.cancelBubble = true;
		e.returnValue = false;
		return false;
	}
	
	handleMouseDownTextArea(pageY) {
		const {textArea} = this.chatFooter;
		const {clientHeight} = textArea;
		const absoluteTop = textArea.getBoundingClientRect().top + window.pageYOffset;
		const {maxHeightTextArea, minHeightTextArea} = this.state;
		this.setState({
			isResizeTextArea: true,
			beforeYTextArea: pageY,
			beforeHeightTextArea: clientHeight,
			topBoxTextArea: pageY - absoluteTop,
			minPageYTextArea: absoluteTop + clientHeight - maxHeightTextArea,
			maxPageYTextArea: absoluteTop + clientHeight - minHeightTextArea
		});
	}
	
	render() {
		const {chatTitle, charactorIcon} = this.props;
		const {messages, historyChats, isFull, currentChatId, darkClass} = this.state;
		return (
			<div className="comGPT-page">
				<div className="popup-bg">
					<div className={"popup " + darkClass} ref={c=>this.popup=c}>
						<ChatHeader
							ref={c=>this.chatHeader=c}
							chatTitle = {chatTitle}
							currentChatId = {currentChatId}
							historyChats={historyChats}
							darkClass={darkClass}
							newChat={()=>this.newChat()}
							refreshHistoryChats = {()=>this.refreshHistoryChats()}
							openDetail = {(chatId)=>this.openDetail(chatId)}
							darkLight={()=>this.darkLight()}
						/>
						<ChatBody
							ref={c=>this.chatBody=c}
							charactorIcon={charactorIcon}
							messages={messages}
							darkClass={darkClass}
						/>
						<ChatFooter
							ref={c=>this.chatFooter=c}
							sendMessage = {userInput=>this.sendMessage(userInput)}
							handleMouseDownTextArea = {pageY=>this.handleMouseDownTextArea(pageY)}
							darkClass={darkClass}
						/>
						<ChatPrivacy darkClass={darkClass} />
					</div>
				</div>
			</div>
		)
	}
}