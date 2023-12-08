import React, {Component} from 'react';
import BotMessage from "./BotMessage";
import HumanMessage from "./HumanMessage";


export default class CardBody extends Component {
	
	componentDidUpdate() {
		 this.chatArea.scrollTop = this.chatArea.scrollHeight
	}
	
	render(){
		const {charactorIcon, messages} = this.props;
		
		return (
			<div className="card-body" ref={c=>this.chatArea=c} data-mdb-perfect-scrollbar="true">
				{
					messages.map((message, index) => {
						if(message.messager == "bot") return <BotMessage key={index} charactorIcon={charactorIcon} content={message.content} />
						else return <HumanMessage key={index} content={message.content} />
					})
				}
			</div>
		)
	}
}