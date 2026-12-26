package com.loora.coin
import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.*
import com.google.android.gms.ads.*
import com.google.android.gms.ads.interstitial.*
import com.google.android.gms.ads.rewarded.*
class MainActivity : Activity() {
    var coins = 0
    var taps = 0
    lateinit var label: TextView
    var inter: InterstitialAd? = null
    var rewarded: RewardedAd? = null
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        MobileAds.initialize(this)
        val prefs = getSharedPreferences("loora", MODE_PRIVATE)
        coins = prefs.getInt("coins", 0)
        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.gravity = Gravity.CENTER_HORIZONTAL
        root.setBackgroundColor(Color.parseColor("#111827"))
        root.setPadding(40, 80, 40, 0)
        val title = TextView(this)
        title.text = "🪙 Loora Coin"
        title.textSize = 34f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER
        label = TextView(this)
        label.textSize = 28f
        label.setTextColor(Color.YELLOW)
        label.gravity = Gravity.CENTER
        label.text = "Coins: $coins"
        val coin = Button(this)
        coin.text = "🪙\nTAP"
        coin.textSize = 40f
        coin.setOnClickListener {
            coins++; taps++
            label.text = "Coins: $coins"
            prefs.edit().putInt("coins", coins).apply()
            if (taps % 20 == 0) inter?.show(this)
            loadInter()
        }
        val rewardBtn = Button(this)
        rewardBtn.text = "🎁 Video dekho, 50 coins lo"
        rewardBtn.setOnClickListener {
            rewarded?.show(this) {
                coins += 50
                label.text = "Coins: $coins"
                prefs.edit().putInt("coins", coins).apply()
            }
            loadRewarded()
        }
        val banner = AdView(this)
        banner.setAdSize(AdSize.BANNER)
        banner.adUnitId = "ca-app-pub-3940256099942544/6300978111"
        banner.loadAd(AdRequest.Builder().build())
        root.addView(title)
        root.addView(label)
        root.addView(coin)
        root.addView(rewardBtn)
        root.addView(banner)
        setContentView(root)
        loadInter(); loadRewarded()
    }
    fun loadInter() {
        InterstitialAd.load(this, "ca-app-pub-3940256099942544/1033173712", AdRequest.Builder().build(), object : InterstitialAdLoadCallback() {
            override fun onAdLoaded(ad: InterstitialAd) { inter = ad }
        })
    }
    fun loadRewarded() {
        RewardedAd.load(this, "ca-app-pub-3940256099942544/5224354917", AdRequest.Builder().build(), object : RewardedAdLoadCallback() {
            override fun onAdLoaded(ad: RewardedAd) { rewarded = ad }
        })
    }
}
