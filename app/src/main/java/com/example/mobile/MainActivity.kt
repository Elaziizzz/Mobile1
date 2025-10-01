package com.example.mobile // Pastikan nama paket ini sesuai dengan proyek Anda

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mobile.ui.theme.MobileTheme // Sesuaikan dengan nama tema proyek Anda

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MobileTheme {
                // Surface adalah container utama aplikasi kita
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CounterApp()
                }
            }
        }
    }
}

@Composable
fun CounterApp() {
    // Variabel untuk menyimpan angka. 'remember' membuatnya tidak reset saat UI di-update.
    var count by remember { mutableStateOf(0) }
    // Mendapatkan konteks aplikasi untuk menampilkan Toast
    val context = LocalContext.current

    // Column menata elemen secara vertikal, dari atas ke bawah
    Column(modifier = Modifier.fillMaxSize()) {

        // Tombol TOAST
        Button(
            onClick = {
                Toast.makeText(context, "The current count is $count", Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            shape = RoundedCornerShape(0.dp), // Membuat sudut tidak melengkung
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF673AB7)) // Warna ungu
        ) {
            Text("TOAST", color = Color.White, fontSize = 16.sp)
        }

        // Tampilan Angka
        Text(
            text = "$count",
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f) // 'weight(1f)' membuat elemen ini mengisi semua sisa ruang
                .background(Color(0xFFFFEB3B)), // Warna kuning
            fontSize = 180.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF3E2723),
            textAlign = TextAlign.Center
        )

        // Tombol COUNT
        Button(
            onClick = {
                count++ // Menambah nilai variabel 'count'
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            shape = RoundedCornerShape(0.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF673AB7))
        ) {
            Text("COUNT", color = Color.White, fontSize = 16.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CounterAppPreview() {
    MobileTheme {
        CounterApp()
    }
}