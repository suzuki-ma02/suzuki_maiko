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
	    if (userInput.trim() !== '') {
	    	const {chatArea} = this.cardBody;
	        const message = document.createElement('p');
				  message.classList.add('bg-primary-bl');
				  message.classList.add('text-white');
				  message.classList.add('small');
				  message.classList.add('p-2');
				  message.classList.add('me-3');
				  message.classList.add('mb-1');
				  message.classList.add('rounded-3');
	        message.innerText = userInput;
	        chatArea.appendChild(message);
	    }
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
