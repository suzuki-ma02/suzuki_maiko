import React, {Component} from 'react';

export default class ChatChange extends Component {
	
	handleMouseDown() {
		const {isFull} = this.props;

		if(!isFull) {
			const {pageX, pageY} = event;
			const switchDirection = event.target.className;
			this.props.handleMouseDown(pageX, pageY, switchDirection);
		}
	}
	
	render(){
		const {isFull} = this.props;
		let cursor;
		if(isFull) cursor = "unset";
		
		return (
			<div className="changebox" onMouseDown={()=>this.handleMouseDown()}>
				<div className="top" style={{cursor}}></div>
				<div className="top-left" style={{cursor}}></div>
				<div className="left" style={{cursor}}></div>
				<div className="left-bottom" style={{cursor}}></div>
				<div className="bottom" style={{cursor}}></div>
				<div className="bottom-right" style={{cursor}}></div>
				<div className="right" style={{cursor}}></div>
				<div className="right-top" style={{cursor}}></div>
			</div>
		)
	}
}