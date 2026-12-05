package com.example.myapp1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapp1.ui.theme.MyApp1Theme
import kotlinx.coroutines.delay

data class Savol(
    val matn: String,
    val variantlar: List<String>,
    val togriJavobIndeksi: Int
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApp1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(modifier: Modifier = Modifier) {
    val savollar = remember {
        listOf(
            Savol(
                matn = "Kotlin'da o'zgarmas o'zgaruvchi qaysi kalit so'z bilan e'lon qilinadi?",
                variantlar = listOf("var", "val", "const", "let"),
                togriJavobIndeksi = 1
            ),
            Savol(
                matn = "Jetpack Compose'da elementlarni yonma-yon joylashtirish uchun nima ishlatiladi?",
                variantlar = listOf("Column", "Box", "Row", "LazyColumn"),
                togriJavobIndeksi = 2
            ),
            Savol(
                matn = "Android Studio'da ilovani yig'ish uchun qaysi tizim ishlatiladi?",
                variantlar = listOf("Gradle", "Maven", "npm", "Pip"),
                togriJavobIndeksi = 0
            ),
            Savol(
                matn = "Compose'da holat (State) o'zgarganda UI avtomatik yangilanishi nima deyiladi?",
                variantlar = listOf("Inflation", "Recomposition", "Compilation", "Rendering"),
                togriJavobIndeksi = 1
            )
        )
    }

    var savolIndeksi by remember { mutableIntStateOf(0) }
    var ball by remember { mutableIntStateOf(0) }
    var izoh by remember { mutableStateOf("") }
    var izohRangi by remember { mutableStateOf(Color.DarkGray) }
    var testTugadimi by remember { mutableStateOf(false) }

    // Javob bosilganda 0 dan sanay boshlaydigan holatlar
    var sekund by remember { mutableIntStateOf(0) }
    var taymerIshlayaptimi by remember { mutableStateOf(false) }
    var taymerKaliti by remember { mutableIntStateOf(0) }

    LaunchedEffect(taymerIshlayaptimi, taymerKaliti) {
        if (taymerIshlayaptimi) {
            sekund = 0
            while (true) {
                delay(1000L)
                sekund += 1
            }
        }
    }

    fun javobniTekshir(tanlanganIndeks: Int) {
        val joriySavol = savollar[savolIndeksi]
        if (tanlanganIndeks == joriySavol.togriJavobIndeksi) {
            ball += 1
            izoh = "To'g'ri! (+1 ball)"
            izohRangi = Color(0xFF2E7D32)
        } else {
            val togriMatn = joriySavol.variantlar[joriySavol.togriJavobIndeksi]
            izoh = "Noto'g'ri. To'g'ri javob: $togriMatn"
            izohRangi = Color(0xFFC62828)
        }

        // Javob bosilganda taymerni 0 dan ishga tushirish
        taymerIshlayaptimi = true
        taymerKaliti += 1

        if (savolIndeksi + 1 < savollar.size) {
            savolIndeksi += 1
        } else {
            testTugadimi = true
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (!testTugadimi) {
            val joriySavol = savollar[savolIndeksi]

            Text(
                text = "Savol ${savolIndeksi + 1} / ${savollar.size}",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1565C0)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Ball: $ball",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2E7D32)
            )

            if (taymerIshlayaptimi) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Javobdan keyingi vaqt: ${sekund}s",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE65100)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = joriySavol.matn,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            joriySavol.variantlar.forEachIndexed { indeks, variant ->
                Button(
                    onClick = { javobniTekshir(indeks) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 5.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF1565C0),
                        contentColor = Color.White
                    )
                ) {
                    Text(
                        text = variant,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            if (izoh.isNotEmpty()) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = izoh,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = izohRangi,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            Text(
                text = "Test yakunlandi!",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1565C0)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Siz ${savollar.size} ta savoldan $ball tasiga to'g'ri javob berdingiz!",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            if (taymerIshlayaptimi) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Oxirgi javobdan beri: ${sekund}s",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE65100)
                )
            }

            if (izoh.isNotEmpty()) {
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Oxirgi savol: $izoh",
                    fontSize = 16.sp,
                    color = izohRangi,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            OutlinedButton(
                onClick = {
                    savolIndeksi = 0
                    ball = 0
                    izoh = ""
                    sekund = 0
                    taymerIshlayaptimi = false
                    testTugadimi = false
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Qayta boshlash",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApp1Theme {
        Greeting()
    }
}