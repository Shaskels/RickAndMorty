package com.example.rickandmorty.data.repository

import androidx.core.net.toUri
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.rickandmorty.data.remote.CharacterService
import com.example.rickandmorty.data.remote.model.toDomainEntity
import com.example.rickandmorty.domain.entity.Character
import com.example.rickandmorty.domain.entity.Filters
import retrofit2.HttpException
import java.io.IOException
import java.util.Locale

class CharacterFilteredPagingSource(
    private val filters: Filters,
    private val service: CharacterService,
) : PagingSource<Int, Character>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Character> {
        val pageNumber = params.key ?: 1
        val characters = emptyList<Character>()
        return try {
            val name = if (filters.name.isEmpty()) null else
                filters.name.trim().lowercase(Locale.getDefault())
            val status = filters.status?.value?.trim()?.lowercase(Locale.getDefault())
            val species = if (filters.species.isEmpty()) null else
                filters.species.trim().lowercase(Locale.getDefault())
            val type = if (filters.type.isEmpty()) null else
                filters.type.trim().lowercase(Locale.getDefault())
            val gender = filters.gender?.value?.trim()?.lowercase(Locale.getDefault())

            val charactersResponse =
                service.getCharactersByFilters(
                    pageNumber,
                    name,
                    status,
                    species,
                    type,
                    gender
                )

            val characters = charactersResponse.results.map { character ->
                character.toDomainEntity()
            }
            var nextPage: Int? = null
            if (charactersResponse.info.next != null) {
                val uri = charactersResponse.info.next.toUri()
                nextPage = uri.getQueryParameter("page")?.toInt()
            }
            LoadResult.Page(
                data = characters, nextKey = nextPage, prevKey = null
            )
        } catch (e: IOException) {
            LoadResult.Error(e)
        } catch (e: HttpException) {
            if (e.response()?.code() == 404){
                LoadResult.Page(characters, nextKey = null, prevKey = null)
            } else {
                LoadResult.Error(e)
            }
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Character>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
        }
    }

}