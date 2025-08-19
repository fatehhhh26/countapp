package com.example.countapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.countapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var number = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Menampilkan angka awal
        binding.textNumber.text = number.toString()

        // Tombol untuk menambah angka
        binding.btnCount.setOnClickListener {
            number++
            binding.textNumber.text = number.toString()
        }

        // Tombol untuk menampilkan Toast
        binding.btnToast.setOnClickListener {
            Toast.makeText(this@MainActivity, "Count: $number", Toast.LENGTH_SHORT).show()
        }

        // Optional: Aktifkan edge-to-edge layout jika diperlukan
        enableEdgeToEdge()
    }
}
