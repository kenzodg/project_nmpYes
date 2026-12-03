package com.nmpyes.tripyuk

import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.Response
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.nmpyes.tripyuk.databinding.CardWisataHomeBinding
import com.squareup.picasso.Picasso

class DestinasiAdapter (val destinasiList: ArrayList<Destinasi>, val modeFavorit: Boolean = false):RecyclerView.Adapter<DestinasiAdapter.DestinasiViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): DestinasiViewHolder {
        val binding = CardWisataHomeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return DestinasiViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: DestinasiViewHolder,
        position: Int
    ) {
        val url = Global.URL + "images/" + destinasiList[position].image_url
        Picasso.get().load(url).into(holder.binding.imgWisata)

        with(holder.binding){
            txtTitle.text = destinasiList[position].nama
            txtLokasi.text = destinasiList[position].lokasi
//            txtDescription.text = destinasiList[position].deskripsi

            if(destinasiList[position].is_favorit == 1){
                btnFavorite.setImageResource(R.drawable.baseline_favorite_24)
            }else{
                btnFavorite.setImageResource(R.drawable.baseline_favorite_border_24)
            }

            btnDetail.setOnClickListener {
                val intent = Intent(holder.itemView.context, WisataDetailActivity::class.java)
                intent.putExtra(WisataDetailActivity.DESTINASI, destinasiList[position])
                holder.itemView.context.startActivity(intent)
            }

            btnFavorite.setOnClickListener {
                val destinasi = destinasiList[position]
                var statusBaru = 1
                if(destinasi.is_favorit == 1){
                    statusBaru = 0
                }

                val shared = holder.itemView.context.getSharedPreferences(Global.SHARED_FILE, Context.MODE_PRIVATE)
                val userId = shared.getInt(Global.USER_ID, 0)

                val q = Volley.newRequestQueue(holder.itemView.context)
                val url = Global.URL + "set_favorit.php"
                val sr = object: StringRequest(
                    Request.Method.POST, url, Response.Listener{
                        Log.d("apiresult", it)
                        if(destinasi.is_favorit != statusBaru){
                            destinasi.is_favorit = statusBaru
                            if(modeFavorit && statusBaru == 0){
                                destinasiList.removeAt(position)
                            }
                            notifyDataSetChanged()
                        }
                    },Response.ErrorListener{
                        Log.e("apiresult", it.message.toString())
                    }
                ){
                    override fun getParams() = hashMapOf(
                        "user_id" to userId.toString(),
                        "destinasi_id" to destinasi.id.toString(),
                        "status" to statusBaru.toString()
                    )
                }
                q.add(sr)
            }
        }
    }

    override fun getItemCount() = destinasiList.size

    class DestinasiViewHolder(val binding: CardWisataHomeBinding):
        RecyclerView.ViewHolder(binding.root)
}