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

//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        arguments?.let {
//            param1 = it.getString(ARG_PARAM1)
//            param2 = it.getString(ARG_PARAM2)
//        }
//    }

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
        loadDestinasi()
    }

//    override fun onResume() {
//        super.onResume()
//
//
//    }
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
        val acakDestinasi = destinasiList.shuffled()
        val listPopuler = ArrayList(acakDestinasi.take(5))
        val listRekomendasi = ArrayList(acakDestinasi.drop(5).take(7))

        binding.recViewPopuler.layoutManager = LinearLayoutManager(activity, LinearLayoutManager.HORIZONTAL, false)
        binding.recViewPopuler.setHasFixedSize(true)
        binding.recViewPopuler.adapter = PopulerAdapter(listPopuler)

        binding.recRekomen.layoutManager = LinearLayoutManager(activity, LinearLayoutManager.HORIZONTAL, false)
        binding.recRekomen.setHasFixedSize(true)
        binding.recRekomen.adapter = DestinasiAdapter(listRekomendasi)
    }

//    companion object {
//        /**
//         * Use this factory method to create a new instance of
//         * this fragment using the provided parameters.
//         *
//         * @param param1 Parameter 1.
//         * @param param2 Parameter 2.
//         * @return A new instance of fragment HomeFragment.
//         */
//        @JvmStatic
//        fun newInstance(param1: String, param2: String) =
//            HomeFragment().apply {
//                arguments = Bundle().apply {
//                    putString(ARG_PARAM1, param1)
//                    putString(ARG_PARAM2, param2)
//                }
//            }
//    }
}