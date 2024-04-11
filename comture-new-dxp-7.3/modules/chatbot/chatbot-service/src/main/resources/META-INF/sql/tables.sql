create table ai_chat_new (
	chatId VARCHAR(75) not null primary key,
	userId LONG,
	title VARCHAR(75) null,
	sortNumber INTEGER,
	createDate DATE null,
	modifiedDate DATE null
);
create table ai_message_new (
	messageId VARCHAR(75) not null primary key,
	openAiMessageId VARCHAR(75) null,
	chatId VARCHAR(75) null,
	isBot BOOLEAN,
	content TEXT null,
	token DOUBLE,
	createDate DATE null
);