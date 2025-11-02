package com.example.rickandmorty.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rickandmorty.domain.usecase.GetCharacterByIdUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

@HiltViewModel(assistedFactory = CharacterViewModelFactory::class)
class CharacterViewModel @AssistedInject constructor(
    private val getCharacterByIdUseCase: GetCharacterByIdUseCase,
    @Assisted private val characterId: Int
) : ViewModel() {

    private val _characterState: MutableStateFlow<CharacterState> =
        MutableStateFlow(CharacterState.Initial)
    val characterState: StateFlow<CharacterState> = _characterState

    private val exceptionHandler = CoroutineExceptionHandler { context, throwable ->
        _characterState.value = CharacterState.Error
    }

    init {
        getCharacterById()
    }

    fun getCharacterById() {
        _characterState.value = CharacterState.Loading
        viewModelScope.launch(exceptionHandler) {
            val character = getCharacterByIdUseCase(characterId)
            _characterState.value = CharacterState.Content(character)
        }
    }

}