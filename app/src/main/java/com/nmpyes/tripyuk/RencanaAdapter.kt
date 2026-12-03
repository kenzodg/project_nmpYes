package com.nmpyes.tripyuk

import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.nmpyes.tripyuk.databinding.CardPlannerBinding
import com.android.volley.Request
import com.android.volley.Response
import com.squareup.picasso.Picasso

class RencanaAdapter(val rencanaList: ArrayList<Rencana>): RecyclerView.Adapter<RencanaAdapter.RencanaViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RencanaViewHolder {
        val binding = CardPlannerBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return RencanaViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: RencanaViewHolder,
        position: Int
    ) {

        val url = Global.URL + "images/" + rencanaList[position].image_url
        Picasso.get().load(url).into(holder.binding.imgWisata)

        var menginap ="Tidak Menginap"
        if(rencanaList[position].menginap == 1){
            menginap = "Menginap"
        }

        with(holder.binding){
            txtNama.text = rencanaList[position].nama_perjalanan
            txtDestinasi.text = rencanaList[position].nama_destinasi
            txtTanggal.text = rencanaList[position].tanggal
            txtJenis.text = menginap
            txtCatatan.text = rencanaList[position].catatan

            btnShare.setOnClickListener {
                val sendIntent = Intent()
                sendIntent.action = Intent.ACTION_SEND
                sendIntent.putExtra(
            Intent.EXTRA_TEXT,
            "Rencana Perjalanan: ${rencanaList[position].nama_perjalanan}\n" +
                    "Destinasi: ${rencanaList[position].nama_destinasi}\n" +
                    "Tanggal: ${rencanaList[position].tanggal}\n" +
                    "Jenis: ${rencanaList[position].jenis} ($menginap)"
                )
                sendIntent.type = "text/plain"
                val shareIntent = Intent.createChooser(sendIntent, "Bagikan Rencana")
                holder.itemView.context.startActivity(shareIntent)
            }

            btnHapus.setOnClickListener {
                val dialog = AlertDialog.Builder(holder.itemView.context)
                dialog.setTitle("Hapus")
                dialog.setMessage("Yakin ingin menghapus rencana ini?")
                dialog.setPositiveButton("Delete"){dialog, _->
                    hapusRencana(holder, position)
                    dialog.dismiss()
                }
                dialog.setNegativeButton("Cancel"){ dialog, _ ->
                    dialog.dismiss()
                }
                dialog.create().show()
            }
        }
    }
    fun hapusRencana(holder: RencanaViewHolder, position: Int){
        val idRencana = rencanaList[position].id
        val shared = holder.itemView.context.getSharedPreferences(Global.SHARED_FILE, Context.MODE_PRIVATE)
        val userId = shared.getInt(Global.USER_ID, 0)

        val q = Volley.newRequestQueue(holder.itemView.context)
        val url = Global.URL + "delete_rencana.php"
        val sr = object: StringRequest(
            Request.Method.POST, url, Response.Listener{
                Log.d("apiresult", it)
                rencanaList.removeAt(position)
                notifyDataSetChanged()
                Toast.makeText(holder.itemView.context, "Rencana berhasil dihapus", Toast.LENGTH_SHORT).show()
            },
            Response.ErrorListener{
                Log.e("apiresult", it.message.toString())
            }
        ){
            override fun getParams() = hashMapOf(
                "id" to idRencana.toString(),
                "user_id" to userId.toString()
            )
        }
        q.add(sr)
    }

    override fun getItemCount(): Int {
        return  rencanaList.size
    }

    class RencanaViewHolder(val binding: CardPlannerBinding):
        RecyclerView.ViewHolder(binding.root)
}