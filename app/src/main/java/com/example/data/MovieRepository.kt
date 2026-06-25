package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MovieRepository(private val watchlistDao: WatchlistDao) {

    // Get the cached watchlist reactively mapped to Movie objects
    val watchlist: Flow<List<Movie>> = watchlistDao.getWatchlist().map { list ->
        list.map { it.toMovie() }
    }

    // Check if a movie is bookmarked in the watchlist
    fun isMovieInWatchlist(movieId: String): Flow<Boolean> {
        return watchlistDao.isInWatchlist(movieId)
    }

    // Add a movie to local secure cache / watchlist
    suspend fun addToWatchlist(movie: Movie) {
        watchlistDao.addToWatchlist(movie.toWatchlistMovie())
    }

    // Remove from local cache / watchlist
    suspend fun removeFromWatchlist(movieId: String) {
        watchlistDao.removeFromWatchlist(movieId)
    }

    // Query static catalog
    fun getMovie(id: String): Movie? {
        return MovieCatalog.getMovieById(id)
    }

    fun getFeaturedMovie(): Movie {
        return MovieCatalog.movies.first { it.isFeatured }
    }

    fun getTrendingMovies(): List<Movie> {
        return MovieCatalog.movies
    }

    fun searchMovies(query: String): List<Movie> {
        if (query.isBlank()) return MovieCatalog.movies
        return MovieCatalog.movies.filter {
            it.title.contains(query, ignoreCase = true) ||
            it.genre.contains(query, ignoreCase = true) ||
            it.description.contains(query, ignoreCase = true)
        }
    }
}
