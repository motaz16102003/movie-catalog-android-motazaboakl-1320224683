package com.example.moviecatalog;

import android.view.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.*;
import com.example.moviecatalog.databinding.ItemMovieBinding;
import java.util.Objects;
import java.util.function.IntConsumer;

class MovieAdapter extends ListAdapter<Movie, MovieAdapter.Holder> {
    private final IntConsumer onClick;

    MovieAdapter(IntConsumer onClick) {
        super(new DiffUtil.ItemCallback<Movie>() {
            @Override public boolean areItemsTheSame(@NonNull Movie a, @NonNull Movie b) {
                return a.getId() == b.getId();
            }
            @Override public boolean areContentsTheSame(@NonNull Movie a, @NonNull Movie b) {
                return a.getRating() == b.getRating()
                        && Objects.equals(a.getTitle(), b.getTitle())
                        && Objects.equals(a.getDescription(), b.getDescription())
                        && Objects.equals(a.getPosterResName(), b.getPosterResName());
            }
        });
        this.onClick = onClick;
    }

    static class Holder extends RecyclerView.ViewHolder {
        final ItemMovieBinding b;
        Holder(ItemMovieBinding b) { super(b.getRoot()); this.b = b; }
    }

    @NonNull @Override public Holder onCreateViewHolder(@NonNull ViewGroup parent, int type) {
        return new Holder(ItemMovieBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override public void onBindViewHolder(@NonNull Holder h, int position) {
        Movie m = getItem(position);
        h.b.title.setText(m.getTitle());
        h.b.rating.setText("★ " + m.getRating());
        h.b.description.setText(m.getDescription());
        h.b.poster.setImageResource(Movie.posterRes(h.itemView.getContext(), m.getPosterResName()));
        h.itemView.setOnClickListener(v -> onClick.accept(m.getId()));
    }
}
