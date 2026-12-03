package com.nmpyes.tripyuk

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.viewpager2.widget.ViewPager2
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.nmpyes.tripyuk.databinding.FragmentHomeBinding
import com.android.volley.Request
import com.android.volley.Response
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import org.json.JSONObject

class HomeFragment : Fragment() {
    private lateinit var binding: FragmentHomeBinding
    private var destinasiList: ArrayList<Destinasi> = ArrayList()
    private var listPopuler: ArrayList<Destinasi> = ArrayList()
    private var listRekomen: ArrayList<Destinasi> = ArrayList()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnPlanning.setOnClickListener {
            val viewPager = requireActivity().findViewById<ViewPager2>(R.id.viewPager)
            viewPager.currentItem = 3
        }

        binding.recViewPopuler.layoutManager = LinearLayoutManager(activity, LinearLayoutManager.HORIZONTAL, false)
        binding.recViewPopuler.adapter = DestinasiAdapter(listPopuler)

        binding.recRekomen.layoutManager = LinearLayoutManager(activity, LinearLayoutManager.HORIZONTAL, false)
        binding.recRekomen.adapter = DestinasiAdapter(listRekomen)
    }

    override fun onResume() {
        super.onResume()
        loadDestinasi()
    }

    fun loadDestinasi(){
        val shared = requireActivity().getSharedPreferences(Global.SHARED_FILE, Context.MODE_PRIVATE)
        val userId = shared.getInt(Global.USER_ID, 0)

        val q = Volley.newRequestQueue(activity)
        val url = Global.URL + "get_destinasi.php"
        val sr = object : StringRequest(
            Request.Method.POST, url, Response.Listener{
                Log.d("apiresult", it)
                val obj = JSONObject(it)
                if(obj.getString("result") == "SUCCESS"){
                    val data = obj.getJSONArray("data")
                    val sType = object: TypeToken<List<Destinasi>>() {}.type
                    destinasiList = Gson().fromJson(data.toString(), sType) as ArrayList<Destinasi>
                    updateList()
                }
            },Response.ErrorListener{
                Log.e("apiresult", it.message.toString())
            }
        ){
            override fun getParams() = hashMapOf(
                "user_id" to userId.toString()
            )
        }
        q.add(sr)
    }

    fun updateList(){
        if (listPopuler.isEmpty()) {
            val acakDestinasi = destinasiList.shuffled()
            for (i in 0 until acakDestinasi.size) {
                if (i < 5) {
                    listPopuler.add(acakDestinasi[i])
                } else if (i < 12) {
                    listRekomen.add(acakDestinasi[i])
                }
            }
            binding.recViewPopuler.adapter?.notifyDataSetChanged()
            binding.recRekomen.adapter?.notifyDataSetChanged()
        }else {
            for (baru in destinasiList) {
                for (d in listPopuler) {
                    if (d.id == baru.id) {
                        d.is_favorit = baru.is_favorit
                    }
                }
                for (d in listRekomen) {
                    if (d.id == baru.id) {
                        d.is_favorit = baru.is_favorit
                    }
                }
            }
            binding.recViewPopuler.adapter?.notifyDataSetChanged()
            binding.recRekomen.adapter?.notifyDataSetChanged()
        }
    }
}