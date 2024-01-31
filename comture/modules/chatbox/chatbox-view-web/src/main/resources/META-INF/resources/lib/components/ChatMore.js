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
		const {chatId, title, top} = this.state;
		
		return (
			<div className="yui3-widget overlay yui3-widget-positioned yui3-widget-modal yui3-widget-stacked overlay-focused chat-more" style={{display:this.state.display, left: "2px", top, zIndex: "5000", height: "90px", width: "170px"}}>
				<div className="overlay-content yui3-widget-stdmod yui3-widget-content-expanded">
					<div className="yui3-widget-bd" style={{height: "90px"}}>
						<div className="open lfr-icon-menu-open">
							<ul className="dropdown-menu dropdown-menu-left-side">
								<li>
									<a href="javascript:void(0);" onClick={()=>this.editChatTitle(chatId, title)} className="lfr-icon-item taglib-icon focus edit-chat-btn">
										<span className="taglib-text-icon">{Liferay.Language.get('edit-chat-title')}</span>
									</a>
								</li>
								<li>
									<a href="javascript:void(0);" onClick={()=>this.deleteChat(chatId, title)} className="lfr-icon-item taglib-icon">
										<span className="taglib-text-icon">{Liferay.Language.get('delete-chat')}</span>
									</a>	
								</li>
							</ul>
						</div>
					</div>
				</div>
			</div>
		)
	}
}