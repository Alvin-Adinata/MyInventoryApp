package com.example.myinventoryapp

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, "InventarisDB", null, 3) { // Versi naik ke 3

    override fun onCreate(db: SQLiteDatabase?) {
        db?.execSQL("CREATE TABLE tb_barang (id INTEGER PRIMARY KEY AUTOINCREMENT, nama TEXT, stok INTEGER, deskripsi TEXT)")

        // Data awal
        db?.execSQL("INSERT INTO tb_barang (nama, stok, deskripsi) VALUES ('Laptop MacBook', 5, 'Laptop Apple dengan chip M2, RAM 8GB, SSD 256GB.')")
        db?.execSQL("INSERT INTO tb_barang (nama, stok, deskripsi) VALUES ('Samsung Galaxy S24', 12, 'Smartphone flagship Samsung terbaru dengan kamera AI.')")
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        // Jika versi lama kurang dari 3, hapus dan buat ulang saja agar bersih untuk latihan
        db?.execSQL("DROP TABLE IF EXISTS tb_barang")
        onCreate(db)
    }

    fun tambahBarang(nama: String, stok: Int, deskripsi: String) {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put("nama", nama)
            put("stok", stok)
            put("deskripsi", deskripsi)
        }
        db.insert("tb_barang", null, values)
        db.close()
    }

    fun updateBarang(id: Int, nama: String, stok: Int, deskripsi: String) {
        val db = this.writableDatabase
        val values = ContentValues().apply {
            put("nama", nama)
            put("stok", stok)
            put("deskripsi", deskripsi)
        }
        db.update("tb_barang", values, "id=?", arrayOf(id.toString()))
        db.close()
    }

    fun hapusBarang(id: Int) {
        val db = this.writableDatabase
        db.delete("tb_barang", "id=?", arrayOf(id.toString()))
        db.close()
    }

    fun getAllBarang(): List<Barang> {
        val list = mutableListOf<Barang>()
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM tb_barang", null)
        if (cursor.moveToFirst()) {
            do {
                list.add(Barang(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getInt(2),
                    cursor.getString(3) ?: ""
                ))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }
}