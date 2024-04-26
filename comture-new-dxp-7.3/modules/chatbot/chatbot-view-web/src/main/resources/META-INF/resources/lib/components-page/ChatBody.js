import React, {Component} from 'react';
import BotMessage from "./BotMessage";
import HumanMessage from "./HumanMessage";

export default class ChatBody extends Component {
	
	render(){
		const {charactorIcon, messages, darkClass} = this.props;
		return (
			<div className={"card-body " + darkClass} ref={c=>this.chatArea=c} data-mdb-perfect-scrollbar="true">
				{
					messages.map((message, index) => {
						if(message.isBot) return <BotMessage key={index} charactorIcon={charactorIcon} content={message.content} darkClass={darkClass} />
						else return <HumanMessage key={index} content={message.content} />
					})
				}
			</div>
		)
	}
}