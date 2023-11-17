import React, {Component} from 'react';

export default class CardPrivacy extends Component {
	
	render(){
		return (
			<p className="small p-2 me-3 mb-1 text-white rounded-3 bg-primary-gr">
				<i className="icon-shield"></i> このチャットでは、個人と会社のデータが保護されています
			</p>
		)
	}
}