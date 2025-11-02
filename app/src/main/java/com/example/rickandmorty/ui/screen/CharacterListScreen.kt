package com.example.rickandmorty.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import coil3.compose.AsyncImage
import com.example.rickandmorty.R
import com.example.rickandmorty.domain.entity.Character
import com.example.rickandmorty.domain.entity.Filters
import com.example.rickandmorty.domain.entity.Status
import com.example.rickandmorty.presentation.CharactersListViewModel
import com.example.rickandmorty.ui.component.ErrorScreen
import com.example.rickandmorty.ui.component.TopBarWithSearch

@Composable
fun CharacterListScreen(
    characters: LazyPagingItems<Character>,
    onItemClick: (Int) -> Unit,
    charactersListViewModel: CharactersListViewModel,
) {

    val isSearchFieldShown by charactersListViewModel.isSearchFieldShown.collectAsState()
    val searchQuery by charactersListViewModel.filterStateFlow.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {

        TopBarWithSearch(
            isSearchFieldShown = isSearchFieldShown,
            searchQuery = searchQuery.name,
            onSearchQueryChange = charactersListViewModel::onQueryChange,
            onOpenSearch = charactersListViewModel::showSearchField,
            onCloseSearch = {
                charactersListViewModel.onQueryChange("")
                charactersListViewModel.hideSearchField()
            }
        )

        CharacterList(
            isFiltersApplied = searchQuery != Filters(),
            characters = characters,
            onListItemClick = onItemClick
        )
    }
}

@Composable
fun CharacterList(
    isFiltersApplied: Boolean,
    characters: LazyPagingItems<Character>,
    onListItemClick: (Int) -> Unit
) {
    val listState = rememberLazyGridState()
    val state = rememberPullToRefreshState()

    PullToRefreshBox(
        isRefreshing = characters.loadState.refresh is LoadState.Loading,
        onRefresh = characters::refresh,
        state = state,
        modifier = Modifier.fillMaxSize()
    ) {
        Column(modifier = Modifier.fillMaxSize()) {

            Messages(
                characters = characters,
                isFiltersApplied = isFiltersApplied,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(10.dp)
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                state = listState,
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 5.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(characters.itemCount) { index ->
                    val item = characters[index]
                    if (item != null) {
                        CharacterListItem(
                            character = item,
                            onClick = {
                                onListItemClick(item.id)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun Messages(
    isFiltersApplied: Boolean,
    characters: LazyPagingItems<Character>,
    modifier: Modifier = Modifier,
) {
    if (isFiltersApplied && characters.itemCount == 0) {
        Text(
            stringResource(R.string.no_such_characters),
            textAlign = TextAlign.Center,
            modifier = modifier
        )
    }

    if (!isFiltersApplied && characters.loadState.refresh !is LoadState.Loading && characters.loadState.append !is LoadState.Loading
        && characters.loadState.refresh is LoadState.Error && characters.itemCount == 0
    ) {
        ErrorScreen(
            message = stringResource(R.string.failed_to_load),
            onRetry = characters::retry
        )
    }
}


@Composable
fun CharacterListItem(
    character: Character,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .clickable(onClick = onClick)
            .clip(RoundedCornerShape(10.dp))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.75f)
        ) {
            AsyncImage(
                model = character.image,
                contentDescription = "",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.FillWidth,
                placeholder = painterResource(R.drawable.no_photo),
                error = painterResource(R.drawable.no_photo)
            )

            CharacterStatus(
                status = character.status,
                modifier = Modifier.align(Alignment.BottomEnd)
            )
        }

        CharacterData(
            character = character,
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.25f)
        )
    }
}

@Composable
fun CharacterData(character: Character, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .background(Color.DarkGray)
            .padding(vertical = 15.dp)
    ) {
        Text(
            character.name,
            color = Color.White,
            style = MaterialTheme.typography.labelMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(bottom = 5.dp)
        )

        Text(
            "${character.gender.value} | ${character.species}",
            color = Color.White,
            style = MaterialTheme.typography.labelSmall,
            textAlign = TextAlign.Center,
            modifier = Modifier.align(
                Alignment.CenterHorizontally
            )
        )
    }
}

@Composable
fun CharacterStatus(status: Status, modifier: Modifier = Modifier) {

    Row(
        modifier = modifier
            .clip(
                RoundedCornerShape(topStart = 8.dp)
            )
            .background(Color.Black)
            .padding(5.dp),
    ) {

        Box(
            modifier = Modifier
                .padding(end = 7.dp)
                .align(Alignment.CenterVertically)
                .size(6.dp)
                .clip(CircleShape)
                .background(status.getColor())
        )

        Text(
            text = status.value,
            color = Color.White,
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier
                .align(Alignment.CenterVertically)
        )
    }
}

fun Status.getColor(): Color = when (this) {
    Status.ALIVE -> Color.Green
    Status.UNKNOWN -> Color.Yellow
    Status.DEAD -> Color.Red
}

