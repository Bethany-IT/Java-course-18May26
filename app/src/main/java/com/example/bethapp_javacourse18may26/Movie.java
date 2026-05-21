package com.example.bethapp_javacourse18may26;

public class Movie {
    private String title;
    private int numberOfLikes;

    public Movie(String title, int numberOfLikes) {
        this.title = title;
        this.numberOfLikes = numberOfLikes;
    }

    public String getTitle() {
        return title;
    }

    public int getNumberOfLikes() {
        return numberOfLikes;
    }

    @Override
    public String toString() {
        return title + ": " + numberOfLikes;
    }
}
