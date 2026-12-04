package com.nmpyes.tripyuk

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.nmpyes.tripyuk.databinding.ActivityLoginBinding
import org.json.JSONObject

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val shared: SharedPreferences = getSharedPreferences(Global.SHARED_FILE, MODE_PRIVATE)
        val userId = shared.getInt(Global.USER_ID, -1)

        if (userId != -1) {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
            return
        }
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        binding.btnLogin.setOnClickListener {
            val email = binding.txtEmail.text.toString()
            val password =binding.txtPassword.text.toString()
            if(email == "" || password == "") {
                Toast.makeText(this, "Email dan Password wajib diisi", Toast.LENGTH_SHORT).show()
            }else{
                login(email, password)
            }
        }
    }

    fun login(email: String, password: String){
        val q = Volley.newRequestQueue(this)
        val url = Global.URL + "login.php"
        val sr = object : StringRequest(
            Request.Method.POST, url,
            Response.Listener{
                Log.d("apiresult", it)
                val obj = JSONObject(it)
                if(obj.getString("result") == "SUCCESS"){
                    val data =obj.getJSONArray("data")
                    val user = data.getJSONObject(0)

                    val shared: SharedPreferences = getSharedPreferences(Global.SHARED_FILE, MODE_PRIVATE)
                    val editor: SharedPreferences.Editor = shared.edit()
                    editor.putInt(Global.USER_ID, user.getInt("id"))
                    editor.apply()

                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                    finish()
                }else{
                    Toast.makeText(this, obj.getString("message"), Toast.LENGTH_SHORT).show()
                }
            }, Response.ErrorListener{
                Log.e("apiresult", it.message.toString())
                Toast.makeText(this, "Gagal terhubung ke server", Toast.LENGTH_LONG).show()
            }
        ){
            override fun getParams() = hashMapOf(
                "email" to email,
                "password" to password
            )
        }
        q.add(sr)

    }

}