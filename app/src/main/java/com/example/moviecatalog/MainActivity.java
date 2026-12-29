package com.example.moviecatalog;

import android.content.*;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.*;
import com.example.moviecatalog.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private static final String KEY_GRID = "grid";
    private ActivityMainBinding b;
    private SharedPreferences prefs;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        b = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
        prefs = getSharedPreferences("settings", MODE_PRIVATE);

        MovieAdapter adapter = new MovieAdapter(id ->
                startActivity(new Intent(this, DetailsActivity.class).putExtra("id", id)));
        b.recycler.setAdapter(adapter);
        applyLayout();

        new ViewModelProvider(this).get(MovieViewModel.class).getMovies().observe(this, movies -> {
            adapter.submitList(movies);
            b.empty.setVisibility(movies.isEmpty() ? View.VISIBLE : View.GONE);
        });

        b.btnAdd.setOnClickListener(v -> startActivity(new Intent(this, EditActivity.class)));
        b.btnLayout.setOnClickListener(v -> {
            boolean grid = !prefs.getBoolean(KEY_GRID, false);
            prefs.edit().putBoolean(KEY_GRID, grid).apply();
            applyLayout();
            Toast.makeText(this, grid ? "Grid layout" : "List layout", Toast.LENGTH_SHORT).show();
        });
    }

    private void applyLayout() {
        boolean grid = prefs.getBoolean(KEY_GRID, false);
        int span = getResources().getConfiguration().orientation == Configuration.ORIENTATION_LANDSCAPE ? 3 : 2;
        b.recycler.setLayoutManager(grid ? new GridLayoutManager(this, span) : new LinearLayoutManager(this));
        b.btnLayout.setText(grid ? "Show as list" : "Show as grid");
    }
}
