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
	        <div class="d-flex flex-row justify-content-end pt-1 user-chat-div">
				<div>
					<p class="small p-2 ms-3 mb-1 rounded-3">${userInput}</p>
				</div>
			</div>`
        );
        
        chatArea.scrollTop = chatArea.scrollHeight;
		
		this.sendChat(userInput);
	}
	
	sendChat(userInput) {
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
					max_tokens: 700 //レスポンスのトークンの最大数
				})
		};
		
	    // Requestオブジェクトを作成。
	    const myRequest = new Request(endPoint, requestOptions);

	    // fetch APIを使用してリクエストを送信
		fetch(myRequest)
		.then(res => res.json()) // レスポンスをJSONとしてパース
		.then(json => {
		    // JSONレスポンスからメッセージを取得してコンソールに出力
		    let responseText = json.choices[0].message.content;
		    console.log(responseText);
		    this.chatCallBack(responseText);
		})
		.catch(err => {
		  // エラー発生時の処理をここに書く
		});
	}

	chatCallBack(responseText) {
    	const {chatArea} = this.cardBody;

        $(chatArea).append(`
	        <div class="d-flex flex-row justify-content-start">
				<img src="https://static.vecteezy.com/system/resources/thumbnails/004/996/790/small/robot-chatbot-icon-sign-free-vector.jpg" alt="avatar 1" />
				<div>
					<p class="small p-2 ms-3 mb-1 rounded-3">${responseText}</p>
				</div>
			</div>`
        );
        
        chatArea.scrollTop = chatArea.scrollHeight;
	}
	
	render(){
		return (
			<div className="chatgpt-div">
				<button className="btn btn-primary btn-sm open-chat" onClick={()=>this.openChat()}>
					<img src="https://static.vecteezy.com/system/resources/thumbnails/004/996/790/small/robot-chatbot-icon-sign-free-vector.jpg" alt="avatar 1" />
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
