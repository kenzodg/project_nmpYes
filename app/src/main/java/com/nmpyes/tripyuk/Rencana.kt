package com.nmpyes.tripyuk

data class Rencana(
    var id: Int,
    var image_url: String,
    var destinasi_id: Int,
    var nama_destinasi: String,
    var nama_perjalanan: String,
    var tanggal: String,
    var jenis: String,
    var menginap: Int,
    var catatan: String
)
