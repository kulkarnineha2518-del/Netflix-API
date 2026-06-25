package com.example.data

import com.example.R

data class Movie(
    val id: String,
    val title: String,
    val genre: String,
    val description: String,
    val posterResId: Int,
    val videoUrl: String,
    val duration: String,
    val releaseYear: Int,
    val rating: String,
    val isFeatured: Boolean = false
)

fun Movie.toWatchlistMovie(): WatchlistMovie {
    return WatchlistMovie(
        id = id,
        title = title,
        genre = genre,
        description = description,
        posterResId = posterResId,
        videoUrl = videoUrl,
        duration = duration,
        releaseYear = releaseYear,
        rating = rating
    )
}

fun WatchlistMovie.toMovie(): Movie {
    return Movie(
        id = id,
        title = title,
        genre = genre,
        description = description,
        posterResId = posterResId,
        videoUrl = videoUrl,
        duration = duration,
        releaseYear = releaseYear,
        rating = rating
    )
}

object MovieCatalog {
    val movies = listOf(
        Movie(
            id = "1",
            title = "Stellar Odyssey",
            genre = "Sci-Fi / Space Opera",
            description = "A crew of elite astronauts embark on a high-stakes voyage through an uncharted nebula in search of a new home for humanity, facing cosmic anomalies and their own deepest fears.",
            posterResId = R.drawable.img_hero_banner_1782379418773,
            videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/TearsOfSteel.mp4",
            duration = "2h 15m",
            releaseYear = 2026,
            rating = "PG-13",
            isFeatured = true
        ),
        Movie(
            id = "2",
            title = "Neon Tokyo: Overdrive",
            genre = "Cyberpunk / Thriller",
            description = "In the rain-slicked streets of a futuristic metropolis, a rogue netrunner uncovers a corporate conspiracy that threatens to rewrite human consciousness.",
            posterResId = R.drawable.img_poster_neon_1782379437416,
            videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4",
            duration = "1h 58m",
            releaseYear = 2025,
            rating = "R"
        ),
        Movie(
            id = "3",
            title = "Chronicles of Eldoria",
            genre = "Epic Fantasy / Adventure",
            description = "A young scholar discovers a magical ancient portal hidden within an enchanted forest, leading to a majestic realm of dragons, legends, and forgotten magic.",
            posterResId = R.drawable.img_poster_fantasy_1782379452699,
            videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4",
            duration = "2h 32m",
            releaseYear = 2026,
            rating = "PG"
        ),
        Movie(
            id = "4",
            title = "Whispers in the Cosmos",
            genre = "Anime / Fantasy",
            description = "Two star-crossed friends separated by dimensions communicate through a celestial rift in the clouds, coordinating a destiny to save their respective worlds.",
            posterResId = R.drawable.img_poster_anime_1782379466703,
            videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4",
            duration = "1h 45m",
            releaseYear = 2024,
            rating = "G"
        )
    )

    fun getMovieById(id: String): Movie? {
        return movies.find { it.id == id }
    }
}
