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
	}
	
	changeUserInput() {
		const userInput = event.target.value;
		this.setState({userInput});
	}
	
	handleMouseDown() {
		this.props.handleMouseDownTextArea(event.pageY);
	}
	
	render(){
		const {darkClass} = this.props;
		
		return (
			<div>
				<div className={"top-textarea " + darkClass} onMouseDown={()=>this.handleMouseDown()}><i className="icon-reorder"></i></div>
				<div className={"card-footer text-muted d-flex justify-content-start align-items-center p-2 " + darkClass}>
					<textarea ref={c=>this.textArea=c} className={"form-control form-control-lg " + darkClass} onKeyDown={()=>this.sendMessage()}  onChange={()=>this.changeUserInput()} placeholder={Liferay.Language.get('enter-your-short-question-here')} value={this.state.userInput} style={{fontSize: "0.875rem", marginRight: "5px"}} />
					<button className={"btn btn-primary btn-sm " + darkClass} data-mdb-ripple-color="dark" onClick={()=>this.sendMessage()}><i className="icon-location-arrow"></i></button>
				</div>
			</div>
		)
	}
}