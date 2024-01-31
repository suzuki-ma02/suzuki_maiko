import React, {Component} from 'react';

let historyItem = null;
export default class ChatMore extends Component {
	
	constructor(props) {
		super(props);
		this.state = {
			display:"none",
			top:0,
			chatId:0,
			title:""
		};
	}
	
	displayChatMore(item, top, chatId, title) {
		this.setState({
					display: "",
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
				'/comture.chat/delete-chat-and-messages',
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
		const {chatId, title, top, display} = this.state;

		return (
			<div className="dropdown-menu dropdown-menu-indicator-start show chat-more" style={{display, top}}>
				<ul className="list-unstyled">
					<li><ul className="list-unstyled"><li>
						<a className="dropdown-item edit-chat-btn" href="javascript:void(0);" onClick={()=>this.editChatTitle(chatId, title)}>
							{Liferay.Language.get('edit-chat-title')}
						</a>
					</li></ul></li>
					<li className="dropdown-divider"></li>
					<li><ul className="list-unstyled"><li>
						<a className="dropdown-item" href="javascript:void(0);" onClick={()=>this.deleteChat(chatId, title)}>
							{Liferay.Language.get('delete-chat')}
						</a>
					</li></ul></li>
				</ul>
			</div>
		)
	}
}