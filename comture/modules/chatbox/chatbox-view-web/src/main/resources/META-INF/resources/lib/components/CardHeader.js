import React, {Component} from 'react';

export default class CardHeader extends Component {
	
	closeChat() {
		this.props.closeChat();
	}
	
	enlargeChat() {
		this.props.enlargeChat();
		
		const {enlargeIcon} = this;

		if (enlargeIcon.classList.contains('icon-resize-full')) {
			enlargeIcon.classList.remove('icon-resize-full');
			enlargeIcon.classList.add('icon-resize-small');
		} else {
			enlargeIcon.classList.remove('icon-resize-small');
			enlargeIcon.classList.add('icon-resize-full');
		}
	}
	
	toggleDrawer() {
		this.drawer.classList.toggle('open');
	}
	
	render(){
		const {chatTitle} = this.props;
		
		return (
			<div className="card-header d-flex justify-content-between align-items-center p-3">
				<button onClick={()=>this.toggleDrawer()} className="btn btn-primary btn-sm" data-mdb-ripple-color="dark"><i className="icon-time"></i></button>
				<div className="drawer p-3" ref={c=>this.drawer=c}>
					<h5>History</h5>
					<ol>
						<li>What's the weather like in Tokyo today?</li>
						<li>How is the weather in Osaka today?</li>
					</ol>
				</div>
				<h5 className="mb-0">{chatTitle}</h5>
				<div className="top-right-btn">
					<button onClick={()=>this.enlargeChat()} className="btn btn-primary btn-sm modal-fullscreen" data-mdb-ripple-color="dark"><i ref={c=>this.enlargeIcon=c} className="icon-resize-full"></i></button>
					<button onClick={()=>this.closeChat()} className="btn btn-primary btn-sm" data-mdb-ripple-color="dark"><i className="icon-remove"></i></button>
				</div>
			</div>
		)
	}
}