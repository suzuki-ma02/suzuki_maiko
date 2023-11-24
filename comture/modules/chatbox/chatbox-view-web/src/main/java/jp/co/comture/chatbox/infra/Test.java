package jp.co.comture.chatbox.infra;

import lombok.SneakyThrows;

import java.util.Arrays;

public class Test {

    @SneakyThrows
    public static void main(String[] args) {
        OpenaiConfiguration configuration = new OpenaiConfiguration();
        ChatGPTRequest gptRequest = new ChatGPTRequest();
        Message message = new Message();
        message.setContent("how to cook");
        gptRequest.setMessages(Arrays.asList(message));
        ChatGPTResponse chatGPTResponse = configuration.callChatGPTApi(gptRequest);
        System.out.println(chatGPTResponse.toString());
//        System.out.println(chatGPTResponse.getChoices().get(0).getContent());

    }
}
