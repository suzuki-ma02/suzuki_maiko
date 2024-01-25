import React from 'react';
import ReactDOM from 'react-dom';
import App from "./App";

export default function(elementId, propsMap) {
	ReactDOM.render(
			<React.StrictMode>
				<App {...propsMap} ref={c=>this.chatApp=c}/>
			</React.StrictMode>, 
			document.getElementById(elementId)
	);
	
	return this.chatApp;
}