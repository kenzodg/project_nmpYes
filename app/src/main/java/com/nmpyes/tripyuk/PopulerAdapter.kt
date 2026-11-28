package com.nmpyes.tripyuk

import android.content.Intent
import android.text.Layout
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.nmpyes.tripyuk.databinding.CardWisataHomeBinding
import com.squareup.picasso.Picasso

class PopulerAdapter(val destinasiList: ArrayList<Destinasi>):
    RecyclerView.Adapter<PopulerAdapter.PopulerViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PopulerViewHolder {
        val binding = CardWisataHomeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PopulerViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: PopulerViewHolder,
        position: Int
    ) {
        val url = Global.URL + "images/" + destinasiList[position].image_url
        Picasso.get().load(url).into(holder.binding.imgWisata)

        with(holder.binding) {
            txtTitle.text = destinasiList[position].nama
            txtLokasi.text = destinasiList[position].lokasi

            btnDetail.setOnClickListener {
                val intent = Intent(holder.itemView.context, WisataDetailActivity::class.java)
                intent.putExtra(WisataDetailActivity.DESTINASI, destinasiList[position])
                holder.itemView.context.startActivity(intent)
            }
        }
    }

    override fun getItemCount(): Int {
        return destinasiList.size
    }

    class PopulerViewHolder(val binding: CardWisataHomeBinding):
            RecyclerView.ViewHolder(binding.root)


}