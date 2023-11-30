package jp.co.comture.chatbox.infra;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import static jp.co.comture.chatbox.infra.Constant.*;


public class OpenaiConfiguration {

    private final ObjectMapper mapper = new ObjectMapper();

    public ChatGPTResponse callChatGPTApi(ChatGPTRequest chatGPTRequest) throws IOException {

        HttpURLConnection con = (HttpURLConnection) new URL(URL).openConnection();
        con.setRequestMethod(POST);
        con.setRequestProperty(HEADER_KEY, HEADER_VALUE);
        con.setRequestProperty(HEADER_AUTH, "Bearer " + API_KEY);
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
