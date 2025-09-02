package com.example.smarttest.presentation

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.smarttest.R
import com.example.smarttest.data.AddressResponse
import com.example.smarttest.data.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CepLookupActivity : ComponentActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var cepInput: EditText
    private lateinit var scanButton: Button
    private lateinit var searchButton: Button
    private val addressList = mutableListOf<AddressResponse>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cep_lookup)

        recyclerView = findViewById(R.id.recyclerView)
        cepInput = findViewById(R.id.cepInput)
        scanButton = findViewById(R.id.scanButton)
        searchButton = findViewById(R.id.searchButton)

        recyclerView.layoutManager = LinearLayoutManager(this)

        recyclerView.adapter = AddressAdapter(addressList) { address ->
            removeAddress(address)
        }

        scanButton.setOnClickListener {
            //TODO: Implement QR code scanning functionality with camera
        }

        searchButton.setOnClickListener {
            val cep = cepInput.text.toString()
            if (cep.length == 8) {
                fetchAddress(cep)
            } else {
                Toast.makeText(this, "Invalid CEP", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun fetchAddress(cep: String) {
        RetrofitClient.instance.getAddress(cep).enqueue(object : Callback<AddressResponse> {
            override fun onResponse(
                call: Call<AddressResponse>,
                response: Response<AddressResponse>
            ) {
                response.body()?.let {
                    addressList.add(it)
                    recyclerView.adapter?.notifyDataSetChanged()
                } ?: Toast.makeText(this@CepLookupActivity, "Address not found", Toast.LENGTH_SHORT).show()
            }

            override fun onFailure(call: Call<AddressResponse>, t: Throwable) {
                Toast.makeText(this@CepLookupActivity, "Error: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun removeAddress(address: AddressResponse) {
        addressList.remove(address)
        recyclerView.adapter?.notifyDataSetChanged()
    }
}
