import React, {Component} from 'react';

export default class ChatPrivacy extends Component {
	render(){
		
		const {darkClass} = this.props;
		
		return (
			<div className="tooltip-policy">
				<p className={"small p-2 me-3 mb-1 rounded-3 tooltip-info " + darkClass}>
					<i className="icon-info"></i>{Liferay.Language.get('tooltip-new-line')}
				</p>
				<p className="small p-2 me-3 mb-1 text-white rounded-3 bg-primary-gr">
					<i className="icon-shield"></i>{Liferay.Language.get('privacy-policy')}
				</p>
			</div>
		)
	}
}