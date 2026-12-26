package com.shalenmathew.movieflix.core.utils

import com.shalenmathew.movieflix.BuildConfig
import com.shalenmathew.movieflix.data.model.ImageDetailResponse
import com.shalenmathew.movieflix.data.model.TVDetailResponse
import com.shalenmathew.movieflix.data.model.TVEpisodeResponse
import com.shalenmathew.movieflix.data.model.TVSeasonBasicResponse
import com.shalenmathew.movieflix.data.model.TVSeasonResponse
import com.shalenmathew.movieflix.data.model.TVImagesResponse
import com.shalenmathew.movieflix.domain.model.ActorDetail
import com.shalenmathew.movieflix.domain.model.CastMember
import com.shalenmathew.movieflix.domain.model.CrewMember
import com.shalenmathew.movieflix.domain.model.HomeFeed
import com.shalenmathew.movieflix.domain.model.HomeFeedData
import com.shalenmathew.movieflix.domain.model.IN
import com.shalenmathew.movieflix.domain.model.MediaVideoResult
import com.shalenmathew.movieflix.domain.model.MediaVideoResultList
import com.shalenmathew.movieflix.domain.model.MovieList
import com.shalenmathew.movieflix.domain.model.MovieResult
import com.shalenmathew.movieflix.domain.model.Provider
import com.shalenmathew.movieflix.domain.model.Results
import com.shalenmathew.movieflix.domain.model.TVDetail
import com.shalenmathew.movieflix.domain.model.TVEpisode
import com.shalenmathew.movieflix.domain.model.TVSeason
import com.shalenmathew.movieflix.domain.model.TVSeasonBasic
import com.shalenmathew.movieflix.domain.model.WatchProviders

object PlaceholderMovies {

    private const val DRAWABLE_PREFIX = "drawable:"
    private const val IMG_SCIFI = "${DRAWABLE_PREFIX}img_movie_scifi_1797794183198"
    private const val IMG_CYBERPUNK = "${DRAWABLE_PREFIX}img_movie_cyberpunk_1797794183255"
    private const val IMG_FANTASY = "${DRAWABLE_PREFIX}img_movie_fantasy_1797794184647"
    private const val IMG_ACTION = "${DRAWABLE_PREFIX}img_movie_action_1797794184260"
    private const val IMG_THRILLER = "${DRAWABLE_PREFIX}img_movie_thriller_1797794184370"

    private val allDrawables = listOf(
        IMG_SCIFI,
        IMG_CYBERPUNK,
        IMG_FANTASY,
        IMG_ACTION,
        IMG_THRILLER
    )

    // Public, embed-friendly YouTube video IDs (Blender Open Movies & CC trailers)
    private val trailerVideoKeys = mapOf(
        900001 to "R6MlUcmOul8", // Orbit Beyond -> Cosmos Laundromat
        900002 to "mN0zPOpADL4", // Neon Kyoto -> Agent 327
        900003 to "eRsGyueVLvQ", // Crown of Aurora -> Sintel
        900004 to "aqz-KE-bpKQ", // Redline Horizon -> Big Buck Bunny 60fps
        900005 to "WhWc3b3KhnY", // The Storm Keeper -> Spring
        900006 to "mN0zPOpADL4", // Midnight Circuit
        900007 to "R6MlUcmOul8", // Rings of Saturnia
        900008 to "eRsGyueVLvQ", // Obsidian Watch
        900009 to "aqz-KE-bpKQ", // Dust & Thunder
        900010 to "WhWc3b3KhnY"  // Blackwater Beacon
    )

    fun hasValidApiKey(): Boolean {
        val key = BuildConfig.MOVIE_API_KEY.trim()
        return key.isNotEmpty() && !key.equals("your_api_key_here", ignoreCase = true)
    }

    fun isPlaceholderPath(path: String?): Boolean {
        return path?.contains(DRAWABLE_PREFIX) == true
    }

    fun isPlaceholderId(id: Int?): Boolean {
        return id != null && id in 900001..900999
    }

