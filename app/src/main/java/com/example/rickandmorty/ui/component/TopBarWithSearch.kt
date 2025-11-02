package com.example.rickandmorty.ui.component

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.rickandmorty.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarWithSearch(
    isSearchFieldShown: Boolean,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    onOpenSearch: () -> Unit,
    onCloseSearch: () -> Unit
) {
    if (isSearchFieldShown) {
        SearchField(searchQuery, onSearchQueryChange, onCloseSearch)
    } else {
        TopBarWithAction(
            title = stringResource(R.string.characters),
            actionIcon = {
                Icon(
                    painterResource(R.drawable.search_24dp),
                    contentDescription = stringResource(R.string.open_search_field)
                )
            },
            onOpenSearch = onOpenSearch
        )
    }
}