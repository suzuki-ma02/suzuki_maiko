import React, {Component} from 'react';

export default class HistoryItem extends Component {
	
	constructor(props) {
		super(props);
		const {chatId, title} = props.chat;
		this.state = {
			hover: false,
			edit: false,
			chatId,
			title
		};
	}
	
	saveTitle(title) {
		Liferay.Service(
		'/comture.chat/edit-title',
		{
			chatId: this.state.chatId,
			title
		}, editSuccess=> {
			if(editSuccess){
				this.setState({edit:false, title});
			}
		});
	}
	
	openDetail(chatId) {
		this.props.openDetail(chatId);
	}
	
	handleMouseEnter() {
		this.setState({ hover: true });
	}

	handleMouseLeave() {
		this.setState({ hover: false });
	}
	
	displayChatMore(chatId, title) {
		const {top} = event.target.getBoundingClientRect();
		this.props.displayChatMore(this, top, chatId, title);
	}
	
	handleKeyDown(e) {
		if(e.keyCode == 13) {
			event.preventDefault();
			const {target} = event;
			const {value, defaultValue} = target;
			
			if(value && value.trim() != "") {
				console.log(value.length);
				if(value != defaultValue) {
					if(value.length > 75) {
						alert(Liferay.Language.get('please-enter-a-title-within-75-characters'));
						target.focus();
					}else {
						this.saveTitle(value);
						this.props.setEditingItem(null);
					}
				}else {
					this.setState({edit:false});
					this.props.setEditingItem(null);
				}
			}else {
				alert(Liferay.Language.get('please-enter-chat-title'));
				target.value = defaultValue;
				target.focus();
			}
		}
	}
	
	render(){
		const {hover, edit, chatId, title} = this.state;
		const {isShowDetail} = this.props;
		
		let display = "";
		let backgroundColor = "#F0F5FF";
		
		if(!hover) {
			display = "none";
		}
		
		if(!isShowDetail) {
			backgroundColor ="#FFF";
		}
		
		if(edit) {
			return (
				<li className="edit-chat" style={{backgroundColor}}>
					<div>
						<textarea ref={c=>this.textarea=c} defaultValue={title} autoFocus onKeyDown={(e)=>this.handleKeyDown(e)} />
					</div>
				</li>
				)
		} else {
			return (
				<li className="view-chat" onMouseEnter={()=>this.handleMouseEnter()} onMouseLeave={()=>this.handleMouseLeave()} style={{backgroundColor}}>
					<div>
						<span onClick={()=>this.openDetail(chatId)} title={title}>{title}</span>
						<span style={{display}} className="three-dot">
							<svg onClick={()=>this.displayChatMore(chatId, title)} width="15" height="15" viewBox="0 0 25 25" fill="none" xmlns="http://www.w3.org/2000/svg" className="icon-md"><path fillRule="evenodd" clipRule="evenodd" d="M3 12C3 10.8954 3.89543 10 5 10C6.10457 10 7 10.8954 7 12C7 13.1046 6.10457 14 5 14C3.89543 14 3 13.1046 3 12ZM10 12C10 10.8954 10.8954 10 12 10C13.1046 10 14 10.8954 14 12C14 13.1046 13.1046 14 12 14C10.8954 14 10 13.1046 10 12ZM17 12C17 10.8954 17.8954 10 19 10C20.1046 10 21 10.8954 21 12C21 13.1046 20.1046 14 19 14C17.8954 14 17 13.1046 17 12Z" fill="currentColor"></path></svg>
						</span>
					</div>
				</li>
			)
		}
	}
}