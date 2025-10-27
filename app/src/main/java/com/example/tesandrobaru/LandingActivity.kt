// File: LandingActivity.kt
package com.example.tesandrobaru

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tesandrobaru.adapter.LokasiAdapter
import com.example.tesandrobaru.databinding.ActivityLandingBinding
import com.google.firebase.database.*

class LandingActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLandingBinding
    private lateinit var databaseReference: DatabaseReference
    private lateinit var lokasiList: ArrayList<LokasiDatabase>
    private lateinit var adapter: LokasiAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLandingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Setup Listener Tombol
        binding.btnTambahdata.setOnClickListener {
            startActivity(Intent(this, AddDataActivity::class.java))
        }

        // 2. Setup RecyclerView
        setupRecyclerView()

        // 3. Ambil data dari Firebase
        fetchDataFromFirebase()
    }

    private fun setupRecyclerView() {
        lokasiList = ArrayList()
        adapter = LokasiAdapter(lokasiList) // Adapter sekarang hanya menerima list
        binding.recyclelanding.layoutManager = LinearLayoutManager(this)
        binding.recyclelanding.adapter = adapter
    }

    private fun fetchDataFromFirebase() {
        databaseReference = FirebaseDatabase.getInstance().getReference("DataLokasi")

        databaseReference.addValueEventListener(object : ValueEventListener {
            @SuppressLint("NotifyDataSetChanged")
            override fun onDataChange(snapshot: DataSnapshot) {
                lokasiList.clear() // Kosongkan list sebelum diisi data baru
                for (dataSnapshot in snapshot.children) {
                    val lokasi = dataSnapshot.getValue(LokasiDatabase::class.java)
                    if (lokasi != null) {
                        lokasiList.add(lokasi)
                    }
                }
                // Beri tahu adapter bahwa datanya sudah diperbarui
                adapter.notifyDataSetChanged()
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@LandingActivity, "Gagal mengambil data: ${error.message}", Toast.LENGTH_LONG).show()
            }
        })
    }
}
