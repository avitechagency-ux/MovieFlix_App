package com.shalenmathew.movieflix.data.repository

import android.app.Application
import com.shalenmathew.movieflix.R
import com.shalenmathew.movieflix.core.utils.NetworkResults
import com.shalenmathew.movieflix.core.utils.PlaceholderMovies
import com.shalenmathew.movieflix.core.utils.isNetworkAvailable
import com.shalenmathew.movieflix.data.remote.RemoteDataSource
import com.shalenmathew.movieflix.domain.model.MovieList
import com.shalenmathew.movieflix.domain.repository.SearchMovieRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okio.IOException

class SearchMovieMovieRepositoryImpl(
    private val appContext:Application,
    private val remoteDataSource: RemoteDataSource):SearchMovieRepository
{
    override fun searchMovie(query: String): Flow<NetworkResults<MovieList>> = flow{
        emit(NetworkResults.Loading())

        if (!PlaceholderMovies.hasValidApiKey()) {
            emit(NetworkResults.Success(PlaceholderMovies.searchMovies(query)))
            return@flow
        }

        try {
            if (isNetworkAvailable(appContext)){
                val response = remoteDataSource.getSearchResult(query)
                val result = response.body()?.toMovieList()
                if (result != null) {
                    emit(NetworkResults.Success(result))
                } else {
                    emit(NetworkResults.Success(PlaceholderMovies.searchMovies(query)))
                }
            } else {
                emit(NetworkResults.Success(PlaceholderMovies.searchMovies(query)))
            }
        }catch (e:Exception){

            when(e){

                is IOException->{
                    emit(NetworkResults.Error(appContext.getString(R.string.msg_check_internet)))
                }

                else->{
                    emit(NetworkResults.Error(e.message?:appContext.getString(R.string.msg_something_went_wrong)))
                }
            }

        }

    }

    override fun trendingMovies(): Flow<NetworkResults<MovieList>> = flow{

        if (!PlaceholderMovies.hasValidApiKey()) {
            emit(NetworkResults.Success(PlaceholderMovies.getTrendingMovieList()))
            return@flow
        }

        try {
            if(isNetworkAvailable(appContext)){
                emit(NetworkResults.Loading())
                val response = remoteDataSource.getTrendingMovies()
                val result = response.body()?.toMovieList()
                if (result != null && result.results.isNotEmpty()) {
                    emit(NetworkResults.Success(result))
                } else {
                    emit(NetworkResults.Success(PlaceholderMovies.getTrendingMovieList()))
                }
            } else {
                emit(NetworkResults.Success(PlaceholderMovies.getTrendingMovieList()))
            }
        }catch (e:Exception){
            when(e){

                is IOException->{
                    emit(NetworkResults.Error(appContext.getString(R.string.msg_check_internet)))
                }

                else->{
                    emit(NetworkResults.Error(e.message ?: appContext.getString(R.string.msg_something_went_wrong)))
                }
            }
        }

    }

}