    val allMovies: List<MovieResult> = listOf(
        MovieResult(
            id = 900001,
            title = "Orbit Beyond",
            originalTitle = "Orbit Beyond",
            overview = "When a lone deep-space surveyor picks up a repeating harmonic signal from a ringed gas giant, she discovers an abandoned station hiding Earth's forgotten origin.",
            posterPath = IMG_SCIFI,
            backdropPath = IMG_SCIFI,
            genreIds = listOf(878, 12, 18),
            releaseDate = "2026-04-17",
            voteAverage = 8.6,
            originalLanguage = "en",
            mediaType = "movie"
        ),
        MovieResult(
            id = 900002,
            title = "Neon Kyoto",
            originalTitle = "Neon Kyoto",
            overview = "In a rain-drenched cybernetic district ruled by rival syndicates, a rogue memory courier must deliver one unencrypted chip before sunrise.",
            posterPath = IMG_CYBERPUNK,
            backdropPath = IMG_CYBERPUNK,
            genreIds = listOf(878, 53, 80),
            releaseDate = "2026-02-28",
            voteAverage = 8.4,
            originalLanguage = "en",
            mediaType = "movie"
        ),
        MovieResult(
            id = 900003,
            name = "Crown of Aurora",
            title = "Crown of Aurora",
            originalTitle = "Crown of Aurora",
            overview = "Beneath flickering northern skies, exiled heirs of an obsidian citadel race to reforge a shattered pact before an eternal winter consumes the realm.",
            posterPath = IMG_FANTASY,
            backdropPath = IMG_FANTASY,
            genreIds = listOf(14, 12, 18),
            releaseDate = "2025-11-14",
            voteAverage = 8.9,
            originalLanguage = "en",
            mediaType = "tv"
        ),
        MovieResult(
            id = 900004,
            title = "Redline Horizon",
            originalTitle = "Redline Horizon",
            overview = "A disgraced stunt driver takes one last cross-desert run across scorching red-rock highways to outrun both a cartel and the clock.",
            posterPath = IMG_ACTION,
            backdropPath = IMG_ACTION,
            genreIds = listOf(28, 53),
            releaseDate = "2026-06-05",
            voteAverage = 7.9,
            originalLanguage = "en",
            mediaType = "movie"
        ),
        MovieResult(
            id = 900005,
            title = "The Storm Keeper",
            originalTitle = "The Storm Keeper",
            overview = "Trapped on a jagged sea cliff during the worst gale in a century, a lighthouse keeper uncovers distress flares coming from a ship that vanished twenty years ago.",
            posterPath = IMG_THRILLER,
            backdropPath = IMG_THRILLER,
            genreIds = listOf(9648, 53, 18),
            releaseDate = "2026-01-23",
            voteAverage = 8.2,
            originalLanguage = "en",
            mediaType = "movie"
        ),
        MovieResult(
            id = 900006,
            name = "Midnight Circuit",
            title = "Midnight Circuit",
            originalTitle = "Midnight Circuit",
            overview = "An underground detective investigates impossible disappearances linked to a forbidden arcade network hidden beneath the city.",
            posterPath = IMG_CYBERPUNK,
            backdropPath = IMG_CYBERPUNK,
            genreIds = listOf(80, 9648, 878),
            releaseDate = "2025-10-10",
            voteAverage = 8.1,
            originalLanguage = "ja",
            mediaType = "tv"
        ),
        MovieResult(
            id = 900007,
            title = "Rings of Saturnia",
            originalTitle = "Rings of Saturnia",
            overview = "Two estranged sisters reunite aboard a drifting research craft where time moves backward every twelve hours.",
            posterPath = IMG_SCIFI,
            backdropPath = IMG_SCIFI,
            genreIds = listOf(878, 18),
            releaseDate = "2025-09-19",
            voteAverage = 7.8,
            originalLanguage = "en",
            mediaType = "movie"
        ),
        MovieResult(
            id = 900008,
            name = "Obsidian Watch",
            title = "Obsidian Watch",
            originalTitle = "Obsidian Watch",
            overview = "High above the clouds, young sentinels defend the last bridge connecting the mortal valleys to the sleeping peaks.",
            posterPath = IMG_FANTASY,
            backdropPath = IMG_FANTASY,
            genreIds = listOf(16, 14, 28),
            releaseDate = "2026-03-12",
            voteAverage = 8.7,
            originalLanguage = "ja",
            mediaType = "tv"
        ),
        MovieResult(
            id = 900009,
            title = "Dust & Thunder",
            originalTitle = "Dust & Thunder",
            overview = "Three rival mechanics build a single interceptor from salvaged wreckage to challenge an undefeated desert racing league.",
            posterPath = IMG_ACTION,
            backdropPath = IMG_ACTION,
            genreIds = listOf(28, 12, 35),
            releaseDate = "2025-07-04",
            voteAverage = 7.5,
            originalLanguage = "en",
            mediaType = "movie"
        ),
        MovieResult(
            id = 900010,
            name = "Blackwater Beacon",
            title = "Blackwater Beacon",
            originalTitle = "Blackwater Beacon",
            overview = "A coastal town wakes to find its harbor frozen in mid-July and only the automated lighthouse beam still moving.",
            posterPath = IMG_THRILLER,
            backdropPath = IMG_THRILLER,
            genreIds = listOf(9648, 27, 18),
            releaseDate = "2025-12-05",
            voteAverage = 8.3,
            originalLanguage = "en",
            mediaType = "tv"
        )
    )

