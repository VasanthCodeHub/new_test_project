package com.example.uitest

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.NestedScrollView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.transition.Visibility
import androidx.viewpager2.widget.ViewPager2

class MainActivity : AppCompatActivity() {

    private lateinit var bannerViewPager: ViewPager2
    private lateinit var dotsIndicator: LinearLayout
    private lateinit var recyclerView: RecyclerView
    private lateinit var bottomButton: Button
    private lateinit var nestedScrollView: NestedScrollView

    private val bannerImages: List<Int> = listOf(
        R.drawable.banner_1,
        R.drawable.banner_2,
        R.drawable.banner_3,
        R.drawable.banner_4
    )

    private val dataList = listOf(
        DataItem("Item 1", "Description for item 1"),
        DataItem("Item 2", "Description for item 2"),
        DataItem("Item 3", "Description for item 3"),
        DataItem("Item 4", "Description for item 4"),
        DataItem("Item 5", "Description for item 5"),
        DataItem("Item 6", "Description for item 6"),
        DataItem("Item 7", "Description for item 7"),
        DataItem("Item 8", "Description for item 8"),
        DataItem("Item 9", "Description for item 9"),
        DataItem("Item 10", "Description for item 10")

    )

    private val handler = Handler(Looper.getMainLooper())
    private var currentPage = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initViews()
        setupBanner()
        setupRecyclerView()
        setupButton()
    }

    private fun initViews() {
        bannerViewPager = findViewById(R.id.bannerViewPager)
        dotsIndicator = findViewById(R.id.dotsIndicator)
        recyclerView = findViewById(R.id.recyclerView)
        bottomButton = findViewById(R.id.bottomButton)
        nestedScrollView = findViewById(R.id.nestedScrollView)
        bottomButton.visibility = View.GONE
    }

    private fun setupBanner() {
        val bannerAdapter = BannerAdapter(bannerImages)
        bannerViewPager.adapter = bannerAdapter

        setupDotsIndicator(0)

        bannerViewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                currentPage = position
                setupDotsIndicator(position)
            }
        })

        startAutoScroll()

        // Smooth page transformer
        bannerViewPager.setPageTransformer { page, position ->
            page.translationX = -position * page.width * 0.15f
            page.alpha = 1f - kotlin.math.abs(position).coerceIn(0f, 1f) * 0.3f
        }
    }

    private fun setupDotsIndicator(position: Int) {
        dotsIndicator.removeAllViews()
        val dots = arrayOfNulls<ImageView>(bannerImages.size)

        for (i in dots.indices) {
            dots[i] = ImageView(this)
            dots[i]?.setImageResource(R.drawable.outline_minimize_24)

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.setMargins(8, 0, 8, 0)

            dots[i]?.layoutParams = params
            dots[i]?.alpha = if (i == position) 1.0f else 0.5f

            dotsIndicator.addView(dots[i])
        }
    }

    private fun startAutoScroll() {
        val runnable = object : Runnable {
            override fun run() {
                if (currentPage == bannerImages.size) {
                    currentPage = 0
                }
                bannerViewPager.setCurrentItem(currentPage++, true)
                handler.postDelayed(this, 3000)
            }
        }
        handler.postDelayed(runnable, 3000)
    }

    private fun setupRecyclerView() {
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = DataAdapter(dataList)
        // Attach scroll listener to NestedScrollView instead
        nestedScrollView.setOnScrollChangeListener { _, _, scrollY, _, oldScrollY ->
            val dy = scrollY - oldScrollY

            if (dy > 0) {
//                // Scrolling down - show button quickly
//                bottomButton.animate()
//                    .translationY(0f)
//                    .alpha(1f)
//                    .setDuration(50)
//                    .start()
                bottomButton.visibility = View.VISIBLE
            } else if (dy < 0) {
                // Scrolling up - hide button
//                bottomButton.animate()
//                    .translationY(bottomButton.height.toFloat() + 32f)
//                    .alpha(0f)
//                    .setDuration(50)
//                    .start()
                bottomButton.visibility = View.GONE
            }
        }
    }

    private fun setupButton() {
        bottomButton.setOnClickListener {
            val intent = Intent(this, Second::class.java)
            startActivity(intent)
            Toast.makeText(this, "Button Clicked!", Toast.LENGTH_SHORT).show()
        }
    }


    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacksAndMessages(null)
    }
}

// --- Data Model ---
data class DataItem(val title: String, val description: String)

// --- Banner Adapter ---
class BannerAdapter(private val images: List<Int>) :
    RecyclerView.Adapter<BannerAdapter.BannerViewHolder>() {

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
class DataAdapter(private val dataList: List<DataItem>) :
    RecyclerView.Adapter<DataAdapter.DataViewHolder>() {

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
