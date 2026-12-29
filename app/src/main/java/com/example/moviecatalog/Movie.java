package com.example.moviecatalog;

import android.content.Context;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "movies")
public class Movie {
    @PrimaryKey(autoGenerate = true) private int id;
    private String title, description, posterResName, genre, externalUrl;
    private double rating;
    private int releaseYear;

    public Movie() {}  // used by Room

    @Ignore
    public Movie(String title, double rating, String description, String posterResName,
                 int releaseYear, String genre, String externalUrl) {
        this.title = title; this.rating = rating; this.description = description;
        this.posterResName = posterResName; this.releaseYear = releaseYear;
        this.genre = genre; this.externalUrl = externalUrl;
    }

    /** Resolves the stored drawable name, falling back to a default poster. */
    static int posterRes(Context c, String name) {
        int res = c.getResources().getIdentifier(name, "drawable", c.getPackageName());
        return res != 0 ? res : R.drawable.poster_plum;
    }

    public int getId() { return id; }
    public void setId(int v) { id = v; }
    public String getTitle() { return title; }
    public void setTitle(String v) { title = v; }
    public double getRating() { return rating; }
    public void setRating(double v) { rating = v; }
    public String getDescription() { return description; }
    public void setDescription(String v) { description = v; }
    public String getPosterResName() { return posterResName; }
    public void setPosterResName(String v) { posterResName = v; }
    public int getReleaseYear() { return releaseYear; }
    public void setReleaseYear(int v) { releaseYear = v; }
    public String getGenre() { return genre; }
    public void setGenre(String v) { genre = v; }
    public String getExternalUrl() { return externalUrl; }
    public void setExternalUrl(String v) { externalUrl = v; }
}
