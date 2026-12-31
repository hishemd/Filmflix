package com.dridi.cinemaone

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Black = Color(0xFF080808)
private val Red = Color(0xFFE50914)
private val CardDark = Color(0xFF202020)
private val White = Color(0xFFFFFFFF)
private val Gray = Color(0xFFAAAAAA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.BLACK
        window.navigationBarColor = android.graphics.Color.BLACK

        setContent {
            CinemaOneApp()
        }
    }
}

data class Movie(
    val title: String,
    val year: String,
    val genre: String,
    val rating: String
)

private val popularMovies = listOf(
    Movie("Inception", "2010", "Sci-Fi", "8.8"),
    Movie("Interstellar", "2014", "Adventure", "8.7"),
    Movie("The Dark Knight", "2008", "Action", "9.0"),
    Movie("Fight Club", "1999", "Drama", "8.8"),
    Movie("Gladiator", "2000", "Action", "8.5")
)

private val actionMovies = listOf(
    Movie("John Wick", "2014", "Action", "7.4"),
    Movie("The Matrix", "1999", "Sci-Fi", "8.7"),
    Movie("Nobody", "2021", "Action", "7.4"),
    Movie("Extraction", "2020", "Action", "6.8")
)

@Composable
fun CinemaOneApp() {
    var search by remember { mutableStateOf("") }
    var selectedTab by remember { mutableStateOf("Home") }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Red,
            background = Black,
            surface = CardDark
        )
    ) {
        Scaffold(
            containerColor = Black,
            bottomBar = {
                NavigationBar(containerColor = Color(0xFF111111)) {
                    val tabs = listOf(
                        Triple("Home", Icons.Default.Home, "Home"),
                        Triple("Search", Icons.Default.Search, "Search"),
                        Triple("My List", Icons.Default.Bookmark, "My List"),
                        Triple("Profile", Icons.Default.Person, "Profile")
                    )

                    tabs.forEach { (label, icon, value) ->
                        NavigationBarItem(
                            selected = selectedTab == value,
                            onClick = { selectedTab = value },
                            icon = { Icon(icon, contentDescription = label) },
                            label = { Text(label, fontSize = 10.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Red,
                                selectedTextColor = Red,
                                indicatorColor = Color.DarkGray,
                                unselectedIconColor = Gray,
                                unselectedTextColor = Gray
                            )
                        )
                    }
                }
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Black)
                    .padding(padding),
                contentPadding = PaddingValues(bottom = 18.dp)
            ) {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 18.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "CINEMA",
                            color = White,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Black
                        )
                        Text(
                            " ONE",
                            color = Red,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Black
                        )
                        Spacer(Modifier.weight(1f))
                        Icon(
                            Icons.Default.Notifications,
                            contentDescription = "Notifications",
                            tint = White
                        )
                    }
                }

                item {
                    OutlinedTextField(
                        value = search,
                        onValueChange = { search = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp),
                        placeholder = {
                            Text("Search movies...", color = Gray)
                        },
                        leadingIcon = {
                            Icon(Icons.Default.Search, null, tint = Gray)
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Red,
                            unfocusedBorderColor = CardDark,
                            focusedTextColor = White,
                            unfocusedTextColor = White
                        )
                    )
                }

                item {
                    Spacer(Modifier.height(20.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(260.dp)
                            .padding(horizontal = 16.dp)
                            .background(
                                Brush.verticalGradient(
                                    listOf(
                                        Color(0xFF6B1018),
                                        Color(0xFF292020),
                                        Color(0xFF111111)
                                    )
                                ),
                                RoundedCornerShape(18.dp)
                            )
                            .padding(20.dp),
                        contentAlignment = Alignment.BottomStart
                    ) {
                        Column {
                            Text(
                                "CINEMA ONE ORIGINAL",
                                color = Red,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                "DISCOVER YOUR\nNEXT FAVORITE",
                                color = White,
                                fontSize = 27.sp,
                                fontWeight = FontWeight.Black,
                                lineHeight = 32.sp
                            )
                            Spacer(Modifier.height(8.dp))
                            Text(
                                "Movies • Series • Entertainment",
                                color = Gray,
                                fontSize = 12.sp
                            )
                            Spacer(Modifier.height(14.dp))
                            Button(
                                onClick = { selectedTab = "Search" },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Red
                                )
                            ) {
                                Icon(Icons.Default.PlayArrow, null)
                                Spacer(Modifier.width(5.dp))
                                Text("Explore Movies")
                            }
                        }
                    }
                }

                item {
                    MovieSection("Trending Movies", popularMovies, search)
                }

                item {
                    MovieSection("Action & Adventure", actionMovies, search)
                }

                item {
                    Spacer(Modifier.height(16.dp))
                    Text(
                        "Powered by TMDB (integration coming next)",
                        color = Gray,
                        fontSize = 10.sp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun MovieSection(
    title: String,
    movies: List<Movie>,
    search: String
) {
    val filtered = movies.filter {
        it.title.contains(search, ignoreCase = true)
    }

    Column(Modifier.padding(top = 24.dp)) {
        Text(
            title,
            color = White,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 18.dp)
        )

        Spacer(Modifier.height(12.dp))

        if (filtered.isEmpty()) {
            Text(
                "No matching movies",
                color = Gray,
                modifier = Modifier.padding(horizontal = 18.dp)
            )
        } else {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filtered) { movie ->
                    MovieCard(movie)
                }
            }
        }
    }
}

@Composable
fun MovieCard(movie: Movie) {
    Column(
        modifier = Modifier
            .width(145.dp)
            .clickable { }
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xFF55151B),
                            Color(0xFF252525),
                            Color(0xFF101010)
                        )
                    ),
                    RoundedCornerShape(10.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Default.Movie,
                contentDescription = null,
                tint = Color(0xFF777777),
                modifier = Modifier.size(42.dp)
            )
        }

        Spacer(Modifier.height(8.dp))

        Text(
            movie.title,
            color = White,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )

        Text(
            "${movie.year} • ${movie.genre}",
            color = Gray,
            fontSize = 11.sp
        )

        Text(
            "★ ${movie.rating}",
            color = Color(0xFFFFC107),
            fontSize = 12.sp
        )
    }
}
