package com.example.rickandmorty.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.example.rickandmorty.domain.entity.Filters
import com.example.rickandmorty.domain.usecase.GetCharactersByFiltersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class CharactersListViewModel @Inject constructor(
    private val getCharactersByNameUseCase: GetCharactersByFiltersUseCase
) : ViewModel() {

    private val _isSearchFieldShown: MutableStateFlow<Boolean> = MutableStateFlow(false)
    val isSearchFieldShown: StateFlow<Boolean> = _isSearchFieldShown
    private val _filterStateFlow = MutableStateFlow(Filters())
    val filterStateFlow: StateFlow<Filters> = _filterStateFlow

    @OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
    var characters = _filterStateFlow.debounce(900).flatMapLatest { query ->
        getCharactersByNameUseCase(query).cachedIn(viewModelScope)
    }

    fun showSearchField() {
        _isSearchFieldShown.value = true
    }

    fun hideSearchField() {
        _isSearchFieldShown.value = false
    }

    fun onQueryChange(name: String){
        _filterStateFlow.update { currentState ->
            currentState.copy(
                name = name
            )
        }
    }

    fun onFilterApply(filters: Filters) {
        _filterStateFlow.update { currentState ->
            currentState.copy(
                status = filters.status,
                species = filters.species,
                type = filters.type,
                gender = filters.gender
            )
        }
    }

    fun resetFilters(){
        _filterStateFlow.update { currentState ->
            currentState.copy(
                status = null,
                species = "",
                type = "",
                gender = null
            )
        }
    }
}
