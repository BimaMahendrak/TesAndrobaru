package com.example.tesandrobaru.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.tesandrobaru.LokasiDatabase
import com.example.tesandrobaru.databinding.ListGempaBinding

class LokasiAdapter(
    // Ubah menjadi private val. Data akan di-update dari luar.
    private val lokasiList: ArrayList<LokasiDatabase>
) : RecyclerView.Adapter<LokasiAdapter.LokasiViewHolder>() {

    // ViewHolder untuk menampung view dari satu item
    class LokasiViewHolder(val binding: ListGempaBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LokasiViewHolder {
        // Inflate layout untuk satu item
        val binding = ListGempaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return LokasiViewHolder(binding)
    }

    override fun getItemCount(): Int {
        // Kembalikan jumlah item dalam list
        return lokasiList.size
    }

    override fun onBindViewHolder(holder: LokasiViewHolder, position: Int) {
        // Ambil data untuk posisi saat ini
        val currentLokasi = lokasiList[position]

        // Set data ke dalam view menggunakan binding
        holder.binding.tvLokasi1.text = currentLokasi.namaLokasi
        holder.binding.tvLatitude1.text = currentLokasi.latitude
        holder.binding.tvLongitude1.text = currentLokasi.longitude

        // Hapus SEMUA kode yang berhubungan dengan Firebase dari sini.
        // TIDAK BOLEH ada .addValueEventListener di dalam adapter.
    }
}
