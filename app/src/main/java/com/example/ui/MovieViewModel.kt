package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.Movie
import com.example.data.MovieRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class MovieViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: MovieRepository

    init {
        val database = AppDatabase.getDatabase(application)
        repository = MovieRepository(database.watchlistDao())
    }

    // Expose watchlist reactively
    val watchlist: StateFlow<List<Movie>> = repository.watchlist
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Trending Catalog
    val trendingMovies: List<Movie> = repository.getTrendingMovies()

    // Featured Hero Movie
    val featuredMovie: Movie = repository.getFeaturedMovie()

    // Selected Movie for details view
    private val _selectedMovie = MutableStateFlow<Movie?>(null)
    val selectedMovie: StateFlow<Movie?> = _selectedMovie.asStateFlow()

    // Currently playing video
    private val _playingMovie = MutableStateFlow<Movie?>(null)
    val playingMovie: StateFlow<Movie?> = _playingMovie.asStateFlow()

    // Search query and results
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    val searchResults: StateFlow<List<Movie>> = _searchQuery
        .debounce(300)
        .map { query ->
            repository.searchMovies(query)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = trendingMovies
        )

    fun selectMovie(movie: Movie?) {
        _selectedMovie.value = movie
    }

    fun playMovie(movie: Movie?) {
        _playingMovie.value = movie
    }

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    // Toggle movie in Watchlist Room Db
    fun toggleWatchlist(movie: Movie) {
        viewModelScope.launch {
            val isCurrentSaved = watchlist.value.any { it.id == movie.id }
            if (isCurrentSaved) {
                repository.removeFromWatchlist(movie.id)
            } else {
                repository.addToWatchlist(movie)
            }
        }
    }

    fun isMovieInWatchlist(movieId: String): Flow<Boolean> {
        return repository.isMovieInWatchlist(movieId)
    }

    // ViewModel Factory class
    companion object {
        fun provideFactory(application: Application): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return MovieViewModel(application) as T
                }
            }
    }
}
