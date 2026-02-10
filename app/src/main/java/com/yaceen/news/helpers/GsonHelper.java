package com.yaceen.news.helpers;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.yaceen.news.models.Article;
import java.lang.reflect.Type;
import java.util.List;

public class GsonHelper {
    public static List<Article> parseJson(String json) {
        Gson gson = new Gson();
        Type listType = new TypeToken<List<Article>>(){}.getType();
        return gson.fromJson(json, listType);
    }
}

