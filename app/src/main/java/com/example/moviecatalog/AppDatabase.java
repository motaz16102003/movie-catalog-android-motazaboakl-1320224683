package com.example.moviecatalog;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.room.*;
import androidx.sqlite.db.SupportSQLiteDatabase;
import java.util.concurrent.*;

@Database(entities = {Movie.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    static final ExecutorService IO = Executors.newSingleThreadExecutor();
    private static volatile AppDatabase instance;

    public abstract MovieDao movieDao();

    static AppDatabase get(Context context) {
        if (instance == null) synchronized (AppDatabase.class) {
            if (instance == null) instance = Room.databaseBuilder(context.getApplicationContext(),
                    AppDatabase.class, "movies.db").addCallback(SEED).build();
        }
        return instance;
    }

    /** Runs only when the database file is first created, inside the same transaction. */
    private static final Callback SEED = new Callback() {
        @Override public void onCreate(@NonNull SupportSQLiteDatabase db) {
            add(db, "Inception", 8.8, "A thief who steals secrets through dreams is asked to plant an idea instead.", "poster_blue", 2010, "Sci-Fi", "tt1375666");
            add(db, "Interstellar", 8.7, "Explorers travel through a wormhole to find humanity a new home.", "poster_teal", 2014, "Sci-Fi", "tt0816692");
            add(db, "The Dark Knight", 9.0, "Batman faces the Joker, who wants to plunge Gotham into chaos.", "poster_plum", 2008, "Action", "tt0468569");
            add(db, "Spirited Away", 8.6, "A girl must work in a bathhouse for spirits to save her parents.", "poster_red", 2001, "Animation", "tt0245429");
            add(db, "Parasite", 8.5, "A struggling family works its way into a wealthy household.", "poster_gold", 2019, "Thriller", "tt6751668");
        }
        private void add(SupportSQLiteDatabase db, String title, double rating, String text,
                         String poster, int year, String genre, String imdbId) {
            db.execSQL("INSERT INTO movies(title,rating,description,posterResName,releaseYear,genre,externalUrl) VALUES(?,?,?,?,?,?,?)",
                    new Object[]{title, rating, text, poster, year, genre, "https://www.imdb.com/title/" + imdbId + "/"});
        }
    };
}
