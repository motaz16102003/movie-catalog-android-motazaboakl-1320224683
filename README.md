# Movie Catalog by motaz abo aqel 1320224683
An Android app (Java) to browse, add, edit, delete and share movies, stored locally with Room.

## Architecture (MVVM)
`Activity -> MovieViewModel -> MovieRepository -> MovieDao -> Room`

- LiveData updates the UI whenever the table changes.
- Writes run on a background ExecutorService.
- Sample movies are inserted once, when the database is created.
- The list/grid choice is saved in SharedPreferences.
- Implicit intents open the movie page and share details.
- Posters are bundled placeholder gradients.
