import React, {Component} from 'react';
import CardHeader from "./components/CardHeader";
import CardBody from "./components/CardBody";
import CardFooter from "./components/CardFooter";
import CardPrivacy from "./components/CardPrivacy";

export default class App extends Component {
	
	constructor(props) {
		super(props);
		this.state = {
			messages: [{messager: "bot", content: Liferay.Language.get('chat-start-message')}]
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
	
	sendMessage(content) {
		const {messages} = this.state;
		messages.push({messager: "human", content});
		this.setState(messages);
		this.sendChat(content);
	}
	
	async sendChat(content) {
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
		let responseText = "";
		
		const {messages} = this.state;
		messages.push({messager: "bot"});
		const lastIndex = messages.length - 1;
		
		reader.read().then(function process({done, value}) {
			if (done) return;

			const lineStrs = decoder.decode(value)
									.split("\n")
									.filter(line=>line.trim().startsWith("data: ") && line.trim() != "data: [DONE]")
			
			lineStrs.forEach(lineStr=>{
				try{
					const lineJson = JSON.parse(lineStr.slice(6));
					if(!lineJson.choices[0].finish_reason) {
						const {content} = lineJson.choices[0].delta;
						responseText = responseText.concat(content);
						messages[lastIndex].content = responseText;
						_this.setState(messages);
					}
				}catch(e) {
					console.error(e);
				}
			});
			  
			return reader.read().then(process);
		    
		}).catch(console.error);
	}

	render(){
		const {chatTitle, charactorIcon} = this.props;
		const {messages} = this.state;
		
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
									chatTitle = {chatTitle}
									closeChat = {()=>this.closeChat()}
									enlargeChat = {()=>this.enlargeChat()}
								/>
								<CardBody
									charactorIcon={charactorIcon}
									messages={messages}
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
