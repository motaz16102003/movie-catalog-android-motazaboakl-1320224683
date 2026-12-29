package com.example.moviecatalog;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import java.util.List;

@Dao
public interface MovieDao {
    @Insert long insert(Movie movie);
    @Update void update(Movie movie);
    @Delete void delete(Movie movie);
    @Query("SELECT * FROM movies ORDER BY title COLLATE NOCASE") LiveData<List<Movie>> getAllMovies();
    @Query("SELECT * FROM movies WHERE id = :id") LiveData<Movie> getMovieById(int id);
}
