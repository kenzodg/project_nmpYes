package com.nmpyes.tripyuk

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.KeyEvent
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nmpyes.tripyuk.databinding.FragmentExploreBinding
import org.json.JSONObject

class ExploreFragment : Fragment() {
    private lateinit var binding: FragmentExploreBinding
    var destinasiList: ArrayList<Destinasi> = ArrayList()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentExploreBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // cari destinasi saat tombol Enter ditekan (Week 6)
        binding.txtSearch.setOnKeyListener { v, keyCode, event ->
            if (keyCode == KeyEvent.KEYCODE_ENTER) {
                loadDestinasi()
            }
            true
        }
    }

    override fun onResume() {
        super.onResume()
        loadDestinasi()
    }

    fun loadDestinasi() {
        val cari = binding.txtSearch.text.toString()
        val shared = requireActivity().getSharedPreferences(Global.SHARED_FILE, Context.MODE_PRIVATE)
        val userId = shared.getInt(Global.USER_ID, 0)

        val q = Volley.newRequestQueue(activity)
        val url = Global.URL + "get_destinasi.php"
        val stringRequest = object : StringRequest(
            Request.Method.POST, url,
            Response.Listener {
                Log.d("apiresult", it)
                val obj = JSONObject(it)
                if (obj.getString("result") == "SUCCESS") {
                    val data = obj.getJSONArray("data")
                    val sType = object : TypeToken<List<Destinasi>>() {}.type
                    destinasiList = Gson().fromJson(data.toString(), sType) as ArrayList<Destinasi>
                } else {
                    destinasiList = ArrayList()
                }
                updateList()
            },
            Response.ErrorListener {
                Log.e("apiresult", it.message.toString())
            }
        ) {
            override fun getParams() = hashMapOf(
                "user_id" to userId.toString(),
                "cari" to cari
            )
        }
        q.add(stringRequest)
    }

    fun updateList() {
        binding.recViewExplore.layoutManager = LinearLayoutManager(activity)
        binding.recViewExplore.setHasFixedSize(true)
        binding.recViewExplore.adapter = DestinasiAdapter(destinasiList)
    }
}