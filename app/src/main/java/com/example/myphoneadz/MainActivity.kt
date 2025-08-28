package com.example.myphoneadz

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myphoneadz.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var phoneName: String
    private var isBookmarked = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get string dari strings.xml
        phoneName = getString(R.string.phone_name)

        with(binding){
            btnSave.setOnClickListener {
                isBookmarked = !isBookmarked

                val icon = if (isBookmarked){
                    R.drawable.baseline_bookmark_filled_24
                } else {
                    R.drawable.outline_bookmark_24
                }

                // Set icon ke button
                btnSave.setCompoundDrawablesWithIntrinsicBounds(
                    ContextCompat.getDrawable(this@MainActivity, icon),
                    null,
                    null,
                    null
                )

                // Show Toast
                val message = if (isBookmarked) {
                    "$phoneName telah disimpan ke bookmark"
                } else {
                    "$phoneName dihapus dari bookmark"
                }

                Toast.makeText(this@MainActivity, message,
                    Toast.LENGTH_SHORT).show()
            }
        }
    }
}