package com.example.mymail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import android.widget.TextView

class PlaceholderFragment : Fragment() {

    companion object {
        private const val ARG_TITLE = "arg_title"
        fun newInstance(title: String): PlaceholderFragment {
            val f = PlaceholderFragment()
            val b = Bundle()
            b.putString(ARG_TITLE, title)
            f.arguments = b
            return f
        }
    }

    private var title: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        title = arguments?.getString(ARG_TITLE)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        // Inflate the layout for this fragment
        val root = inflater.inflate(R.layout.fragment_simple, container, false)

        // IMPORTANT: use root.findViewById inside fragments
        val tv = root.findViewById<TextView>(R.id.center_text)
        tv.text = title ?: "Section"

        return root
    }
}