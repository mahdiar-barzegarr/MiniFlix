package ir.company.tvapp.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.tv.material3.Text
import ir.company.tvapp.data.local.FakeData
import ir.company.tvapp.data.local.Movie
import ir.company.tvapp.navigation.Screens

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            "Netflix Originals",
            fontSize = 26.sp,
            modifier = Modifier.padding(top = 16.dp, start = 16.dp, bottom = 8.dp),
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        MovieRow(FakeData.sampleMovies) { id ->
            navController.navigate(Screens.Movie.paramsWithArgs(id.toString()))
        }

        Spacer(Modifier.height(12.dp))

        Spacer(
            modifier = Modifier.fillMaxWidth().height(1.dp).background(Color.DarkGray)
        )

        Text(
            "Popular in Netflix",
            fontSize = 26.sp,
            modifier = Modifier.padding(top = 16.dp, start = 16.dp, bottom = 8.dp),
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        MovieRow(FakeData.sampleMovies.reversed()) { id ->
            navController.navigate(Screens.Movie.paramsWithArgs(id.toString()))
        }
    }

}

@Composable
fun MovieRow(movies: List<Movie>, onClick: (Int) -> Unit) {

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {

        items(movies.size) {
            var isFocused by remember {
                mutableStateOf(false)
            }

            val movie = movies[it]

            Box(
                modifier = Modifier
                    .padding(end = 10.dp)
                    .focusable()
                    .onFocusChanged {
                        isFocused = it.isFocused
                    }
                    .clickable { onClick(movie.id) }
                    .border(2.dp, if (isFocused) Color.Red else Color.Transparent)
                    .size(210.dp, 340.dp)
            ) {
                Image(
                    painter = painterResource(movie.imageUrl),
                    contentDescription = movie.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }

    }

}