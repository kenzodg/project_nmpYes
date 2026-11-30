package com.nmpyes.tripyuk

import android.content.Context
import android.os.Bundle
import android.util.Log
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
import com.nmpyes.tripyuk.databinding.FragmentFavoriteBinding
import org.json.JSONObject

class FavoriteFragment : Fragment() {
    private lateinit var binding: FragmentFavoriteBinding
    var favoritList: ArrayList<Destinasi> = ArrayList()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentFavoriteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onResume() {
        super.onResume()

        val shared = requireActivity().getSharedPreferences(Global.SHARED_FILE, Context.MODE_PRIVATE)
        val userId = shared.getInt(Global.USER_ID, 0)

        val q = Volley.newRequestQueue(activity)
        val url = Global.BASE_URL + "get_destinasi.php"
        val stringRequest = object : StringRequest(
            Request.Method.POST, url,
            Response.Listener {
                Log.d("apiresult", it)
                val obj = JSONObject(it)
                if (obj.getString("result") == "SUCCESS") {
                    val data = obj.getJSONArray("data")
                    val sType = object : TypeToken<List<Destinasi>>() {}.type
                    val semuaDestinasi = Gson().fromJson(data.toString(), sType) as ArrayList<Destinasi>

                    // ambil hanya destinasi yang difavoritkan
                    favoritList = ArrayList()
                    for (destinasi in semuaDestinasi) {
                        if (destinasi.is_favorit == 1) {
                            favoritList.add(destinasi)
                        }
                    }
                    updateList()
                }
            },
            Response.ErrorListener {
                Log.e("apiresult", it.message.toString())
            }
        ) {
            override fun getParams() = hashMapOf(
                "user_id" to userId.toString()
            )
        }
        q.add(stringRequest)
    }

    fun updateList() {
        binding.recViewFavorit.layoutManager = LinearLayoutManager(activity)
        binding.recViewFavorit.setHasFixedSize(true)
        binding.recViewFavorit.adapter = DestinasiAdapter(favoritList, true)
    }
}