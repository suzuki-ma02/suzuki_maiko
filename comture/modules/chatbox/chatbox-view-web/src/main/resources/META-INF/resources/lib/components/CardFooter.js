import React, {Component} from 'react';

export default class CardFooter extends Component {
	
	sendMessage() {
		
		if(event.keyCode && event.keyCode != 13) return;
		
		if(!event.keyCode || (event.keyCode == 13 && !event.shiftKey)) {
			event.preventDefault();
			const userInput = this.textArea.value.trim();
			
			if (userInput == '') {
				alert(Liferay.Language.get("please-enter-the-content"));
				this.textArea.value = '';
				return;
			}
			
			this.props.sendMessage(userInput);
			this.textArea.value = '';
		}
	}
	
	render(){
		return (
			<div className="card-footer text-muted d-flex justify-content-start align-items-center p-2">
				<textarea className="form-control form-control-lg" onKeyDown={()=>this.sendMessage()}  ref={c=>this.textArea=c} placeholder={Liferay.Language.get('enter-your-short-question-here')} />
				<button onClick={()=>this.sendMessage()} className="btn btn-primary btn-sm" data-mdb-ripple-color="dark"><i className="icon-location-arrow"></i></button>
			</div>
		)
	}
}