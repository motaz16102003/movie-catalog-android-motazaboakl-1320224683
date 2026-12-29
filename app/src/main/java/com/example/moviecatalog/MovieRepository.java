package com.example.moviecatalog;

import android.app.Application;
import androidx.lifecycle.LiveData;
import java.util.List;

/** Single access point to data; writes run off the main thread. */
public class MovieRepository {
    private final MovieDao dao;
    MovieRepository(Application app) { dao = AppDatabase.get(app).movieDao(); }
    LiveData<List<Movie>> getAll() { return dao.getAllMovies(); }
    LiveData<Movie> getById(int id) { return dao.getMovieById(id); }
    void insert(Movie m) { AppDatabase.IO.execute(() -> dao.insert(m)); }
    void update(Movie m) { AppDatabase.IO.execute(() -> dao.update(m)); }
    void delete(Movie m) { AppDatabase.IO.execute(() -> dao.delete(m)); }
}
