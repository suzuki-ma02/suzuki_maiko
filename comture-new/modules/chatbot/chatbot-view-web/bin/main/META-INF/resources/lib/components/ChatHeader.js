import React, {Component} from 'react';
import HistoryItem from "./HistoryItem";
import ChatMore from "./ChatMore";

export default class ChatHeader extends Component {
	
	constructor() {
		super();
		this.state = {
			displayHistory: 'none'
		};
	}
	
	smallFull() {
		this.props.smallFull();
	}
	
	closeChat() {
		this.props.closeChat();
	}
	
	handleMoveMouseDown() {
		const {classList, tagName} = event.target;
		console.log(tagName);
		if(classList.contains("card-header") || tagName == "H5") {
			const {pageX, pageY} = event;
			this.props.handleMoveMouseDown(pageX, pageY);
		}
	}
	
	newChat() {
		this.props.newChat();
	}
	
	openDetail(chatId) {
		this.props.openDetail(chatId);
		this.setState({displayHistory: "none"});
	}
	
	displayChatMore(item, btnLeft, btnTop, chatId, title) {
		const {left:divLeft, top:divTop} = this.dropdownDiv.getBoundingClientRect();
		const left = btnLeft - divLeft + 20;
		const top = btnTop - divTop - 15;
		this.chatMore.displayChatMore(item, left, top, chatId, title);
	}
	
	setEditingItem(editingItem) {
		this.setState({editingItem});
	}
	
	displayHistory() {
		const {displayHistory} = this.state;
		this.setState({displayHistory: displayHistory == "none"? "" : "none"});
	}
	
	render(){
		const {chatTitle, isFull, historyChats, currentChatId} = this.props;
		const {displayHistory} = this.state;
		let displayNewChat = "none";
		
		if(currentChatId) displayNewChat = "";
		
		if(displayHistory == "none")
			this.displayHistoryBtn.classList.remove("display-history");
		else
			this.displayHistoryBtn.classList.add("display-history");
			
		return (
			<div 
				className="title card-header d-flex justify-content-between align-items-center p-3"
				onMouseDown={()=>this.handleMoveMouseDown()}
			>
				<div className="dropdown" ref={c=>this.dropdownDiv=c}>
					<button onClick={()=>this.displayHistory()} className="btn btn-primary btn-sm" ref={c=>this.displayHistoryBtn=c} data-mdb-ripple-color="dark"><i className="icon-time"></i></button>
					<button onClick={()=>this.newChat()} className="addChat btn btn-primary btn-sm" data-mdb-ripple-color="dark" style={{display: displayNewChat}}><i className="icon-plus"></i></button>
					
					<div className="dropdown-menu dropdown-menu-indicator-start show chat-history" style={{display: displayHistory}}>
						<ul className="list-unstyled" id="historySort">
						{
							historyChats.map(chat => <HistoryItem
									key={chat.chatId}
									chat={chat}
									openDetail={chatId=>this.openDetail(chatId)} 
									displayChatMore={(item, btnLeft, btnTop, chatId, title)=>this.displayChatMore(item, btnLeft, btnTop, chatId, title)}
									setEditingItem={(item)=>this.setEditingItem(item)}
									isShowDetail={chat.chatId==currentChatId}
								/>)
						}
						</ul>
					</div>
					<ChatMore
						ref={c=>this.chatMore=c}
						refreshHistoryChats={()=>this.props.refreshHistoryChats()}
						setEditingItem={(editingItem)=>this.setEditingItem(editingItem)}
						newChat={()=>this.newChat()}
						currentChatId={currentChatId}
					/>
				</div>
				<h5 className="mb-0">{chatTitle}</h5>
				<div style={{display: "flex"}}>
					<button className="big btn btn-primary btn-sm modal-fullscreen" data-mdb-ripple-color="dark" onClick={()=>this.smallFull()}><i className={isFull ? "icon-resize-small" : "icon-resize-full"}></i></button>
					<button className="closeChat btn btn-primary btn-sm" data-mdb-ripple-color="dark" onClick={()=>this.closeChat()}><i className="icon-remove"></i></button>
				</div>
			</div>
		)
	}
}