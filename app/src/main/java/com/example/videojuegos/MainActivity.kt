package com.example.videojuegos // ¡Asegúrate de que esta línea coincida con tu paquete si le pusiste otro nombre!

// 1. IMPORTACIONES: Todas las herramientas de Android y Compose que necesitamos
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.videojuegos.ui.theme.VideojuegosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VideojuegosTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Llamamos a nuestro catálogo y le pasamos la lista de juegos
                    GameCatalog(games = gameList)
                }
            }
        }
    }
}

// 3. COMPONENTES VISUALES (Composables): El diseño de la lista y las tarjetas
@Composable
fun GameCatalog(games: List<Game>) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp)
    ) {
        items(games) { game ->
            GameCard(game = game)
        }
    }
}

@Composable
fun GameCard(game: Game) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = game.imageResId),
                contentDescription = "Imagen de ${game.title}",
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = game.title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = game.platform,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

// 4. DATOS: La estructura del juego y tu lista
data class Game(
    val title: String,
    val platform: String,
    val imageResId: Int
)

val gameList = listOf(
    Game("League of Legends", "PC", R.drawable.leagueoflegends),
    Game("The Legend of Zelda", "Nintendo Switch", R.drawable.zelda),
    Game("Elden Ring", "PC / PS5 / Xbox", R.drawable.elden),
    Game("God of War Ragnarök", "PS5", R.drawable.godofwar),
    Game("Minecraft", "Multiplataforma", R.drawable.minecraft),
    Game("Teamfight Tactics", "Nintendo Switch", R.drawable.tft),
    Game("Hollow Knight", "Multiplataforma", R.drawable.hollowknight),
    Game("Cyberpunk 2077", "PC / PS5 / Xbox", R.drawable.cyberpunk),
    Game("Red Dead Redemption 2", "PC / PS4 / Xbox", R.drawable.rdr2),
    Game("Rocket League", "Multiplataforma", R.drawable.rocket)
)