import React, {Component} from 'react';
import CardHeader from "./components/CardHeader";
import CardBody from "./components/CardBody";
import CardFooter from "./components/CardFooter";
import CardPrivacy from "./components/CardPrivacy";

export default class App extends Component {
	
	constructor(props) {
		super(props);
		this.state = {
			messages: [{isBot: true, content: Liferay.Language.get('chat-start-message')}],
			historyChats: props.historyChats,
			fromTop: false,
			currentChatId: null
		};
	}
	
	openChat() {
		this.chatPopup.style.display = 'block';
	}
	
	closeChat() {
		this.chatPopup.style.display = 'none';
	}
	
	enlargeChat() {
		this.chatPopup.classList.toggle('fullscreen');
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
		messages.push({isBot: false, content});
		this.setState({messages, fromTop: false});
		let runningChatId = currentChatId;
		
		if(!runningChatId) {
			new Promise((resolve, reject)=>{
				Liferay.Service(
					'/comture.chat/add-chat',
					{
					  userId: themeDisplay.getUserId(),
					  title: content.substring(0, 75)
					}, chatId=>resolve(chatId)
				);
			}).then(chatId=>{
				this.setState({currentChatId: chatId});
				runningChatId = chatId;
				
				Liferay.Service(
					'/comture.message/add-message',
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
		
		const {chatGptApiKey, endPoint, modelName} = this.props;
		
		// チャットの初期メッセージを定義
		const initMessages = [
			{
				role: "system", //役割
				content: '人工知能として振る舞ってください。'
			},
			{
				role: "assistant", //AIからの回答
				content: "こんにちは、私はスマート人工知能です。"
			},
			{
				role: "user", // ユーザーからのメッセージ 
				content
			}
		];
		
		const {encodingForModel} = customElements.get("liferay-custom-element");
		const encoding = encodingForModel(modelName);
		const promptTokens = this.caculateTokensFromPrompt(initMessages, encoding);
		
		Liferay.Service(
				'/comture.message/add-message',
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
		
		
		const {messages} = this.state;
		messages.push({isBot: true});
		const lastIndex = messages.length - 1;
		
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
						if(runningChatId == currentChatId) _this.setState({messages, fromTop:false});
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
				'/comture.message/add-message',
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
			'/comture.chat/get-history-chats',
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
			'/comture.message/get-messages',
			{
				chatId
			},messagesStr=>{
				const messages = JSON.parse(messagesStr);
				this.setState({
					messages,
					fromTop: true
				});
			}
		);
	}
	
	newChat() {
		this.setState({
			messages: [{isBot: true, content: Liferay.Language.get('chat-start-message')}],
			fromTop: false,
			currentChatId: null
		});
	}
	
	render() {
		const {chatTitle, charactorIcon} = this.props;
		const {messages, historyChats, fromTop, currentChatId} = this.state;
		
		return (
			<div className="chatgpt-div">
				<button className="btn btn-primary btn-sm open-chat" onClick={()=>this.openChat()}>
					<img src={charactorIcon} alt="avatar 1" />
				</button>
				<div className="chat-popup" ref={c=>this.chatPopup=c}>
					<div className="row d-flex justify-content-center">
						<div className="col-md-10 col-lg-8 col-xl-6">
							<div className="card" id="chat2">
								<CardHeader
									ref={c=>this.cardHeader=c}
									chatTitle = {chatTitle}
									historyChats = {historyChats}
									closeChat = {()=>this.closeChat()}
									enlargeChat = {()=>this.enlargeChat()}
									openDetail = {(chatId)=>this.openDetail(chatId)}
									refreshHistoryChats = {()=>this.refreshHistoryChats()}
									newChat = {()=>this.newChat()}
									currentChatId = {currentChatId}
								/>
								<CardBody
									charactorIcon={charactorIcon}
									messages={messages}
									fromTop={fromTop}
								/>
								<CardFooter
									sendMessage = {userInput=>this.sendMessage(userInput)}
								/>
								<CardPrivacy />
							</div>
						</div>
					</div>
				</div>
			</div>
		)
	}
}