    private val placeholderActors: List<ActorDetail> = listOf(
        ActorDetail(
            id = 910001,
            name = "Elena Vance",
            biography = "Elena Vance is known for emotionally grounded performances across science-fiction epics and atmospheric thrillers. Born in Reykjavik and trained in London, she has headlined several acclaimed independent and studio productions.",
            birthday = "1992-05-14",
            placeOfBirth = "Reykjavik, Iceland",
            profilePath = IMG_SCIFI,
            backdropImagePath = IMG_SCIFI,
            knownForDepartment = "Acting",
            instagramId = null,
            twitterId = null,
            facebookId = null
        ),
        ActorDetail(
            id = 910002,
            name = "Kenji Takahashi",
            biography = "Kenji Takahashi rose from Tokyo's indie theater circuit to become a fixture in neo-noir action and mystery series, performing many of his own stunt sequences.",
            birthday = "1989-11-02",
            placeOfBirth = "Kyoto, Japan",
            profilePath = IMG_CYBERPUNK,
            backdropImagePath = IMG_CYBERPUNK,
            knownForDepartment = "Acting",
            instagramId = null,
            twitterId = null,
            facebookId = null
        ),
        ActorDetail(
            id = 910003,
            name = "Freya Lindqvist",
            biography = "Freya Lindqvist brings mythic intensity to high-fantasy and historical dramas, earning praise for her commanding screen presence.",
            birthday = "1994-08-22",
            placeOfBirth = "Stockholm, Sweden",
            profilePath = IMG_FANTASY,
            backdropImagePath = IMG_FANTASY,
            knownForDepartment = "Acting",
            instagramId = null,
            twitterId = null,
            facebookId = null
        ),
        ActorDetail(
            id = 910004,
            name = "Marcus Cole",
            biography = "Former rally driver turned actor Marcus Cole specializes in high-octane action features and gritty desert crime dramas.",
            birthday = "1986-03-09",
            placeOfBirth = "Phoenix, Arizona, USA",
            profilePath = IMG_ACTION,
            backdropImagePath = IMG_ACTION,
            knownForDepartment = "Acting",
            instagramId = null,
            twitterId = null,
            facebookId = null
        ),
        ActorDetail(
            id = 910005,
            name = "Nadia Okafor",
            biography = "Nadia Okafor is a stage and screen actor celebrated for tense psychological mysteries and maritime suspense dramas.",
            birthday = "1990-01-30",
            placeOfBirth = "Bristol, United Kingdom",
            profilePath = IMG_THRILLER,
            backdropImagePath = IMG_THRILLER,
            knownForDepartment = "Acting",
            instagramId = null,
            twitterId = null,
            facebookId = null
        )
    )

    private fun rotated(offset: Int): List<MovieResult> {
        val size = allMovies.size
        return List(size) { index -> allMovies[(index + offset) % size] }
    }

    fun getMovieById(movieId: Int): MovieResult? {
        return allMovies.find { it.id == movieId }
    }

    fun getHomeFeedData(): HomeFeedData {
        val banners = listOf(
            allMovies[4], // The Storm Keeper (16:9 banner)
            allMovies[0], // Orbit Beyond
            allMovies[1], // Neon Kyoto
            allMovies[2], // Crown of Aurora
            allMovies[3]  // Redline Horizon
        )

        val feeds = listOf(
            HomeFeed(Constants.TRENDING_MOVIES, rotated(0)),
            HomeFeed(Constants.POPULAR_MOVIES, rotated(1)),
            HomeFeed(Constants.UPCOMING_MOVIES, rotated(3)),
            HomeFeed(Constants.TOP_RATED_MOVIES, allMovies.sortedByDescending { it.voteAverage ?: 0.0 }),
            HomeFeed(Constants.NETFLIX_SHOWS, allMovies.filter { it.mediaType == "tv" } + allMovies.take(4)),
            HomeFeed(Constants.PRIME_SHOWS, rotated(4)),
            HomeFeed(Constants.ANIME_SERIES, listOf(allMovies[7], allMovies[5], allMovies[2], allMovies[1], allMovies[0], allMovies[9]))
        )

        return HomeFeedData(bannerMovie = banners, homeFeedResponseList = feeds)
    }

