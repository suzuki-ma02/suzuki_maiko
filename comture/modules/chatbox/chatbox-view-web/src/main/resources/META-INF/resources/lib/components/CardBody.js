import React, {Component} from 'react';
import BotMessage from "./BotMessage";
import HumanMessage from "./HumanMessage";


export default class CardBody extends Component {
	
	componentDidUpdate() {
		const {fromTop} = this.props;
		
		if(fromTop) {
			this.chatArea.scrollTop = 0;
		}else {
			this.chatArea.scrollTop = this.chatArea.scrollHeight
		}
	}
	
	render(){
		const {charactorIcon, messages} = this.props;
		
		return (
			<div className="card-body" ref={c=>this.chatArea=c} data-mdb-perfect-scrollbar="true">
				{
					messages.map((message, index) => {
						if(message.isBot) return <BotMessage key={index} charactorIcon={charactorIcon} content={message.content} />
						else return <HumanMessage key={index} content={message.content} />
					})
				}
			</div>
		)
	}
}