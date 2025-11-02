package com.example.rickandmorty.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.rickandmorty.R
import com.example.rickandmorty.presentation.CharacterViewModelFactory
import com.example.rickandmorty.presentation.CharactersListViewModel
import com.example.rickandmorty.ui.component.CustomFloatingActionButton

@Composable
fun MainScreen(
    charactersListViewModel: CharactersListViewModel = hiltViewModel(),
) {

    val navController = rememberNavController()
    val characters = charactersListViewModel.characters.collectAsLazyPagingItems()
    val backStackEntry by navController.currentBackStackEntryAsState()

    Scaffold(
        containerColor = Color.White,
        floatingActionButton = {
            if (backStackEntry?.destination?.route == Routes.CharacterList::class.qualifiedName) {
                CustomFloatingActionButton(
                    onClick = { navController.navigate(Routes.FiltersList) },
                    icon = painterResource(R.drawable.filter_alt_24dp),
                    contentDescription = stringResource(R.string.filter_characters)
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {
            NavHost(
                navController = navController,
                startDestination = Routes.CharacterList,
            ) {
                composable<Routes.CharacterList> {
                    CharacterListScreen(
                        characters = characters,
                        charactersListViewModel = charactersListViewModel,
                        onItemClick = { characterId ->
                            navController.navigate(Routes.Character(characterId))
                        })
                }
                composable<Routes.Character> { backStackEntry ->
                    val route = backStackEntry.toRoute<Routes.Character>()
                    val characterViewModel = hiltViewModel(
                        creationCallback = { factory: CharacterViewModelFactory ->
                            factory.create(route.id)
                        }
                    )
                    CharacterScreen(
                        onBackClick = navController::navigateUp,
                        characterViewModel = characterViewModel,
                    )
                }
                composable<Routes.FiltersList> {
                    FiltersScreen(
                        onBackClick = navController::navigateUp,
                        charactersListViewModel = charactersListViewModel,
                    )
                }
            }

        }
    }
}