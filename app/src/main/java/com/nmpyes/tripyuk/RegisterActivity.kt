package com.nmpyes.tripyuk

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.nmpyes.tripyuk.databinding.ActivityRegisterBinding
import org.json.JSONObject

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnDirLogin.setOnClickListener {
            finish()
        }

        binding.btnRegisterAkun.setOnClickListener {
            val email = binding.txtEmailReg.text.toString()
            val nama = binding.txtNamaReg.text.toString()
            val password = binding.txtPasswordReg.text.toString()
            val konfirmasi = binding.txtKonfPass.text.toString()

            if(email == "" || nama == "" || password == ""){
                Toast.makeText(this, "Kolom wajib diisi", Toast.LENGTH_SHORT).show()
            }else if(password != konfirmasi){
                Toast.makeText(this, "Konfirmasi password tidak sama", Toast.LENGTH_SHORT).show()
            }else{
                register(email, nama, password)
            }
        }
    }
    fun register(email: String, nama: String, password: String){
        val q = Volley.newRequestQueue(this)
        val url = Global.URL + "register.php"
        val sr = object : StringRequest(
            Request.Method.POST, url, Response.Listener{
                Log.d("apiresult", it)
                val obj = JSONObject(it)
                Toast.makeText(this, obj.getString("message"), Toast.LENGTH_SHORT).show()
                if(obj.getString("result") == "SUCCESS"){
                    finish()
                }
            }, Response.ErrorListener{
                Log.e("apiresult", it.message.toString())
                Toast.makeText(this, "Gagal Terhubung ke Server", Toast.LENGTH_SHORT).show()
            }
        ){
            override fun getParams() = hashMapOf(
                "email" to email,
                "nama" to nama,
                "password" to password
            )
        }
        q.add(sr)
    }
}