package com.nmpyes.tripyuk

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.android.material.snackbar.Snackbar
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nmpyes.tripyuk.databinding.ActivityWisataDetailBinding
import com.squareup.picasso.Picasso
import org.json.JSONObject

class WisataDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityWisataDetailBinding
    private lateinit var destinasi: Destinasi

    companion object{
        val DESTINASI = "destinasi"
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWisataDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        destinasi = intent.getSerializableExtra(DESTINASI) as Destinasi
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = ""
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.navigationIcon?.setTint(android.graphics.Color.BLACK)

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
        val menuFavorit = menu?.findItem(R.id.itemFavorite)
        if(destinasi.is_favorit == 1){
            menuFavorit?.setIcon(R.drawable.baseline_favorite_24)
        }else{
            menuFavorit?.setIcon(R.drawable.baseline_favorite_border_24)
        }
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when(item.itemId){
            android.R.id.home -> {
                finish()
            }
            R.id.itemFavorite -> {
                toogleFavorit(item)
            }
            R.id.itemPlanning -> {
                val intent = Intent(this, MainActivity::class.java)
                intent.putExtra("BUKA_PLANNER", true)
                intent.putExtra("NAMA_DESTINASI", destinasi.nama)
                startActivity(intent)
                finish()
            }
        }
        return true
    }

    private fun toogleFavorit(item: MenuItem){
        var statusBaru = 1
        if(destinasi.is_favorit == 1){
            statusBaru = 0
        }

        val shared = getSharedPreferences(Global.SHARED_FILE, Context.MODE_PRIVATE)
        val userId = shared.getInt(Global.USER_ID, 0)

        val q = Volley.newRequestQueue(this)
        val url = Global.URL + "set_favorit.php"
        val sr = object : StringRequest(
            Request.Method.POST, url,
            Response.Listener {
                Log.d("apiresult", it)
                destinasi.is_favorit = statusBaru
                if(statusBaru == 1){
                    item.setIcon(R.drawable.baseline_favorite_24)
                    Toast.makeText(this, "Ditambahkan ke Favorit", Toast.LENGTH_SHORT).show()
                }else{
                    item.setIcon(R.drawable.baseline_favorite_border_24)
                    Toast.makeText(this, "Dihapus dari Favorit", Toast.LENGTH_SHORT).show()
                }
            },
            Response.ErrorListener {
                Log.e("apiresult", it.message.toString())
            }
        ) {
            override fun getParams() = hashMapOf(
                "user_id" to userId.toString(),
                "destinasi_id" to destinasi.id.toString(),
                "status" to statusBaru.toString()
            )
        }
        q.add(sr)
    }
}