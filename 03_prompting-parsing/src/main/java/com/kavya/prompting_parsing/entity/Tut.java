package com.kavya.prompting_parsing.entity;

public class Tut {
    private String title;
    private String body;
    private String createdAt;

    public Tut(String title, String body, String createdAt) {
        this.title = title;
        this.body = body;
        this.createdAt = createdAt;
    }

    public Tut() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Tut { Title: "+title +"\n"+"Body :"+ body +"\n"+"created At :"+createdAt +"}";
    }
}
