package com.example.moviecatalog;

import android.content.*;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.example.moviecatalog.databinding.ActivityDetailsBinding;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class DetailsActivity extends AppCompatActivity {
    private Movie movie;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        ActivityDetailsBinding b = ActivityDetailsBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());
        MovieViewModel vm = new ViewModelProvider(this).get(MovieViewModel.class);
        int id = getIntent().getIntExtra("id", 0);

        vm.getMovie(id).observe(this, m -> {
            if (m == null) { finish(); return; }  // deleted or missing
            movie = m;
            b.poster.setImageResource(Movie.posterRes(this, m.getPosterResName()));
            b.title.setText(m.getTitle());
            b.info.setText("★ " + m.getRating() + "/10, " + m.getReleaseYear() + ", " + m.getGenre());
            b.description.setText(m.getDescription());
        });

        // Implicit intents
        b.btnWeb.setOnClickListener(v -> {
            if (movie == null) return;
            String url = movie.getExternalUrl();
            if (url == null || url.isEmpty()) { toast("No website saved"); return; }
            try {
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
            } catch (ActivityNotFoundException e) { toast("No app can open this link"); }
        });
        b.btnShare.setOnClickListener(v -> {
            if (movie == null) return;
            Intent send = new Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT,
                    movie.getTitle() + " (" + movie.getReleaseYear() + ") " + movie.getExternalUrl());
            startActivity(Intent.createChooser(send, "Share movie"));
        });
        b.btnEdit.setOnClickListener(v ->
                startActivity(new Intent(this, EditActivity.class).putExtra("id", id)));
        b.btnDelete.setOnClickListener(v -> {
            if (movie == null) return;
            new MaterialAlertDialogBuilder(this)
                    .setTitle("Delete " + movie.getTitle() + "?")
                    .setNegativeButton("Cancel", null)
                    .setPositiveButton("Delete", (d, w) -> {
                        vm.delete(movie);
                        toast("Movie deleted");
                        finish();
                    }).show();
        });
    }

    @Override public boolean onSupportNavigateUp() { finish(); return true; }

    private void toast(String s) { Toast.makeText(this, s, Toast.LENGTH_SHORT).show(); }
}
