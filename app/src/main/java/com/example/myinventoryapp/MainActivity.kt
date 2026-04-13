package com.example.myinventoryapp

import android.os.Bundle
import android.text.InputType
import android.view.Gravity
import android.widget.EditText
import android.widget.LinearLayout
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private lateinit var rvBarang: RecyclerView
    private lateinit var fabAdd: FloatingActionButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = DatabaseHelper(this)
        rvBarang = findViewById(R.id.rv_barang)
        fabAdd = findViewById(R.id.fab_add)

        tampilkanData()

        fabAdd.setOnClickListener {
            dialogForm(null)
        }
    }

    private fun tampilkanData() {
        val list = db.getAllBarang()
        rvBarang.layoutManager = LinearLayoutManager(this)
        rvBarang.adapter = BarangAdapter(
            list,
            onItemClick = { barang -> dialogDetail(barang) },
            onEditClick = { barang -> dialogForm(barang) },
            onDeleteClick = { barang -> dialogHapus(barang) }
        )
    }

    private fun dialogDetail(barang: Barang) {
        AlertDialog.Builder(this)
            .setTitle("Detail Barang")
            .setMessage("Nama: ${barang.nama}\nStok: ${barang.stok}\n\nDeskripsi:\n${barang.deskripsi}")
            .setPositiveButton("Tutup", null)
            .show()
    }

    private fun dialogHapus(barang: Barang) {
        AlertDialog.Builder(this)
            .setTitle("Hapus Barang")
            .setMessage("Apakah Anda yakin ingin menghapus ${barang.nama}?")
            .setPositiveButton("Hapus") { _, _ ->
                db.hapusBarang(barang.id)
                tampilkanData()
            }
            .setNegativeButton("Batal", null)
            .show()
    }

    private fun dialogForm(barang: Barang?) {
        val builder = AlertDialog.Builder(this)
        val isEdit = barang != null
        builder.setTitle(if (isEdit) "Edit Barang" else "Tambah Barang")

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(60, 40, 60, 10)
        }

        val inputNama = EditText(this).apply {
            hint = "Nama Barang"
            if (isEdit) setText(barang?.nama)
        }
        val inputStok = EditText(this).apply {
            hint = "Stok"
            inputType = InputType.TYPE_CLASS_NUMBER
            if (isEdit) setText(barang?.stok.toString())
        }
        val inputDeskripsi = EditText(this).apply {
            hint = "Deskripsi Barang"
            minLines = 3
            gravity = Gravity.TOP
            if (isEdit) setText(barang?.deskripsi)
        }

        layout.addView(inputNama)
        layout.addView(inputStok)
        layout.addView(inputDeskripsi)
        builder.setView(layout)

        builder.setPositiveButton(if (isEdit) "Update" else "Simpan") { _, _ ->
            val nama = inputNama.text.toString()
            val stokStr = inputStok.text.toString()
            val deskripsi = inputDeskripsi.text.toString()
            val stok = if (stokStr.isNotEmpty()) stokStr.toInt() else 0

            if (nama.isNotEmpty()) {
                if (isEdit) {
                    db.updateBarang(barang!!.id, nama, stok, deskripsi)
                } else {
                    db.tambahBarang(nama, stok, deskripsi)
                }
                tampilkanData()
            }
        }
        builder.setNegativeButton("Batal", null)
        builder.show()
    }
}