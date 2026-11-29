package com.nmpyes.tripyuk

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.snackbar.Snackbar
import com.nmpyes.tripyuk.databinding.ActivityWisataDetailBinding
import com.squareup.picasso.Picasso

class WisataDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityWisataDetailBinding

    companion object{
        val DESTINASI = "destinasi"
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWisataDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val destinasi = intent.getSerializableExtra(DESTINASI) as Destinasi
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = destinasi.nama
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val url = Global.URL + "images/" + destinasi.image_url
        Picasso.get().load(url).into(binding.imgDetail)

        with(binding){
            txtNama.text = destinasi.nama
            txtLokasi.text = destinasi.lokasi
            if(destinasi.harga_tiket == 0){
                txtHarga.text = "Tiket Masuk: Gratis"
            }else{
                txtHarga.text = "Tiket Masuk: Rp ${destinasi.harga_tiket}"
            }
            txtDeskripsi.text = destinasi.deskripsi

            binding.btnMaps.setOnClickListener {
                val mapIntent = Intent(Intent.ACTION_VIEW)
                mapIntent.data = Uri.parse("geo:0,0?q=" + destinasi.nama)
                val shareIntent = Intent.createChooser(mapIntent, "Buka Lokasi")
                startActivity(shareIntent)
            }

            binding.btnShare.setOnClickListener {
                val sendIntent = Intent()
                sendIntent.action = Intent.ACTION_SEND
                sendIntent.putExtra(
                    Intent.EXTRA_TEXT,
                    "Yuk ke ${destinasi.nama} di ${destinasi.lokasi}"
                )
                sendIntent.type = "text/plain"
                val shareIntent = Intent.createChooser(sendIntent, "Bagikan Destinasi")
                startActivity(shareIntent)
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.toolbar_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when(item.itemId){
            android.R.id.home -> {
                finish()
            }
        }
        return true
    }
}