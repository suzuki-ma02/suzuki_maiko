import React, {Component} from 'react';
import ChatHeader from "./components/ChatHeader";
import ChatBody from "./components/ChatBody";
import ChatFooter from "./components/ChatFooter";
import ChatPrivacy from "./components/ChatPrivacy";
import ChatChange from "./components/ChatChange";

export default class App extends Component {
	constructor(props) {
		super(props);
		this.state = {
			messages: [{isBot: true, content: Liferay.Language.get('chat-start-message')}],
			historyChats: props.historyChats,
			currentChatId: null,
			isFull: false,
			isDrag: false,
			isResize: false,
			orginal: null,
			currentChatId: null,
			leftBox: null,
			topBox: null,
			beforeX: null,
			beforeY: null,
			beforeHeight: null,
			beforeWidth: null,
			maxLeft: null,
			maxTop: null,
			maxPageX: null,
			maxPageY: null,
			switchDirection: null,
			width: null,
			height: null,
			top: null,
			left: null,
			isResizeTextArea: false,
			beforeYTextArea: null,
			beforeHeightTextArea: null,
			topBoxTextArea: null,
			minPageYTextArea: null,
			maxPageYTextArea: null,
			minHeightTextArea: null,
			maxHeightTextArea: 350,
			darkClass: props.darkClass
		};
	}
	
	popupChatBot() {
		const {popup, chatFooter} = this;
		popup.parentElement.style.display = 'block';
		popup.style.left = (document.documentElement.clientWidth - popup.offsetWidth) / 2 + 'px';
		if(!this.state.minHeightTextArea) this.setState({minHeightTextArea: chatFooter.textArea.clientHeight});
	}
	
	smallFull() {
		const {popup} = this;
		const {isFull, orginal} = this.state;
	
		if (isFull) {
			popup.style.top = orginal.top;
			popup.style.height = orginal.height;
			popup.style.width = orginal.width;
			popup.style.left = orginal.left;
		} else {
			
			this.setState({orginal: {
				left: popup.offsetLeft + 'px',
				top: popup.offsetTop + 'px',
				height: popup.clientHeight + 'px',
				width: popup.clientWidth + 'px'
			}});
						
			popup.style.left = 0;
			popup.style.top = 0;
			popup.style.height = document.documentElement.clientHeight - 2 + 'px';
			popup.style.width = document.documentElement.clientWidth - 2 + 'px';
		}
			
		this.setState({isFull:!isFull});
	}
	
	darkLight() {
		const isDark = this.state.darkClass == "chat-dark";
		this.setState({darkClass: isDark ? "" : "chat-dark"});
	}
	
