package com.example.moviecatalog;

import android.os.Bundle;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.example.moviecatalog.databinding.ActivityEditBinding;
import java.util.Arrays;

/** Add (no id) or edit (with id). Typed text survives rotation automatically. */
public class EditActivity extends AppCompatActivity {
    private static final String[] POSTERS = {"poster_plum", "poster_teal", "poster_red", "poster_blue", "poster_gold"};
    private ActivityEditBinding b;
    private boolean loaded;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        b = ActivityEditBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
        int id = getIntent().getIntExtra("id", 0);
        setTitle(id == 0 ? "Add movie" : "Edit movie");
        b.poster.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Plum poster", "Teal poster", "Red poster", "Blue poster", "Gold poster"}));
        MovieViewModel vm = new ViewModelProvider(this).get(MovieViewModel.class);

        loaded = state != null && state.getBoolean("loaded");
        if (id != 0 && !loaded) vm.getMovie(id).observe(this, m -> {
            if (m == null || loaded) return;  // fill the form only once
            loaded = true;
            b.title.setText(m.getTitle());
            b.rating.setText(String.valueOf(m.getRating()));
            b.year.setText(String.valueOf(m.getReleaseYear()));
            b.genre.setText(m.getGenre());
            b.url.setText(m.getExternalUrl());
            b.description.setText(m.getDescription());
            b.poster.setSelection(Math.max(0, Arrays.asList(POSTERS).indexOf(m.getPosterResName())));
        });

        b.btnSave.setOnClickListener(v -> {
            String title = text(b.title), genre = text(b.genre), url = text(b.url);
            double rating;
            int year;
            try {
                rating = Double.parseDouble(text(b.rating));
                year = Integer.parseInt(text(b.year));
            } catch (NumberFormatException e) { toast("Enter a valid rating and year"); return; }
            if (title.isEmpty() || genre.isEmpty() || !(rating >= 0 && rating <= 10)
                    || year < 1888 || year > 2100
                    || !(url.isEmpty() || url.startsWith("https://") || url.startsWith("http://"))) {
                toast("Check title, genre, rating (0–10), year and link");
                return;
            }
            Movie m = new Movie(title, rating, text(b.description),
                    POSTERS[b.poster.getSelectedItemPosition()], year, genre, url);
            v.setEnabled(false);  // prevents double saves
            if (id == 0) { vm.insert(m); toast("Movie added"); }
            else { m.setId(id); vm.update(m); toast("Movie updated"); }
            finish();
        });
    }

    @Override protected void onSaveInstanceState(@NonNull Bundle out) {
        super.onSaveInstanceState(out);
        out.putBoolean("loaded", loaded);
    }

    @Override public boolean onSupportNavigateUp() { finish(); return true; }

    private String text(EditText e) { return e.getText().toString().trim(); }
    private void toast(String s) { Toast.makeText(this, s, Toast.LENGTH_SHORT).show(); }
}
