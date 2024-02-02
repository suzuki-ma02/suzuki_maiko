import React, {Component} from 'react';
import HistoryItem from "./HistoryItem";
import ChatMore from "./ChatMore";

export default class CardHeader extends Component {
	
	constructor(props) {
		super(props);
		this.state = {
			editingItem: null
		};
	}
	
	closeChat() {
		this.props.closeChat();
	}
	
	setEditingItem(editingItem) {
		this.setState({editingItem});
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
	
	openDetail(chatId) {
		this.props.openDetail(chatId);
	}
	
	displayChatMore(item, btnTop, chatId, title) {
		const {top:divTop} = this.drawer.getBoundingClientRect();
		const top = btnTop - divTop;
		this.chatMore.displayChatMore(item, top, chatId, title);
	}
	
	newChat() {
		this.props.newChat();
	}
	
	render(){
		const {chatTitle, historyChats, currentChatId} = this.props;
		let displayNewChat = "none";
		
		if(currentChatId) displayNewChat = "";
		
		return (
			<div className="card-header d-flex justify-content-between align-items-center p-3">
				<ChatMore
					ref={c=>this.chatMore=c}
					refreshHistoryChats={()=>this.props.refreshHistoryChats()}
					setEditingItem={(editingItem)=>this.setEditingItem(editingItem)}
					newChat={()=>this.newChat()}
					currentChatId={currentChatId}
				/>
				
				<div className="top-left-btn">
					<button onClick={()=>this.toggleDrawer()} className="btn btn-primary btn-sm" data-mdb-ripple-color="dark"><i className="icon-time"></i></button>
					<button onClick={()=>this.newChat()} className="btn btn-primary btn-sm" data-mdb-ripple-color="dark" style={{display: displayNewChat}}><i className="icon-plus"></i></button>
				</div>
				
				<div className="drawer p-3 history" ref={c=>this.drawer=c}>
					<h5>{Liferay.Language.get("chat-history")}</h5>
					<ol>
					{
						historyChats.map(chat => <HistoryItem
													key={chat.chatId}
													chat={chat}
													openDetail={chatId=>this.openDetail(chatId)} 
													displayChatMore={(item, btnTop, chatId, title)=>this.displayChatMore(item, btnTop, chatId, title)}
													setEditingItem={(item)=>this.setEditingItem(item)}
													isShowDetail={chat.chatId==currentChatId}
												/>)
					}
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