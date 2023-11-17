import React, {Component} from 'react';

export default class CardFooter extends Component {
	
	sendMessage() {
		this.props.sendMessage(this.exampleFormControlInput1.value);
		this.exampleFormControlInput1.value = '';
	}
	
	render(){
		return (
			<div className="card-footer text-muted d-flex justify-content-start align-items-center p-2">
				<input type="text" className="form-control form-control-lg" ref={c=>this.exampleFormControlInput1=c} placeholder="＊ここに質問を短文で入力" />
				<button onClick={()=>this.sendMessage()} className="btn btn-primary btn-sm" data-mdb-ripple-color="dark"><i className="icon-location-arrow"></i></button>
			</div>

		)
	}
}