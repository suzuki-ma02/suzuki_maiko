import React from 'react';
import ReactDOM from 'react-dom';
import App from "./App";

export default function(elementId, propsMap) {
	ReactDOM.render(
			<React.StrictMode>
				<App {...propsMap} />
			</React.StrictMode>, 
			document.getElementById(elementId)
	);
}