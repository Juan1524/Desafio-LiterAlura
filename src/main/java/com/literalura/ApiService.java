package com.literalura;

import com.google.gson.*;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class ApiService {
    private final OkHttpClient client = new OkHttpClient();
    private final Gson gson = new Gson();

    public Book searchBook(String title) {
        try {
            String url = "https://gutendex.com/books" + title.replace(" ", "%20");
            Request request = new Request.Builder().url(url).build();
            Response response = client.newCall(request).execute();

            if (response.isSuccessful()) {
                String json = response.body().string();
                JsonObject obj = JsonParser.parseString(json).getAsJsonObject();
                JsonArray results = obj.getAsJsonArray("results");

                if (results.size() > 0) {
                    JsonObject bookJson = results.get(0).getAsJsonObject();
                    String bookTitle = bookJson.get("title").getAsString();
                    String lang = bookJson.getAsJsonArray("languages").get(0).getAsString();
                    JsonObject authorJson = bookJson.getAsJsonArray("authors").get(0).getAsJsonObject();
                    String authorName = authorJson.get("name").getAsString();
                    int year = authorJson.get("birth_year").isJsonNull() ? 0 : authorJson.get("birth_year").getAsInt();
                    return new Book(bookTitle, new Author(authorName, year), lang);
                }
            }
        } catch (Exception e) {
            System.out.println("Error API: " + e.getMessage());
        }
        return null;
    }
}
