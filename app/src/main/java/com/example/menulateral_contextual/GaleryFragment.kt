package com.example.menulateral_contextual

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.menulateral.PhotoAdapter

class GalleryFragment : Fragment() {

    private val sampleImages = listOf(
        R.drawable.sample_1,
        R.drawable.sample_1,
        R.drawable.sample_1,
        R.drawable.sample_1,
        R.drawable.sample_1
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_gallery, container, false)
        val recycler: RecyclerView = view.findViewById(R.id.recycler_gallery)
        recycler.layoutManager = StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
        recycler.adapter = PhotoAdapter(sampleImages)
        return view
    }
}