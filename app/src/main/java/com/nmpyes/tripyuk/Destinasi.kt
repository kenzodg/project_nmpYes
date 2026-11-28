package com.nmpyes.tripyuk

import java.io.Serializable

class Destinasi(
    var id: Int,
    var nama: String,
    var lokasi: String,
    var kategori: String,
    var deskripsi: String,
    var image_url: String,
    var harga_tiket: Int,
    var is_favorit: Int
): Serializable {
    override fun toString() = nama
}