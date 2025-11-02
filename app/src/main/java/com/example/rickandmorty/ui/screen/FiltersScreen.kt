package com.example.rickandmorty.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.rickandmorty.R
import com.example.rickandmorty.domain.entity.Filters
import com.example.rickandmorty.domain.entity.Gender
import com.example.rickandmorty.domain.entity.Status
import com.example.rickandmorty.presentation.CharactersListViewModel
import com.example.rickandmorty.ui.component.CustomButton
import com.example.rickandmorty.ui.component.TopBarWithNavigation

@Composable
fun FiltersScreen(
    onBackClick: () -> Unit,
    charactersListViewModel: CharactersListViewModel
) {

    val filters by charactersListViewModel.filterStateFlow.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {

        TopBarWithNavigation(
            title = stringResource(R.string.filters),
            onBackClick = {
                charactersListViewModel.resetFilters()
                onBackClick()
            }
        )

        Column(
            modifier = Modifier
                .padding(10.dp)
        ) {

            Filters(
                filters = filters,
                onFilterApply = { filter ->
                    charactersListViewModel.onFilterApply(filter)
                }
            )

            ButtonsGroup(
                onBackClick = onBackClick,
                resetFilters = { charactersListViewModel.resetFilters() }
            )
        }
    }
}

@Composable
fun Filters(filters: Filters, onFilterApply: (Filters) -> Unit) {
    Text(
        stringResource(R.string.character_species),
        style = MaterialTheme.typography.labelMedium,
    )

    OutlinedTextField(
        value = filters.species,
        onValueChange = {
            onFilterApply(filters.copy(species = it))
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp)
    )

    Text(
        stringResource(R.string.character_type),
        style = MaterialTheme.typography.labelMedium,
    )

    OutlinedTextField(
        value = filters.type,
        onValueChange = { onFilterApply(filters.copy(type = it)) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp)
    )

    Text(
        stringResource(R.string.character_status),
        style = MaterialTheme.typography.labelMedium,
        modifier = Modifier.padding(bottom = 8.dp)
    )

    RadioStatusGroup(
        selectedStatus = filters.status,
        onSelectionChange = { onFilterApply(filters.copy(status = it)) }
    )

    Text(
        stringResource(R.string.character_gender),
        style = MaterialTheme.typography.labelMedium,
        modifier = Modifier.padding(bottom = 8.dp)
    )

    RadioGenderGroup(
        selectedGender = filters.gender,
        onSelectionChange = { onFilterApply(filters.copy(gender = it)) }
    )
}

@Composable
fun ButtonsGroup(onBackClick: () -> Unit, resetFilters: () -> Unit) {
    Row {

        CustomButton(
            onClick = onBackClick,
            text = stringResource(R.string.apply),
            modifier = Modifier.padding(top = 15.dp)
        )

        CustomButton(
            onClick = {
                resetFilters()
                onBackClick()
            },
            text = stringResource(R.string.reset),
            modifier = Modifier.padding(top = 15.dp, start = 15.dp)
        )
    }
}

@Composable
fun RadioStatusGroup(selectedStatus: Status?, onSelectionChange: (Status) -> Unit) {
    Row(Modifier.fillMaxWidth()) {
        Status.entries.forEach {
            Button(
                onClick = { onSelectionChange(it) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (it == selectedStatus) Color.Black else Color.DarkGray,
                    contentColor = Color.White
                ),
                shape = RectangleShape
            ) {
                Text(it.value)
            }
        }
    }
}

@Composable
fun RadioGenderGroup(selectedGender: Gender?, onSelectionChange: (Gender) -> Unit) {
    Row(Modifier.fillMaxWidth()) {
        Gender.entries.forEach {
            Button(
                onClick = { onSelectionChange(it) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (it == selectedGender) Color.Black else Color.DarkGray,
                    contentColor = Color.White
                ),
                shape = RectangleShape
            ) {
                Text(it.value)
            }
        }
    }
}

