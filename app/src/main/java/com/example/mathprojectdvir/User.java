package com.example.mathprojectdvir;

import android.graphics.Bitmap;
import android.net.Uri;

public class User {
    // תכונות השחקן
    private String username;
    private int score;
    private int rate;
    private Uri uri;
    private Bitmap bitmap;
    private long id;

    // פעולה בונה: מקבלת רק את שם המשתמש
    public User(String username) {
        this.username = username;
        score = 0;
        rate = 0;
    }

    // get ו-set לכל התכונות

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getRate() {
        return rate;
    }

    public void setRate(int rate) {
        this.rate = rate;
    }

    public Uri getUri() {
        return uri;
    }

    public void setUri(Uri uri) {
        this.uri = uri;
    }

    public Bitmap getBitmap() {
        return bitmap;
    }

    public void setBitmap(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }
}
