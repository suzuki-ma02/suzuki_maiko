import React, {Component} from 'react';

export default class HumanMessage extends Component {
	
	render(){
		const {content} = this.props;
		
		return (
			<div className="d-flex flex-row justify-content-end pt-1">
				<div className="chat-area" id="chatArea">
					<p className="small p-2 me-3 mb-1 rounded-3 bg-primary-bl text-white">{content}</p>
				</div>
			</div>
		)
	}
}