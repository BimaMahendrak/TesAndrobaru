package com.example.tesandrobaru

import android.Manifest
import android.annotation.SuppressLint
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.tesandrobaru.databinding.ActivityAddDataBinding
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class AddDataActivity : AppCompatActivity() {

    // Cukup gunakan satu binding untuk semua view. Ini adalah cara modern.
    private lateinit var binding: ActivityAddDataBinding
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var databaseReference: DatabaseReference

    // Launcher untuk meminta izin lokasi.
    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted: Boolean ->
            if (isGranted) {
                // Izin diberikan, langsung dapatkan lokasi
                getCurrentLocation()
            } else {
                // Izin ditolak, beri tahu pengguna
                Toast.makeText(this, "Izin lokasi ditolak.", Toast.LENGTH_SHORT).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Inisialisasi View Binding
        binding = ActivityAddDataBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inisialisasi klien lokasi
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        // Inisialisasi referensi database
        databaseReference = FirebaseDatabase.getInstance().getReference("DataLokasi")

        // Panggil fungsi untuk mengatur semua listener
        setupListeners()
    }

    // Satu tempat untuk mengatur semua aksi klik.
    private fun setupListeners() {
        // Listener untuk tombol kembali
        binding.btnBack.setOnClickListener {
            finish() // Gunakan finish() untuk kembali ke activity sebelumnya (LandingActivity)
        }

        // Listener untuk tombol "Create"
        binding.btnCreate.setOnClickListener {
            createData()
        }

        // Listener untuk tombol dapatkan lokasi GPS
        binding.btnGetLocation.setOnClickListener {
            checkLocationPermission()
        }
    }

    // Fungsi untuk menyimpan data ke Firebase
    private fun createData() {
        val lokasi = binding.etLokasi.text.toString().trim()
        val longitude = binding.etLongitude.text.toString().trim()
        val latitude = binding.etLatitude.text.toString().trim()

        if (lokasi.isEmpty() || longitude.isEmpty() || latitude.isEmpty()) {
            Toast.makeText(this, "Semua kolom harus diisi", Toast.LENGTH_SHORT).show()
            return // Hentikan fungsi jika ada yang kosong
        }

        // Buat ID unik untuk setiap entri data menggunakan push()
        val lokasiId = databaseReference.push().key!!
        val lokasiData = LokasiDatabase(lokasi, longitude, latitude)

        databaseReference.child(lokasiId).setValue(lokasiData)
            .addOnSuccessListener {
                Toast.makeText(this, "Data Berhasil Ditambahkan", Toast.LENGTH_SHORT).show()
                finish() // Kembali ke LandingActivity setelah sukses
            }
            .addOnFailureListener {
                Toast.makeText(this, "Data Gagal Ditambahkan: ${it.message}", Toast.LENGTH_SHORT).show()
            }
    }

    // Fungsi untuk mengecek izin lokasi
    private fun checkLocationPermission() {
        when {
            ContextCompat.checkSelfPermission(
                this, Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED -> {
                // Izin sudah ada, langsung dapatkan lokasi
                getCurrentLocation()
            }
            else -> {
                // Izin belum ada, minta izin ke pengguna
                requestPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
            }
        }
    }

    // Fungsi untuk mendapatkan lokasi saat ini
    @SuppressLint("MissingPermission") // Aman karena kita sudah cek izin sebelumnya
    private fun getCurrentLocation() {
        fusedLocationClient.lastLocation.addOnSuccessListener { location: Location? ->
            if (location != null) {
                // Lokasi berhasil didapat, masukkan ke EditText
                binding.etLatitude.setText(location.latitude.toString())
                binding.etLongitude.setText(location.longitude.toString())
                Toast.makeText(this, "Lokasi berhasil didapatkan!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Gagal mendapatkan lokasi. Pastikan GPS aktif.", Toast.LENGTH_LONG).show()
            }
        }.addOnFailureListener {
            Toast.makeText(this, "Error mendapatkan lokasi: ${it.message}", Toast.LENGTH_LONG).show()
        }
    }
}
