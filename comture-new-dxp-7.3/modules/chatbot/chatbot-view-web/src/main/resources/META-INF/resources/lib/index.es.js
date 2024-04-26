import React from 'react';
import ReactDOM from 'react-dom';
import App from "./App";
import AppPage from "./AppPage";

export default function(elementId, propsMap) {	
	if(!propsMap.isPage)
		ReactDOM.render(
				<React.StrictMode>
					<App {...propsMap} ref={c=>this.chatApp=c}/>
				</React.StrictMode>, 
				document.getElementById(elementId)
		);
	else
		ReactDOM.render(
				<React.StrictMode>
					<AppPage {...propsMap} ref={c=>this.chatApp=c}/>
				</React.StrictMode>, 
				document.getElementById(elementId)
		);
	
	return this.chatApp;
}