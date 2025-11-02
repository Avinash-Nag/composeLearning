package com.lifestyle.commposewithnav.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.lifestyle.commposewithnav.R
import com.lifestyle.commposewithnav.data.MovieItemModel

@Composable
fun MovieListView(modifier: Modifier, list: List<MovieItemModel>, onItemClick: (String) -> Unit) {
    LazyColumn(modifier = modifier.fillMaxSize()) {
        items(list.size) { index ->
            val movie = list[index]
            MovieCard(
                movie = movie
            )
        }
    }
}

@Composable
fun MovieCard(movie: MovieItemModel) {
    Row(modifier = Modifier.fillMaxWidth().padding(8.dp).background(Color.Blue)) {
        MoviePoster(imageUrl = movie.Poster)
        MovieDetails(title = movie.Title, year = movie.Year)
    }
}

@Composable
fun MovieDetails(title: String, year: String) {
    Column(modifier = Modifier.fillMaxSize().background(Color.Cyan)) {
        Text(
            text = title, modifier = Modifier.fillMaxWidth()
                .padding(8.dp)
        )
        Text(
            text = year, modifier = Modifier.fillMaxWidth()
                .padding(8.dp)
        )
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun MoviePoster(imageUrl: String) {
    GlideImage(
        model = imageUrl,
        contentDescription = "description",
        modifier = Modifier
            .padding(8.dp)
            .width(100.dp)
            .height(100.dp),
    ) {
        it.placeholder(R.drawable.ic_launcher_background)
            .error(R.drawable.ic_launcher_background)
    }
}