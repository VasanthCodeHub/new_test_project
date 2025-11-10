package com.example.uitest

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2

class Second : AppCompatActivity() {

    private lateinit var bannerViewPager: ViewPager2
    private lateinit var recyclerView: RecyclerView


    private val bannerImages: List<Int> = listOf(
        R.drawable.banner_1,
        R.drawable.banner_2,
        R.drawable.banner_3,
        R.drawable.banner_4
    )

    private val dataList = listOf(
        DataItem1("Item 1", "Description for item 1"),
        DataItem1("Item 2", "Description for item 2"),
        DataItem1("Item 3", "Description for item 3"),
        DataItem1("Item 4", "Description for item 4"),
        DataItem1("Item 5", "Description for item 5"),
        DataItem1("Item 6", "Description for item 6"),
        DataItem1("Item 7", "Description for item 7"),
        DataItem1("Item 8", "Description for item 8"),
        DataItem1("Item 9", "Description for item 9"),
        DataItem1("Item 10", "Description for item 10"),
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.second)
        bannerViewPager = findViewById(R.id.b1)

        recyclerView = findViewById(R.id.r1)

        val bannerAdapter = BannerAdapter(bannerImages)
        bannerViewPager.adapter = bannerAdapter

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = DataAdapter1(dataList)

    }

}

// --- Data Model ---
data class DataItem1(val title: String, val description: String)

// --- Banner Adapter ---
class BannerAdapter1(private val images: List<Int>) :
    RecyclerView.Adapter<BannerAdapter1.BannerViewHolder>() {

    class BannerViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageView: ImageView = view.findViewById(R.id.bannerImage)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BannerViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_banner, parent, false)
        return BannerViewHolder(view)
    }

    override fun onBindViewHolder(holder: BannerViewHolder, position: Int) {
        holder.imageView.setImageResource(images[position])
    }

    override fun getItemCount() = images.size
}

// --- RecyclerView Adapter ---
class DataAdapter1(private val dataList: List<DataItem1>) :
    RecyclerView.Adapter<DataAdapter1.DataViewHolder>() {

    class DataViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val titleText: TextView = view.findViewById(R.id.titleText)
        val descriptionText: TextView = view.findViewById(R.id.descriptionText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DataViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_data, parent, false)
        return DataViewHolder(view)
    }

    override fun onBindViewHolder(holder: DataViewHolder, position: Int) {
        val item = dataList[position]
        holder.titleText.text = item.title
        holder.descriptionText.text = item.description
    }

    override fun getItemCount() = dataList.size
}
