package com.example.rickandmorty.data.repository

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.example.rickandmorty.data.local.CharacterDatabase
import com.example.rickandmorty.data.local.entity.toDomainEntity
import com.example.rickandmorty.data.remote.CharacterService
import com.example.rickandmorty.domain.entity.Character
import com.example.rickandmorty.domain.entity.Filters
import com.example.rickandmorty.domain.repository.CharacterRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val api: CharacterService,
    private val db: CharacterDatabase,
    @ApplicationContext private val context: Context
) : CharacterRepository {

    companion object {
        const val PAGE_SIZE = 20
        val NO_FILTERS = Filters()
    }

    @OptIn(ExperimentalPagingApi::class)
    override fun getCharactersByFilters(filters: Filters): Flow<PagingData<Character>> {

        return if (filters != NO_FILTERS && isNetworkAvailable(context)) {

            Pager(PagingConfig(pageSize = PAGE_SIZE)) {
                CharacterFilteredPagingSource(filters = filters, service = api)
            }.flow

        } else {
            val pagingSourceFactory = {
                db.characterDao().getAllByFilters(
                    filters.name,
                    filters.status?.value ?: "",
                    filters.species,
                    filters.type,
                    filters.gender?.value ?: ""
                )
            }

            Pager(
                config = PagingConfig(
                    pageSize = PAGE_SIZE,
                    initialLoadSize = PAGE_SIZE,
                    enablePlaceholders = true,
                ),
                remoteMediator = RemoteMediator(
                    api,
                    db,
                ),
                pagingSourceFactory = pagingSourceFactory
            ).flow.map { characterEntityPagingData ->
                characterEntityPagingData.map { characterEntity -> characterEntity.toDomainEntity() }
            }
        }
    }

    override suspend fun getCharacterById(id: Int): Character {
        return db.characterDao().getByApiId(id).toDomainEntity()
    }

    private fun isNetworkAvailable(context: Context): Boolean {
        val connectivityManager =
            context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val networkCapabilities = connectivityManager.activeNetwork ?: return false
        val actNw =
            connectivityManager.getNetworkCapabilities(networkCapabilities) ?: return false
        return when {
            actNw.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> true
            actNw.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> true
            actNw.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> true
            else -> false
        }
    }
}