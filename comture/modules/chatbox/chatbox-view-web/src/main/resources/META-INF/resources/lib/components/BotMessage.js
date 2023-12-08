import React, {Component} from 'react';


export default class BotMessage extends Component {
	
	render(){
		const {charactorIcon, content} = this.props;
		
		return (
			<div className="d-flex flex-row justify-content-start">
				<img src={charactorIcon} alt="avatar 1" />
				<div>
					<p className="small p-2 ms-3 mb-1 rounded-3">{content}</p>
				</div>
			</div>
		)
	}
}