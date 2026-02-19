package id.ac.nim123140136.newsfeed

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*

// --- DATA MODEL ---
data class NewsItem(val id: Int, val title: String, val category: String)

// --- REPOSITORY (Implementasi Flow & Coroutines) ---
class NewsRepository {
    private val allNews = listOf(
        NewsItem(1, "AI Multiplatform ITERA", "Teknologi"),
        NewsItem(2, "Kotlin Flow Modern", "Teknologi"),
        NewsItem(3, "Gaya Hidup Minimalis", "Lifestyle"),
        NewsItem(4, "Tips KKN Lampung", "Lifestyle"),
        NewsItem(5, "Update KMP 2026", "Teknologi")
    )

    // Fitur 1: Flow simulasi data tiap 2 detik (Cold Flow)
    fun getNewsStream(): Flow<NewsItem> = flow {
        var i = 0
        while (true) {
            emit(allNews[i % allNews.size]) // Memancarkan data
            i++
            delay(2000) // Delay 2 detik
        }
    }.catch { emit(NewsItem(0, "Error", "None")) }

    fun getAllNews() = allNews

    // Fitur 5: Coroutines Async
    suspend fun getDetailAsync(id: Int): String = withContext(Dispatchers.Default) {
        val detail = async {
            delay(800)
            "Konten lengkap berita #$id telah dimuat."
        }
        detail.await() // Mengambil hasil async
    }
}

// --- VIEWMODEL (State Management) ---
class NewsViewModel {
    private val repo = NewsRepository()

    // Fitur 4: StateFlow untuk Counter
    private val _readCount = MutableStateFlow(0)
    val readCount = _readCount.asStateFlow()

    // State untuk Kategori yang dipilih (Fitur Filter Interaktif)
    val selectedCategory = MutableStateFlow("Semua")

    // Fitur 2 & 3: Filter & Transformasi Flow
    @OptIn(ExperimentalCoroutinesApi::class)
    val trendingFeed = selectedCategory.flatMapLatest { category ->
        repo.getNewsStream().filter {
            category == "Semua" || it.category == category
        }.map {
            it.title.uppercase() // Transform ke Uppercase
        }
    }

    val discoveryList = repo.getAllNews()

    fun incrementRead() { _readCount.value++ }
    fun updateCategory(newCat: String) { selectedCategory.value = newCat }
}

// --- UI UTAMA ---
@Composable
fun App() {
    val vm = remember { NewsViewModel() }
    val scope = rememberCoroutineScope()

    // Collecting flows ke UI 
    val trendingTitle by vm.trendingFeed.collectAsState("LOADING...")
    val totalRead by vm.readCount.collectAsState()
    val activeCat by vm.selectedCategory.collectAsState()

    val maroon = Color(0xFF800000)

    MaterialTheme {
        Scaffold(
            bottomBar = {
                BottomAppBar(containerColor = maroon) {
                    Text("TOTAL DIBACA: $totalRead", modifier = Modifier.fillMaxWidth(),
                        color = Color.White, fontWeight = FontWeight.Bold,
                        style = LocalTextStyle.current.copy(textAlign = androidx.compose.ui.text.style.TextAlign.Center))
                }
            }
        ) { p ->
            LazyColumn(modifier = Modifier.fillMaxSize().background(Color(0xFFFDFDFD)).padding(p).padding(20.dp)) {
                item {
                    Text("News Feed", fontSize = 32.sp, fontWeight = FontWeight.Black, color = maroon)
                    Text("NIM: 123140136", color = Color.Gray)
                    Spacer(Modifier.height(24.dp))

                    // --- FITUR FILTER (PILIHAN BENERAN) ---
                    Text("FILTER KATEGORI:", style = MaterialTheme.typography.labelLarge, color = maroon)
                    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Semua", "Teknologi", "Lifestyle").forEach { cat ->
                            Button(
                                onClick = { vm.updateCategory(cat) },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = if (activeCat == cat) maroon else Color.LightGray
                                ),
                                shape = RoundedCornerShape(8.dp),
                                contentPadding = PaddingValues(horizontal = 12.dp)
                            ) {
                                Text(cat, fontSize = 12.sp)
                            }
                        }
                    }

                    Spacer(Modifier.height(16.dp))

                    // --- SECTION TRENDING ---
                    Text("TRENDING SEKARANG", style = MaterialTheme.typography.labelLarge, color = maroon)
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = maroon)) {
                        Column(Modifier.padding(24.dp)) {
                            Text(trendingTitle, fontSize = 20.sp, color = Color.White, fontWeight = FontWeight.ExtraBold)
                            Text("Kategori Aktif: $activeCat", color = Color.White.copy(0.7f), fontSize = 12.sp)
                        }
                    }

                    Spacer(Modifier.height(24.dp))
                    Text("JELAJAHI BERITA LAINNYA", style = MaterialTheme.typography.labelLarge, color = Color.Gray)
                }

                items(vm.discoveryList) { news ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), colors = CardDefaults.cardColors(containerColor = Color.White), elevation = CardDefaults.cardElevation(2.dp)) {
                        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text(news.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                Text(news.category, fontSize = 12.sp, color = maroon)
                            }
                            Button(onClick = {
                                vm.incrementRead()
                                scope.launch { NewsRepository().getDetailAsync(news.id) }
                            }, colors = ButtonDefaults.buttonColors(containerColor = maroon)) {
                                Text("BACA", fontSize = 10.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}