package com.example.smarttest.presentation

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.smarttest.R
import com.example.smarttest.data.AddressResponse

class AddressAdapter(
    private val addressList: List<AddressResponse>,
    private val onItemClick: (AddressResponse) -> Unit
) : RecyclerView.Adapter<AddressAdapter.AddressViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AddressViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_address, parent, false)
        return AddressViewHolder(view)
    }

    override fun onBindViewHolder(holder: AddressViewHolder, position: Int) {
        val address = addressList[position]
        holder.bind(address)
        holder.itemView.setOnClickListener { onItemClick(address) }
    }

    override fun getItemCount(): Int = addressList.size

    class AddressViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val textView: TextView = itemView.findViewById(R.id.addressText)

        fun bind(address: AddressResponse) {
            textView.text = "${address.logradouro}, ${address.bairro}, ${address.localidade} - ${address.uf}"
        }
    }
}
