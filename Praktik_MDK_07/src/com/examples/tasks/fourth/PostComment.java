package com.examples.tasks.fourth;

import java.util.Arrays;

public class PostComment {
    private String text; // содержание комментария
    private String[] whoLiked; // кто поддержал

    public void setText(String text) {
        this.text = text;
    }

    public void setWhoLiked(String[] whoLiked) {
        this.whoLiked = whoLiked;
    }

    @Override
    public String toString() {
        return "com.examples.tasks.fourth.PostComment{text='" + text + "', whoLiked=" + Arrays.toString(whoLiked) + "}";
    }
}