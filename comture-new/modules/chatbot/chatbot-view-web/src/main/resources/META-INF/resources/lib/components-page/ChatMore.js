import React, {Component} from 'react';

let historyItem = null;
export default class ChatMore extends Component {
	
	constructor() {
		super();
		this.state = {
			display:"none",
			left:0,
			top:0,
			chatId:0,
			title:""
		};
	}
	
	displayChatMore(item, left, top, chatId, title) {
		this.setState({
					display: "",
					left,
					top,
					chatId,
					title
				});
		historyItem = item;
	}
	
	hideChatMore() {
		this.setState({display: "none"});
	}
	
	deleteChat(chatId, title) {
		const isConfirm = confirm(Liferay.Language.get('are-you-sure-to-delete-chat').replace("{0}", title));
		if(isConfirm) {
			this.hideChatMore();
			Liferay.Service(
				'/comture.chat/delete-chat-and-messages-new',
				{
					chatId
				}, deleteSuccess=>{
					if(deleteSuccess) {
						this.props.refreshHistoryChats();
						
						const {currentChatId, newChat} = this.props;
						if(chatId == currentChatId) newChat();
					}
				}
			);
		}
	}
	
	editChatTitle(chatId, title) {
		this.hideChatMore();
		historyItem.setState({edit: true});
		this.props.setEditingItem(historyItem);
	}
	
	render(){
		const {chatId, title, left, top, display} = this.state;
		const {darkClass} = this.props;

		return (
			<div className="dropdown-menu dropdown-menu-indicator-start show chat-more" style={{display, left, top}}>
				<ul className="list-unstyled">
					<li><a 
							className={"dropdown-item edit-chat-btn " + darkClass}
							href="javascript:void(0);"
							onClick={()=>this.editChatTitle(chatId, title)}
						>
						{Liferay.Language.get('edit-chat-title')}
					</a></li>
					<li className={"dropdown-divider " + darkClass}></li>
					<li><a
							className={"dropdown-item " + darkClass}
							href="javascript:void(0);"
							onClick={()=>this.deleteChat(chatId, title)}
						>
						{Liferay.Language.get('delete-chat')}
					</a></li>
				</ul>
			</div>
		)
	}
}