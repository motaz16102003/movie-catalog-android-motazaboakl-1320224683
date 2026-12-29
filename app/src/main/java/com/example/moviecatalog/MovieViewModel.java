package com.example.moviecatalog;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import java.util.List;

public class MovieViewModel extends AndroidViewModel {
    private final MovieRepository repo;
    private final LiveData<List<Movie>> movies;
    public MovieViewModel(@NonNull Application app) {
        super(app);
        repo = new MovieRepository(app);
        movies = repo.getAll();
    }
    LiveData<List<Movie>> getMovies() { return movies; }
    LiveData<Movie> getMovie(int id) { return repo.getById(id); }
    void insert(Movie m) { repo.insert(m); }
    void update(Movie m) { repo.update(m); }
    void delete(Movie m) { repo.delete(m); }
}
