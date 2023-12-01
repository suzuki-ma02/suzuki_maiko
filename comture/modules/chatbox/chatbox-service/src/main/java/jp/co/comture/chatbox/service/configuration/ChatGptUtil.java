package jp.co.comture.chatbox.service.configuration;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import static jp.co.comture.chatbox.service.configuration.ChatGptConstant.*;

public class ChatGptUtil {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static ChatGPTResponse callChatGPTApi(ChatGPTRequest chatGPTRequest, String chatGptApiKey, String chatGptEndoPoint) throws IOException {

        HttpURLConnection con = (HttpURLConnection) new URL(chatGptEndoPoint).openConnection();
        con.setRequestMethod(POST);
        con.setRequestProperty(HEADER_KEY, HEADER_VALUE);
        con.setRequestProperty(HEADER_AUTH, "Bearer " + chatGptApiKey);
        String requestBody = mapper.writeValueAsString(chatGPTRequest);
        con.setDoOutput(true);
        con.getOutputStream().write(requestBody.getBytes());
        String apiResponse = new BufferedReader(new InputStreamReader(con.getInputStream())).lines()
                .reduce((a, b) -> a + b).get();
        if (apiResponse.equals("")) {
            throw new RuntimeException(apiResponse);
        }
        return mapper.readValue(apiResponse, ChatGPTResponse.class);
    }
}