	closeChat() {
		const {popup} = this;
		popup.parentElement.style.display = 'none';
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

	handleMoveMouseDown(pageX, pageY) {
		const {popup} = this;
		const maxTop = document.documentElement.clientHeight - popup.offsetHeight;
		const maxLeft = document.documentElement.clientWidth - popup.offsetWidth;
		const topBox = pageY - popup.offsetTop;
		const leftBox = pageX - popup.offsetLeft;
		const isDrag = true;
		this.setState({
			maxTop,
			maxLeft,
			topBox,
			leftBox,
			isDrag
		});
	}
	
	handleMouseUp() {
		this.setState({
			isDrag: false,
			isResize: false,
			isResizeTextArea: false
		});
	}
	
	handleMouseMove(event) {
		const {isDrag, isResize, isResizeTextArea} = this.state;
		
		if (isDrag) {
			this.pauseEvent(event);
			const {maxLeft, maxTop, leftBox, topBox, left, top} = this.state;
			const {popup} = this;
			const {pageX, pageY} = event;
			let leftTemp = left;
			let topTemp = top;
			
			leftTemp = pageX - leftBox;
			topTemp = pageY - topBox;
			leftTemp = leftTemp < 0 ? 0 : leftTemp;
			topTemp = topTemp < 0 ? 0 : topTemp;
			leftTemp = leftTemp > maxLeft ? maxLeft : leftTemp;
			topTemp = topTemp > maxTop ? maxTop : topTemp;
			popup.style.left = leftTemp + 'px';
			popup.style.top = topTemp + 'px';
			this.setState({
				left: leftTemp,
				top: topTemp
			});
		}
		
		if (isResize) {
			this.pauseEvent(event);
			const {switchDirection, maxPageX, maxPageY, leftBox, topBox, left, top, width, height, beforeWidth, beforeHeight, beforeX, beforeY} = this.state;
			const {popup} = this;
			const {pageX, pageY} = event;
			let leftTemp = left;
			let topTemp = top;
			let widthTemp = width;
			let heightTemp = height;
			
			switch (switchDirection) {
				case 'top':
					if(pageY >= 0 && pageY <= maxPageY) {
						topTemp = pageY;
						heightTemp = beforeY - pageY + beforeHeight - topBox;
					}else if(pageY < 0) {
						topTemp = 0;
						heightTemp = beforeY + beforeHeight - topBox;
					}else {
						topTemp = maxPageY;
						heightTemp = 550;
					}
					break;
				case 'left':
					if(pageX <= maxPageX) {
						leftTemp = pageX;
						widthTemp = beforeX - pageX + beforeWidth - leftBox;
					}else {
						leftTemp = maxPageX;
						widthTemp = 400;
					}
					break;
				case 'bottom':
					if(pageY <= window.innerHeight)
						heightTemp = pageY - beforeY + beforeHeight;
					else
						heightTemp = window.innerHeight - beforeY + beforeHeight;
					break;
				case 'right':
					widthTemp = pageX - beforeX + beforeWidth;
					break;
				case 'top-left':
					if(pageY >= 0 && pageY <= maxPageY) {
						topTemp = pageY;
						heightTemp = beforeY - pageY + beforeHeight - topBox;
					}else if(pageY < 0) {
						topTemp = 0;
						heightTemp = beforeY + beforeHeight - topBox;
					}else {
						topTemp = maxPageY;
						heightTemp = 550;
					}
					
					if(pageX <= maxPageX) {
						leftTemp = pageX;
						widthTemp = beforeX - pageX + beforeWidth - leftBox;
					}else {
						leftTemp = maxPageX;
						widthTemp = 400;
					}
					break;
				case 'left-bottom':
					if(pageY <= window.innerHeight)
						heightTemp = pageY - beforeY + beforeHeight;
					else
						heightTemp = window.innerHeight - beforeY + beforeHeight;
					if(pageX <= maxPageX) {
						leftTemp = pageX;
						widthTemp = beforeX - pageX + beforeWidth - leftBox;
					}else {
						leftTemp = maxPageX;
						widthTemp = 400;
					}
					break;
				case 'bottom-right':
					widthTemp = pageX - beforeX + beforeWidth;
					if(pageY <= window.innerHeight)
						heightTemp = pageY - beforeY + beforeHeight;
					else
						heightTemp = window.innerHeight - beforeY + beforeHeight;
					break;
				case 'right-top':
					widthTemp = pageX - beforeX + beforeWidth;
					if(pageY >= 0 && pageY <= maxPageY) {
						topTemp = pageY;
						heightTemp = beforeY - pageY + beforeHeight - topBox;
					}else if(pageY < 0) {
						topTemp = 0;
						heightTemp = beforeY + beforeHeight - topBox;
					}else {
						topTemp = maxPageY;
						heightTemp = 550;
					}
					break;
			}
			
			topTemp = topTemp < 0 ? 0 : topTemp;
			leftTemp = leftTemp < 0 ? 0 : leftTemp;
			heightTemp = heightTemp < 550 ? 550 : heightTemp;
			widthTemp = widthTemp < 400 ? 400 : widthTemp;
			popup.style.top = topTemp + 'px';
			popup.style.left = leftTemp + 'px';
			popup.style.width = widthTemp + 'px';
			popup.style.height = heightTemp + 'px';
			const maxLeftTemp = window.innerWidth - popup.offsetWidth;
			const maxTopTemp = window.innerHeight - popup.offsetHeight;
			this.setState({
				top: topTemp,
				left: leftTemp,
				height: heightTemp,
				width: widthTemp,
				maxLeft: maxLeftTemp,
				maxTop: maxTopTemp
			});
		}
		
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
	
	handleMouseDownChatChange(pageX, pageY, switchDirection) {
		const {popup} = this;
		const beforeX = pageX;
		const beforeY = pageY;
		const beforeHeight = popup.clientHeight;
		const beforeWidth= popup.clientWidth;
		const leftBox = beforeX - popup.offsetLeft;
		const topBox = beforeY - popup.offsetTop;
		const maxPageX = beforeX + beforeWidth - leftBox - 400;
		const maxPageY = beforeY + beforeHeight - topBox - 550;
		const isResize = true;
		this.setState({
			isResize,
			switchDirection,
			beforeX,
			beforeY,
			beforeHeight,
			beforeWidth,
			leftBox,
			topBox,
			maxPageX,
			maxPageY
		});
	}
	
	handleMouseDownTextArea(pageY) {
		const {textArea} = this.chatFooter;
		const {clientHeight} = textArea;
		const {top} = textArea.getBoundingClientRect();
		const {maxHeightTextArea, minHeightTextArea} = this.state;
		this.setState({
			isResizeTextArea: true,
			beforeYTextArea: pageY,
			beforeHeightTextArea: clientHeight,
			topBoxTextArea: pageY - top,
			minPageYTextArea: top + clientHeight - maxHeightTextArea,
			maxPageYTextArea: top + clientHeight - minHeightTextArea
		});
	}
	
	render() {
		const {chatTitle, charactorIcon} = this.props;
		const {messages, historyChats, isFull, currentChatId, darkClass} = this.state;
		
		return (
			<div className="comGPT">
				<button onClick={()=>this.popupChatBot()} className={"bt btn btn-primary btn-sm " + darkClass}>
					<img src={charactorIcon} alt="avatar 1" style={{width: "45px", height: "100%"}} />
				</button>
				<div className="popup-bg">
					<div className={"popup " + darkClass} ref={c=>this.popup=c}>
						<ChatHeader
							ref={c=>this.chatHeader=c}
							isFull={isFull}
							chatTitle = {chatTitle}
							currentChatId = {currentChatId}
							historyChats={historyChats}
							darkClass={darkClass}
							smallFull={()=>this.smallFull()}
							closeChat={()=>this.closeChat()}
							newChat={()=>this.newChat()}
							refreshHistoryChats = {()=>this.refreshHistoryChats()}
							openDetail = {(chatId)=>this.openDetail(chatId)}
							handleMoveMouseDown={(pageX, pageY)=>this.handleMoveMouseDown(pageX, pageY)}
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
						<ChatChange
							handleMouseDown={(pageX, pageY, switchDirection)=>this.handleMouseDownChatChange(pageX, pageY, switchDirection)}
							isFull={isFull}
						/>
					</div>
				</div>
			</div>
		)
	}
}