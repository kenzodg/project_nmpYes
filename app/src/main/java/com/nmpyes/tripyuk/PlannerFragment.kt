package com.nmpyes.tripyuk

import android.app.DatePickerDialog
import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.nmpyes.tripyuk.databinding.FragmentPlannerBinding
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import javax.xml.transform.ErrorListener

class PlannerFragment : Fragment() {
    private lateinit var binding: FragmentPlannerBinding
    var destinasiList: ArrayList<Destinasi> = ArrayList()
    var rencanaList: ArrayList<Rencana> = ArrayList()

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
        binding = FragmentPlannerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.txtTanggal.setOnClickListener { showDatePickerDialog() }

        binding.btnSimpanRencana.setOnClickListener {
            val namaPerjalanan = binding.txtNamaPerjalanan.text.toString()

            if(destinasiList.size == 0){
                Toast.makeText(activity, "Data destinasi belum dimuat", Toast.LENGTH_SHORT).show()
            }
            else if (namaPerjalanan == ""){
                Toast.makeText(activity, "Nama perjalanan wajib diisi", Toast.LENGTH_SHORT).show()
            }else if (binding.txtTanggal.tag == null){
                Toast.makeText(activity, "Tanggal perjalanan wajib dipilih", Toast.LENGTH_SHORT).show()
            }else{
                simpanRencana(namaPerjalanan)
            }
        }

        if (destinasiList.size > 0){
            updateSpinner()
        }
    }

    override fun onResume() {
        super.onResume()
        if(destinasiList.size == 0){
            loadDestinasi()
        }
        loadRencana()
    }

    fun updateSpinner(){
        val adapter = ArrayAdapter(requireActivity(), android.R.layout.simple_spinner_item, destinasiList)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerDestinasi.adapter = adapter
    }

    fun updateList(){
        binding.recRencana.layoutManager = LinearLayoutManager(activity)
        binding.recRencana.adapter = RencanaAdapter(rencanaList)
    }

    private fun showDatePickerDialog(){
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val dp = DatePickerDialog(
            requireActivity(),
            {_, selYear, selMonth, selDay ->
                val selDate = Calendar.getInstance()
                selDate.set(selYear, selMonth, selDay)
                val format = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                val display = format.format(selDate.time)
                binding.txtTanggal.setText(display)

                val storageFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                val storedDate = storageFormat.format(selDate.time)
                binding.txtTanggal.tag = storedDate
            },
            year,
            month,
            day
        )
        dp.show()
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
                    updateSpinner()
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

    fun loadRencana(){
        val shared = requireActivity().getSharedPreferences(Global.SHARED_FILE, Context.MODE_PRIVATE)
        val userId = shared.getInt(Global.USER_ID, 0)

        val q = Volley.newRequestQueue(activity)
        val url = Global.URL + "get_rencana.php"
        val sr = object: StringRequest(
            Request.Method.POST, url, Response.Listener{
                Log.d("apiresult", it)
                val obj = JSONObject(it)
                if(obj.getString("result") == "SUCCESS"){
                    val data = obj.getJSONArray("data")
                    val stype = object: TypeToken<List<Rencana>>() {}.type
                    rencanaList = Gson().fromJson(data.toString(), stype) as ArrayList<Rencana>
                }else{
                    rencanaList = ArrayList()
                }
                updateList()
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

    fun simpanRencana(namaPerjalanan: String){
        val shared = requireActivity().getSharedPreferences(Global.SHARED_FILE, Context.MODE_PRIVATE)
        val userId = shared.getInt(Global.USER_ID, 0)

        val destinasi = destinasiList[binding.spinnerDestinasi.selectedItemPosition]
        val tanggal = binding.txtTanggal.tag.toString()
        val catatan = binding.txtCatatan.text.toString()

        var jenis = "Sendiri"
        if(binding.rdbKeluarga.isChecked){
            jenis = "Keluarga"
        }else if(binding.rdbTeman.isChecked){
            jenis = "Teman"
        }

        var menginap = 0
        if(binding.checkMenginap.isChecked){
            menginap = 1
        }

        val q = Volley.newRequestQueue(activity)
        val url = Global.URL + "add_rencana.php"
        val sr = object: StringRequest(
            Request.Method.POST, url, Response.Listener{
                Log.d("apiresult", it)
                val obj = JSONObject(it)
                Toast.makeText(activity, obj.getString("message"), Toast.LENGTH_SHORT).show()

                if(obj.getString("result") == "SUCCESS"){
                    with(binding){
                        txtNamaPerjalanan.setText("")
                        txtTanggal.setText("")
                        txtTanggal.tag = null
                        txtCatatan.setText("")
                        rdbSendiri.isChecked = true
                        checkMenginap.isChecked = false
                        loadRencana()
                    }
                }
            },Response.ErrorListener{
                Log.e("apiresult", it.message.toString())
            }
        ){
            override fun getParams() = hashMapOf(
                "user_id" to userId.toString(),
                "destinasi_id" to destinasi.id.toString(),
                "nama_perjalanan" to namaPerjalanan,
                "tanggal" to tanggal,
                "jenis" to jenis,
                "menginap" to menginap.toString(),
                "catatan" to catatan
            )
        }
        q.add(sr)
    }

//    companion object {
//        /**
//         * Use this factory method to create a new instance of
//         * this fragment using the provided parameters.
//         *
//         * @param param1 Parameter 1.
//         * @param param2 Parameter 2.
//         * @return A new instance of fragment PlannerFragment.
//         */
//        // TODO: Rename and change types and number of parameters
//        @JvmStatic
//        fun newInstance(param1: String, param2: String) =
//            PlannerFragment().apply {
//                arguments = Bundle().apply {
//                    putString(ARG_PARAM1, param1)
//                    putString(ARG_PARAM2, param2)
//                }
//            }
//    }
}