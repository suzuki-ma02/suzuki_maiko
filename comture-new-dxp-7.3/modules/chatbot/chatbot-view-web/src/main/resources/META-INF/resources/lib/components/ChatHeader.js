import React, {Component} from 'react';
import HistoryItem from "./HistoryItem";
import ChatMore from "./ChatMore";

export default class ChatHeader extends Component {
	
	constructor() {
		super();
		this.state = {
			displayHistory: 'none',
			isInitedHistory: false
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
		
		if(displayHistory == "none"){
			if(!this.state.isInitedHistory) {
				this.setState({isInitedHistory:true});
				this.props.refreshHistoryChats();
			}
			this.setState({displayHistory: ""});
		}else{
			this.setState({displayHistory: "none"});
		}
	}
	
	darkLight() {
		this.props.darkLight();
	}
	
	render(){
		const {chatTitle, isFull, historyChats, currentChatId, darkClass} = this.props;
		const {displayHistory} = this.state;
		let displayNewChat = "none";
		let displayHistoryClass = "";
		
		if(currentChatId) displayNewChat = "";
		if(displayHistory == "") displayHistoryClass = "display-history";
			
		return (
			<div 
				className={"title card-header d-flex justify-content-between align-items-center p-3 " + darkClass}
				onMouseDown={()=>this.handleMoveMouseDown()}
			>
				<div className="dropdown" ref={c=>this.dropdownDiv=c}>
					<button onClick={()=>this.displayHistory()} className={"btn btn-primary btn-sm " + displayHistoryClass + " " + darkClass} ref={c=>this.displayHistoryBtn=c} data-mdb-ripple-color="dark"><i className="icon-time"></i></button>
					<button onClick={()=>this.newChat()} className={"addChat btn btn-primary btn-sm " + darkClass} data-mdb-ripple-color="dark" style={{display: displayNewChat}}><i className="icon-plus"></i></button>
					
					<div className="dropdown-menu show chat-history" style={{display: displayHistory}}>
						<ul className="list-unstyled" id="historySort">
						{
							historyChats.map(chat => <HistoryItem
									key={chat.chatId}
									chat={chat}
									darkClass={darkClass}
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
						darkClass={darkClass}
					/>
				</div>
				<h5 className={"mb-0 " + darkClass}>{chatTitle}</h5>
				<div style={{display: "flex"}}>
					<button className={"darkLight btn btn-primary btn-sm modal-fullscreen " + darkClass} data-mdb-ripple-color="dark" onClick={()=>this.darkLight()}><i className={darkClass=="chat-dark" ? "icon-sun" : "icon-moon"}></i></button>
					<button className={"big btn btn-primary btn-sm modal-fullscreen " + darkClass} data-mdb-ripple-color="dark" onClick={()=>this.smallFull()}><i className={isFull ? "icon-resize-small" : "icon-resize-full"}></i></button>
					<button className={"closeChat btn btn-primary btn-sm " + darkClass} data-mdb-ripple-color="dark" onClick={()=>this.closeChat()}><i className="icon-remove"></i></button>
				</div>
			</div>
		)
	}
}