    fun getTrendingMovieList(): MovieList {
        return MovieList(allMovies.sortedByDescending { it.voteAverage ?: 0.0 })
    }

    fun searchMovies(query: String): MovieList {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return getTrendingMovieList()
        val matches = allMovies.filter { movie ->
            (movie.title?.lowercase()?.contains(q) == true) ||
                (movie.name?.lowercase()?.contains(q) == true) ||
                (movie.overview?.lowercase()?.contains(q) == true)
        }
        return MovieList(matches)
    }

    fun getRecommendations(movieId: Int): MovieList {
        return MovieList(allMovies.filter { it.id != movieId }.take(6))
    }

    fun getTrailers(mediaId: Int): MediaVideoResultList {
        val key = trailerVideoKeys[mediaId] ?: "WhWc3b3KhnY"
        val title = getMovieById(mediaId)?.let { it.title ?: it.name } ?: "Featured"
        return MediaVideoResultList(
            id = mediaId,
            results = listOf(
                MediaVideoResult(
                    id = "trailer_$mediaId",
                    key = key,
                    name = "$title — Official Trailer",
                    site = Constants.YOUTUBE,
                    type = Constants.TRAILER
                )
            )
        )
    }

    fun getCast(mediaId: Int): List<CastMember> {
        val offset = ((mediaId % 5) + 5) % 5
        val characters = listOf(
            "Cmdr. Aria Lin",
            "Kaito Sato",
            "Lady Lyra",
            "Jack Vance",
            "Captain Rowan"
        )
        return placeholderActors.indices.map { idx ->
            val actor = placeholderActors[(idx + offset) % placeholderActors.size]
            CastMember(
                id = actor.id,
                name = actor.name,
                character = characters[(idx + offset) % characters.size],
                profilePath = actor.profilePath
            )
        }
    }

    fun getCrew(mediaId: Int): List<CrewMember> {
        return listOf(
            CrewMember(id = 920001, name = "A. Villeneuve", job = "Director", profilePath = IMG_SCIFI),
            CrewMember(id = 920002, name = "S. Matsuda", job = "Writer", profilePath = IMG_CYBERPUNK)
        )
    }

    fun getActorDetail(personId: Int): ActorDetail {
        return placeholderActors.find { it.id == personId } ?: placeholderActors.first()
    }

    fun getActorMoviesAndShows(personId: Int): List<MovieResult> {
        val index = placeholderActors.indexOfFirst { it.id == personId }.coerceAtLeast(0)
        return rotated(index).take(6)
    }

    fun getWatchProviders(mediaId: Int): WatchProviders {
        val providers = listOf(
            Provider(logoPath = "${DRAWABLE_PREFIX}logo_5", providerId = 8, providerName = "Netflix"),
            Provider(logoPath = "${DRAWABLE_PREFIX}logo_6", providerId = 9, providerName = "Amazon Prime Video"),
            Provider(logoPath = "${DRAWABLE_PREFIX}yt_icon", providerId = 2, providerName = "YouTube Movies")
        )
        return WatchProviders(
            id = mediaId,
            results = Results(
                IN = IN(
                    link = "https://www.themoviedb.org/",
                    flatrate = providers
                )
            )
        )
    }

