import React, {Component} from 'react';


export default class CardBody extends Component {
	
	render(){
		
		const {charactorIcon} = this.props;
		
		return (
			<div className="card-body" ref={c=>this.chatArea=c} data-mdb-perfect-scrollbar="true">
				<div className="d-flex flex-row justify-content-start">
					<img src={charactorIcon} alt="avatar 1" />
					<div>
						<p className="small p-2 ms-3 mb-1 rounded-3">Hi, What can I do for you?</p>
					</div>
				</div>
			</div>
		)
	}
}