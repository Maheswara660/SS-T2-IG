package com.maheswara660.galeria

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.GridView
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Handle edge-to-edge system bars window insets padding
        val rootLayout = findViewById<View>(R.id.root_layout)
        ViewCompat.setOnApplyWindowInsetsListener(rootLayout) { view, windowInsets ->
            val insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(insets.left, insets.top, insets.right, insets.bottom)
            windowInsets
        }

        // Tech image node resources from res/drawable folder
        val imageIds = listOf(
            R.drawable.ic_tech_chip,
            R.drawable.ic_tech_globe,
            R.drawable.ic_tech_radar,
            R.drawable.ic_tech_processor,
            R.drawable.ic_tech_quantum,
            R.drawable.ic_tech_shield
        )

        val imageNames = listOf(
            "Microchip Core",
            "Global Network",
            "Sonar Scan",
            "CPU Processor",
            "Quantum Grid",
            "Security Shield"
        )

        // Find GridView, set adapter, and assign item click listener
        val gridView = findViewById<GridView>(R.id.grid_view)
        val adapter = ImageAdapter(this, imageIds, imageNames)
        gridView.adapter = adapter

        // Toast the image name when tapped
        gridView.setOnItemClickListener { _, _, position, _ ->
            val name = imageNames[position]
            Toast.makeText(this, name, Toast.LENGTH_SHORT).show()
        }
    }
}

// Custom GridAdapter implementation extending BaseAdapter to inflate cell views
class ImageAdapter(
    private val context: android.content.Context,
    private val imageIds: List<Int>,
    private val imageNames: List<String>
) : BaseAdapter() {

    override fun getCount(): Int = imageIds.size

    override fun getItem(position: Int): Any = imageIds[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.grid_item, parent, false)
        val imageView = view.findViewById<ImageView>(R.id.item_image)
        val textView = view.findViewById<TextView>(R.id.item_name)
        
        imageView.setImageResource(imageIds[position])
        textView.text = imageNames[position]
        
        return view
    }
}