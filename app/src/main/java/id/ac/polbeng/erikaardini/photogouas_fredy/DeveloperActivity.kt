package id.ac.polbeng.erikaardini.photogouas_fredy

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DeveloperActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_developer)

        val tvEndpointInfo: TextView = findViewById(R.id.tvEndpointInfo)
        val btnBackDashboard: Button = findViewById(R.id.btnBackDashboard)

        tvEndpointInfo.text = "Endpoint Backend: ${ApiConfig.BASE_URL}api/photographers"

        btnBackDashboard.setOnClickListener {
            finish()
        }
    }
}