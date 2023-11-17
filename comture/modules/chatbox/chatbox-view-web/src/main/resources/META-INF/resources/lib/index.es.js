import React from 'react';
import ReactDOM from 'react-dom';
import App from "./App";

export default function(elementId) {
	ReactDOM.render(
			<React.StrictMode>
				<App />
			</React.StrictMode>, 
			document.getElementById(elementId)
	);
}