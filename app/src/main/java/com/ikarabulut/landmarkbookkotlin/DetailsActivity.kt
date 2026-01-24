package com.ikarabulut.landmarkbookkotlin

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.ikarabulut.landmarkbookkotlin.databinding.ActivityDetailsBinding

class DetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailsBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        val intent = intent
        val selectedLandmark = intent.getSerializableExtra("landmark") as Landmark
        //val selectedLandmark = MySingleton.selectedLandMark

//        selectedLandmark?.let {
//            binding.imageView.setImageResource(it.image)
//            binding.textLandmarkName.text = it.name
//            binding.textLandmarkCountry.text = it.country
//        }

        binding.imageView.setImageResource(selectedLandmark.image)
        binding.textLandmarkName.text = selectedLandmark.name
        binding.textLandmarkCountry.text = selectedLandmark.country

    }
}