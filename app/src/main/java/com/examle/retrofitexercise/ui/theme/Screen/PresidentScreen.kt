package com.examle.retrofitexercise.ui.theme.Screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.examle.retrofitexercise.data.DataProvider
import com.examle.retrofitexercise.model.PresViewModel


@Composable
fun PresidentScreen(
    modifier: Modifier = Modifier,
    viewModel: PresViewModel = viewModel()
) {
    var selectedName by remember { mutableStateOf<String?>("Finnish Presidents") }
    val presidents = DataProvider.presidents

    Column(modifier = modifier) {
        selectedName?.let { name ->
            SelectedPresident(name = name, viewModel = viewModel)
        }
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(presidents) { president ->
                PresidentCard(
                    name = president.name,
                    viewModel = viewModel,
                    onSelect = {
                        selectedName = president.name
                        viewModel.getHits(president.name)
                    }
                )
            }
        }
    }
}


@Composable
fun PresidentCard(
    name: String,
    viewModel: PresViewModel,
    onSelect: () -> Unit
) {
    val hits = viewModel.wikiUiState[name]
    val loading = viewModel.loadingState[name] ?: false

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp)
            .clickable { onSelect() }
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            Text(
                text = name,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                modifier = Modifier
            )
            if (loading) {
                Text("Loading...")
            } else if (hits != null) {
                Text(
                    "Wiki Hits: $hits",
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            } else {
                Text(
                    text = "Click to see Wiki popularity",
                    fontSize = 16.sp,
                    color = Color.DarkGray
                )
            }
        }
    }
}

@Composable
fun SelectedPresident(name: String, viewModel: PresViewModel) {
    val hits = viewModel.wikiUiState[name] ?: "0"
    Column(modifier = Modifier.padding(8.dp)) {
        Row {
            Text(text = "$name: ",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp)
            Text(text = if (hits != null) "Hits: $hits" else "Select to fetch hits",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PresidentScreenPreview() {
    PresidentScreen()
}


