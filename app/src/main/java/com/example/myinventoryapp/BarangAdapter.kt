package com.example.myinventoryapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class BarangAdapter(
    private val listBarang: List<Barang>,
    private val onItemClick: (Barang) -> Unit,
    private val onEditClick: (Barang) -> Unit,
    private val onDeleteClick: (Barang) -> Unit
) : RecyclerView.Adapter<BarangAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val container: View = view.findViewById(R.id.container_item)
        val txtNama: TextView = view.findViewById(R.id.txt_nama_barang)
        val txtStok: TextView = view.findViewById(R.id.txt_stok_barang)
        val btnEdit: ImageView = view.findViewById(R.id.img_edit)
        val btnDelete: ImageView = view.findViewById(R.id.img_delete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_barang, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val barang = listBarang[position]
        holder.txtNama.text = barang.nama
        holder.txtStok.text = "Stok: ${barang.stok}"

        holder.container.setOnClickListener { onItemClick(barang) }
        holder.btnEdit.setOnClickListener { onEditClick(barang) }
        holder.btnDelete.setOnClickListener { onDeleteClick(barang) }
    }

    override fun getItemCount(): Int = listBarang.size
}