import React, {Component} from 'react';


export default class CardBody extends Component {
	
	render(){
		return (
			<div className="card-body" data-mdb-perfect-scrollbar="true">
				<div className="d-flex flex-row justify-content-start">
					<img src="https://static.vecteezy.com/system/resources/thumbnails/004/996/790/small/robot-chatbot-icon-sign-free-vector.jpg" alt="avatar 1" />
					<div>
						<p className="small p-2 ms-3 mb-1 rounded-3">Hi</p>
						<p className="small p-2 ms-3 mb-1 rounded-3">What can I do for you?</p>
					</div>
				</div>
				<div className="d-flex flex-row justify-content-end pt-1">
					<div className="chat-area" ref={c=>this.chatArea=c}></div>
				</div>
			</div>
		)
	}
}