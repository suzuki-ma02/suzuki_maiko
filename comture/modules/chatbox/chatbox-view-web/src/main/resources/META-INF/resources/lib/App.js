import React, {Component} from 'react';
import CardHeader from "./components/CardHeader";
import CardBody from "./components/CardBody";
import CardFooter from "./components/CardFooter";
import CardPrivacy from "./components/CardPrivacy";

export default class App extends Component {
	
	openChat() {
		this.chatPopup.style.display = 'block';
	}
	
	closeChat() {
		this.chatPopup.style.display = 'none';
	}
	
	enlargeChat() {
		this.chatPopup.classList.toggle('fullscreen');
	}
	
	sendMessage(userInput) {
	    const {chatArea} = this.cardBody;

        $(chatArea).append(`
	        <div class="d-flex flex-row justify-content-end pt-1">
				<div>
					<p class="small p-2 ms-3 mb-1 rounded-3">${userInput}</p>
				</div>
			</div>`
        );
        
        chatArea.scrollTop = chatArea.scrollHeight;
		
		this.sendChat(userInput);
	}
	
	async sendChat(userInput) {
		const {chatGptApiKey, endPoint, modelName} = this.props;
		
		// チャットの初期メッセージを定義
		const messages = [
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
				content: userInput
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
					messages: messages,
					max_tokens: 700, //レスポンスのトークンの最大数
					stream: true
				})
		};
		
	    // fetch APIを使用してリクエストを送信
		const resp = await fetch(endPoint, requestOptions)
		
		const reader = resp.body.getReader();
		
		const decoder = new TextDecoder('utf-8');
		
		let responseText = "";
		
		const _this = this;
		
		const chatArea = this.cardBody.chatArea;
		let $p = null;
		
		reader.read().then(function process({done, value}) {
			if (done) return;

			const lineStrs = decoder.decode(value)
									.split("\n")
									.filter(line=>line.trim().startsWith("data: ") && line.trim() != "data: [DONE]")
			
			lineStrs.forEach(lineStr=>{
				const lineJson = JSON.parse(lineStr.slice(6));
				if(!lineJson.choices[0].finish_reason) {
					const {content} = lineJson.choices[0].delta;
					responseText = responseText.concat(content);
					_this.chatCallBack(responseText, chatArea, $p);
					  
					if(!$p) $p = $(chatArea).children(':last-child').find("div > p");
				}
			});
			  
			return reader.read().then(process);
		    
		}).catch(console.error);
	}

	chatCallBack(responseText, chatArea, $p) {
    	
    	if($p){
    		$p.text(responseText);
    	}else {
    		const {charactorIcon} = this.props;
    		
    		$(chatArea).append(`
				<div class="d-flex flex-row justify-content-start">
					<img src="${charactorIcon}" alt="avatar 1" />
					<div>
						<p class="small p-2 ms-3 mb-1 rounded-3">${responseText}</p>
					</div>
				</div>`
    		);
    	}
        
        chatArea.scrollTop = chatArea.scrollHeight;
	}
	
	render(){
		const {charactorIcon} = this.props;
		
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
									closeChat = {()=>this.closeChat()}
									enlargeChat = {()=>this.enlargeChat()}
								/>
								<CardBody
									ref={c=>this.cardBody=c}
									charactorIcon={charactorIcon}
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
