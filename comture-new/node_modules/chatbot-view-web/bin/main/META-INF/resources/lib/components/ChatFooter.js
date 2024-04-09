import React, {Component} from 'react';

export default class ChatFooter extends Component {
	
	constructor() {
		super();
		this.state = {
			userInput: ''
		};
	}
	
	sendMessage() {
		if(event.keyCode && event.keyCode != 13) return;

		if(!event.keyCode || (event.keyCode == 13 && !event.shiftKey)) {
			event.preventDefault();
			const userInput = this.state.userInput.trim();
			
			if (userInput == '') {
				alert(Liferay.Language.get("please-enter-the-content"));
				this.setState({userInput: ''});
				return;
			}
			
			this.props.sendMessage(userInput);
			this.setState({userInput: ''});
		}
		
//	    if (userInput.trim() !== '') {
//	        const chatArea = document.getElementById('chatArea');
//	        const message = document.createElement('p');
//			message.classList.add('bg-primary-bl');
//			message.classList.add('text-white');
//			message.classList.add('small');
//			message.classList.add('p-2');
//			message.classList.add('me-3');
//			message.classList.add('mb-1');
//			message.classList.add('rounded-3');
//	        message.innerText = `${userInput}`;
//	        chatArea.appendChild(message);
//	        document.getElementById('exampleFormControlInput1').value = '';
//	    }

	}
	
	changeUserInput() {
		const userInput = event.target.value;
		this.setState({userInput});
	}
	
	render(){
		return (
			<div className="card-footer text-muted d-flex justify-content-start align-items-center p-2">
				<textarea className="form-control form-control-lg" onKeyDown={()=>this.sendMessage()}  onChange={()=>this.changeUserInput()} placeholder={Liferay.Language.get('enter-your-short-question-here')} value={this.state.userInput} style={{fontSize: "0.875rem", marginRight: "5px"}} />
				<button id="sendMessage" className="btn btn-primary btn-sm" data-mdb-ripple-color="dark" onClick={()=>this.sendMessage()}><i className="icon-location-arrow"></i></button>
			</div>
		)
	}
}