    fun getTVDetail(tvId: Int): TVDetail {
        val show = getMovieById(tvId) ?: allMovies[2]
        val img = show.posterPath ?: IMG_FANTASY
        val seasons = listOf(
            TVSeasonBasic(
                id = tvId * 100 + 1,
                airDate = show.releaseDate ?: "2025-11-14",
                episodeCount = 6,
                name = "Season 1",
                overview = "The beginning of ${show.name ?: show.title}.",
                posterPath = img,
                seasonNumber = 1
            ),
            TVSeasonBasic(
                id = tvId * 100 + 2,
                airDate = "2026-04-10",
                episodeCount = 6,
                name = "Season 2",
                overview = "The stakes escalate in the second chapter.",
                posterPath = img,
                seasonNumber = 2
            )
        )
        return TVDetail(
            id = tvId,
            name = show.name ?: show.title,
            overview = show.overview,
            posterPath = show.posterPath,
            backdropPath = show.backdropPath,
            voteAverage = show.voteAverage,
            firstAirDate = show.releaseDate,
            numberOfSeasons = seasons.size,
            numberOfEpisodes = 12,
            seasons = seasons
        )
    }

    fun getTVDetailResponse(tvId: Int): TVDetailResponse {
        val detail = getTVDetail(tvId)
        return TVDetailResponse(
            id = detail.id,
            name = detail.name,
            overview = detail.overview,
            poster_path = detail.posterPath,
            backdrop_path = detail.backdropPath,
            vote_average = detail.voteAverage,
            first_air_date = detail.firstAirDate,
            number_of_seasons = detail.numberOfSeasons,
            number_of_episodes = detail.numberOfEpisodes,
            seasons = detail.seasons.map {
                TVSeasonBasicResponse(
                    id = it.id,
                    air_date = it.airDate,
                    episode_count = it.episodeCount,
                    name = it.name,
                    overview = it.overview,
                    poster_path = it.posterPath,
                    season_number = it.seasonNumber
                )
            }
        )
    }

    fun getTVSeason(tvId: Int, seasonNumber: Int): TVSeason {
        val show = getMovieById(tvId) ?: allMovies[2]
        val still = show.backdropPath ?: IMG_FANTASY
        val titles = if (seasonNumber == 1) {
            listOf(
                "Echoes in the Mist",
                "The Broken Cipher",
                "Crossing the Ridge",
                "Glass & Ember",
                "Signal from Below",
                "The Northern Gate"
            )
        } else {
            listOf(
                "Ashes of the Citadel",
                "Beneath the Static",
                "Silver Horizon",
                "The Last Transmission",
                "Fractured Sky",
                "Dawnfall"
            )
        }
        val episodes = titles.mapIndexed { idx, epTitle ->
            val epNum = idx + 1
            TVEpisode(
                id = tvId * 1000 + seasonNumber * 100 + epNum,
                episodeNumber = epNum,
                name = epTitle,
                overview = "In Chapter $epNum of ${show.name ?: show.title}, unexpected alliances form as hidden truths surface.",
                stillPath = allDrawables[(idx + seasonNumber) % allDrawables.size],
                runtime = 42 + (idx * 3),
                airDate = "2026-0${seasonNumber}-${10 + epNum}",
                voteAverage = 8.1 + (idx * 0.1),
                seasonNumber = seasonNumber,
                isWatched = false
            )
        }
        return TVSeason(
            id = tvId * 100 + seasonNumber,
            airDate = show.releaseDate,
            episodes = episodes,
            name = "Season $seasonNumber",
            overview = "Season $seasonNumber of ${show.name ?: show.title}.",
            posterPath = still,
            seasonNumber = seasonNumber
        )
    }

    fun getTVSeasonResponse(tvId: Int, seasonNumber: Int): TVSeasonResponse {
        val season = getTVSeason(tvId, seasonNumber)
        return TVSeasonResponse(
            _id = season.id?.toString(),
            air_date = season.airDate,
            episodes = season.episodes.map { ep ->
                TVEpisodeResponse(
                    air_date = ep.airDate,
                    episode_number = ep.episodeNumber,
                    id = ep.id,
                    name = ep.name,
                    overview = ep.overview,
                    production_code = null,
                    runtime = ep.runtime,
                    season_number = ep.seasonNumber,
                    still_path = ep.stillPath,
                    vote_average = ep.voteAverage,
                    vote_count = 120
                )
            },
            name = season.name,
            overview = season.overview,
            id = season.id,
            poster_path = season.posterPath,
            season_number = season.seasonNumber
        )
    }

    fun getImages(mediaId: Int): TVImagesResponse {
        val details = allDrawables.map { path ->
            ImageDetailResponse(
                aspectRatio = 1.77,
                filePath = path,
                height = 1080,
                width = 1920
            )
        }
        return TVImagesResponse(
            id = mediaId,
            backdrops = details,
            posters = details
        )
    }
}
