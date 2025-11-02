package com.example.rickandmorty.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.rickandmorty.R
import com.example.rickandmorty.domain.entity.Character
import com.example.rickandmorty.presentation.CharacterState
import com.example.rickandmorty.presentation.CharacterViewModel
import com.example.rickandmorty.ui.component.ErrorScreen
import com.example.rickandmorty.ui.component.TopBarWithNavigation

@Composable
fun CharacterScreen(
    onBackClick: () -> Unit,
    characterViewModel: CharacterViewModel
) {
    val state = characterViewModel.characterState.collectAsState()

    when (val currentState = state.value) {
        is CharacterState.Initial -> Unit
        is CharacterState.Loading -> {
            LoadingScreen()
        }

        is CharacterState.Error -> {
            ErrorScreen(
                message = stringResource(R.string.failed_to_load),
                onRetry = characterViewModel::getCharacterById
            )
        }

        is CharacterState.Content -> {
            Screen(currentState.character, onBackClick)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Screen(
    character: Character,
    onBackClick: () -> Unit,
) {
    Column(modifier = Modifier.fillMaxSize()) {

        TopBarWithNavigation(
            title = stringResource(R.string.character),
            onBackClick = onBackClick
        )

        AsyncImage(
            model = character.image,
            contentDescription = "",
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.4f),
            contentScale = ContentScale.FillWidth,
            placeholder = painterResource(R.drawable.no_photo),
            error = painterResource(R.drawable.no_photo)
        )

        CharacterData(character)
    }
}

@Composable
fun CharacterData(character: Character) {
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.padding(10.dp)
    ) {
        Text(
            stringResource(R.string.character_name) + character.name,
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            stringResource(R.string.character_gender) + character.gender.value,
            style = MaterialTheme.typography.labelMedium
        )
        Text(
            stringResource(R.string.character_status) + character.status.value,
            style = MaterialTheme.typography.labelMedium
        )
        Text(
            stringResource(R.string.character_species) + character.species,
            style = MaterialTheme.typography.labelMedium
        )
        Text(
            stringResource(R.string.character_type) + character.type,
            style = MaterialTheme.typography.labelMedium
        )
        Text(
            stringResource(R.string.character_location) + character.location,
            style = MaterialTheme.typography.labelMedium
        )
        Text(
            stringResource(R.string.character_origin) + character.origin,
            style = MaterialTheme.typography.labelMedium
        )
    }
}

@Composable
fun LoadingScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(color = Color.DarkGray)
    }
}