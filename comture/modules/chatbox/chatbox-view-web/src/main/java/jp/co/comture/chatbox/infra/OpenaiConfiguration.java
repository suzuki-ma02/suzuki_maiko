package jp.co.comture.chatbox.infra;

import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.*;

import java.io.IOException;
import java.util.concurrent.TimeUnit;


public class OpenaiConfiguration {

    private static final String HEADER_KEY = "Content-Type";
    private static final String HEADER_VALUE = "application/json";
    private static final MediaType JSON_MEDIA = MediaType.parse("application/json; charset=utf-8");
    private final ObjectMapper objectMapper = new ObjectMapper();

    private final OkHttpClient client = new OkHttpClient.Builder()
            .connectTimeout(60, TimeUnit.SECONDS)
            .readTimeout(240, TimeUnit.SECONDS)
            .build();

    private Request getRequest(RequestBody requestBody) {
        return new Request.Builder()
                .url(Constant.URL)
                .post(requestBody)
                .addHeader(HEADER_KEY, HEADER_VALUE)
                .addHeader("Authorization", "Bearer " + Constant.API_KEY)
                .build();
    }
    public ChatGPTResponse callChatGPTApi(ChatGPTRequest chatGPTRequest) throws IOException {
        RequestBody requestBody = RequestBody.create(objectMapper.writeValueAsString(chatGPTRequest), JSON_MEDIA);
        Request request = getRequest(requestBody);
        try (Response response = client.newCall(request).execute()) {
            String responseStr = response.body() != null ? response.body().string() : "";
            if (!response.isSuccessful()) {
                throw new RuntimeException(responseStr);
            }
            return objectMapper.readValue(responseStr, ChatGPTResponse.class);
        }
    }

}
