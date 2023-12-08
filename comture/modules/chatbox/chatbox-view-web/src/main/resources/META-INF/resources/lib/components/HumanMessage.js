import React, {Component} from 'react';

export default class HumanMessage extends Component {
	
	render(){
		const {content} = this.props;
		
		return (
			<div className="d-flex flex-row justify-content-end pt-1">
				<div>
					<p className="small p-2 ms-3 mb-1 rounded-3">{content}</p>
				</div>
			</div>
		)
	}
}