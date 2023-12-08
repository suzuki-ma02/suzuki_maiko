import React, {Component} from 'react';

export default class CardFooter extends Component {
	
	sendMessage() {
		
		if(event.keyCode && event.keyCode != 13) return;
		
		const userInput = this.exampleFormControlInput1.value.trim();
		
		if (userInput == '') {
			alert(Liferay.Language.get("please-enter-the-content"));
			return;
		}

		this.props.sendMessage(userInput);
		this.exampleFormControlInput1.value = '';
	}
	
	render(){
		return (
			<div className="card-footer text-muted d-flex justify-content-start align-items-center p-2">
				<input type="text" onKeyDown={()=>this.sendMessage()} className="form-control form-control-lg" ref={c=>this.exampleFormControlInput1=c} placeholder={Liferay.Language.get('enter-your-short-question-here')} />
				<button onClick={()=>this.sendMessage()} className="btn btn-primary btn-sm" data-mdb-ripple-color="dark"><i className="icon-location-arrow"></i></button>
			</div>

		)
	}
}