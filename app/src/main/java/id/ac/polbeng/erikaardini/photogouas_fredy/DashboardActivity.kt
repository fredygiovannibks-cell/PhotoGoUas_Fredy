package id.ac.polbeng.erikaardini.photogouas_fredy

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DashboardActivity : AppCompatActivity() {

    private lateinit var tvApiStatus: TextView
    private lateinit var tvTotalPhotographers: TextView
    private lateinit var rvPhotographers: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        tvApiStatus = findViewById(R.id.tvApiStatus)
        tvTotalPhotographers = findViewById(R.id.tvTotalPhotographers)
        rvPhotographers = findViewById(R.id.rvPhotographers)

        val btnToDeveloper: Button = findViewById(R.id.btnToDeveloper)
        val btnRefresh: Button = findViewById(R.id.btnRefresh)

        rvPhotographers.layoutManager = LinearLayoutManager(this)

        btnToDeveloper.setOnClickListener {
            startActivity(Intent(this, DeveloperActivity::class.java))
        }

        btnRefresh.setOnClickListener {
            fetchPhotographers()
        }

        fetchPhotographers()
    }

    private fun fetchPhotographers() {
        tvApiStatus.text = "Menghubungkan ke ${ApiConfig.BASE_URL}..."

        ApiConfig.getApiService().getPhotographers().enqueue(object : Callback<PhotographerResponse> {
            override fun onResponse(
                call: Call<PhotographerResponse>,
                response: Response<PhotographerResponse>
            ) {
                if (response.isSuccessful) {
                    val list = response.body()?.data ?: emptyList()
                    tvApiStatus.text = "Terhubung ke Laravel Backend (HTTP ${response.code()})"
                    tvTotalPhotographers.text = "${list.size} Fotografer"
                    rvPhotographers.adapter = PhotographerAdapter(list)
                } else {
                    tvApiStatus.text = "Gagal memuat data (HTTP ${response.code()})"
                }
            }

            override fun onFailure(call: Call<PhotographerResponse>, t: Throwable) {
                tvApiStatus.text = "Koneksi gagal: ${t.localizedMessage}"
            }
        })
    }

    class PhotographerAdapter(private val items: List<PhotographerItem>) :
        RecyclerView.Adapter<PhotographerAdapter.ViewHolder>() {

        class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val tvName: TextView = view.findViewById(R.id.tvPhotographerName)
            val tvSpecialty: TextView = view.findViewById(R.id.tvPhotographerSpecialty)
            val tvCity: TextView = view.findViewById(R.id.tvPhotographerCity)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_photographer, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = items[position]
            holder.tvName.text = item.name ?: "Fotografer #${item.id ?: position + 1}"
            holder.tvSpecialty.text = item.specialty ?: "Jasa Fotografi Umum"
            val city = item.city ?: "Bengkalis"
            val rating = item.rating ?: 5.0
            holder.tvCity.text = "$city • Rating $rating"
        }

        override fun getItemCount(): Int = items.size
    }
}