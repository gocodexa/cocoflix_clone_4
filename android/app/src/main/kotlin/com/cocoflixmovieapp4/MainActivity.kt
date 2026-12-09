package com.cocoflixmovieapp4

import android.app.role.RoleManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.google.android.gms.ads.nativead.MediaView
import com.google.android.gms.ads.nativead.NativeAd
import com.google.android.gms.ads.nativead.NativeAdView
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugin.common.MethodChannel
import io.flutter.plugins.googlemobileads.GoogleMobileAdsPlugin
import io.flutter.plugins.googlemobileads.NativeAdFactory
import java.lang.ref.WeakReference

object NativeAdSlots {
    fun setPaused(slotId: String, paused: Boolean) {}
    fun remove(slotId: String) {}
}

class ZuppeNativeAdFactory(private val context: Context, private val forceDark: Boolean = false) : NativeAdFactory {
    override fun createNativeAd(nativeAd: NativeAd, customOptions: Map<String, Any>?): NativeAdView {
        val layoutId = if (forceDark) R.layout.nativead1black else R.layout.nativead1white
        val adView = LayoutInflater.from(context).inflate(layoutId, null) as NativeAdView

        val headlineView = adView.findViewById<TextView>(R.id.ad_headline)
        headlineView?.text = nativeAd.headline
        adView.headlineView = headlineView

        val bodyView = adView.findViewById<TextView>(R.id.ad_body)
        if (nativeAd.body != null) {
            bodyView?.text = nativeAd.body
            bodyView?.visibility = View.VISIBLE
        } else {
            bodyView?.visibility = View.GONE
        }
        adView.bodyView = bodyView

        val iconView = adView.findViewById<ImageView>(R.id.ad_app_icon) ?: adView.findViewById<ImageView>(R.id.ad_icon)
        if (nativeAd.icon != null) {
            iconView?.setImageDrawable(nativeAd.icon?.drawable)
            iconView?.visibility = View.VISIBLE
        } else {
            iconView?.visibility = View.GONE
        }
        adView.iconView = iconView

        val mediaView = adView.findViewById<MediaView>(R.id.ad_media)
        if (nativeAd.mediaContent != null) {
            mediaView?.setMediaContent(nativeAd.mediaContent!!)
            mediaView?.visibility = View.VISIBLE
        } else {
            mediaView?.visibility = View.GONE
        }
        adView.mediaView = mediaView

        val ctaView = adView.findViewById<Button>(R.id.ad_call_to_action)
        if (nativeAd.callToAction != null) {
            ctaView?.text = nativeAd.callToAction
            ctaView?.visibility = View.VISIBLE
        } else {
            ctaView?.visibility = View.GONE
        }
        adView.callToActionView = ctaView

        adView.setNativeAd(nativeAd)
        return adView
    }
}

class NativeVideoAdFactory(private val layoutInflater: LayoutInflater) : NativeAdFactory {
    override fun createNativeAd(nativeAd: NativeAd, customOptions: Map<String, Any>?): NativeAdView {
        val adView = layoutInflater.inflate(R.layout.native_video_ad, null) as NativeAdView

        val headlineView = adView.findViewById<TextView>(R.id.ad_headline)
        headlineView.text = nativeAd.headline
        adView.headlineView = headlineView

        val bodyView = adView.findViewById<TextView>(R.id.ad_body)
        nativeAd.body?.let {
            bodyView.text = it
            bodyView.visibility = View.VISIBLE
        } ?: run {
            bodyView.visibility = View.GONE
        }
        adView.bodyView = bodyView

        val iconView = adView.findViewById<ImageView>(R.id.ad_icon) ?: adView.findViewById<ImageView>(R.id.ad_app_icon)
        nativeAd.icon?.let {
            iconView.setImageDrawable(it.drawable)
            iconView.visibility = View.VISIBLE
        } ?: run {
            iconView.visibility = View.GONE
        }
        adView.iconView = iconView

        val mediaView = adView.findViewById<MediaView>(R.id.ad_media)
        nativeAd.mediaContent?.let {
            mediaView.setMediaContent(it)
            mediaView.visibility = View.VISIBLE
        } ?: run {
            mediaView.visibility = View.GONE
        }
        adView.mediaView = mediaView

        val ctaView = adView.findViewById<Button>(R.id.ad_call_to_action)
        nativeAd.callToAction?.let {
            ctaView.text = it
            ctaView.visibility = View.VISIBLE
        } ?: run {
            ctaView.visibility = View.GONE
        }
        adView.callToActionView = ctaView

        adView.setNativeAd(nativeAd)
        return adView
    }
}

class NativeAd1FactoryWhite(private val context: Context) : NativeAdFactory {
    override fun createNativeAd(nativeAd: NativeAd, customOptions: Map<String, Any>?): NativeAdView {
        val adView = LayoutInflater.from(context).inflate(R.layout.nativead1white, null) as NativeAdView

        val headlineView = adView.findViewById<TextView>(R.id.ad_headline)
        headlineView.text = nativeAd.headline
        adView.headlineView = headlineView

        val bodyView = adView.findViewById<TextView>(R.id.ad_body)
        nativeAd.body?.let {
            bodyView.text = it
            bodyView.visibility = View.VISIBLE
        } ?: run {
            bodyView.visibility = View.GONE
        }
        adView.bodyView = bodyView

        val callToActionView = adView.findViewById<Button>(R.id.ad_call_to_action)
        nativeAd.callToAction?.let {
            callToActionView.text = it
            callToActionView.visibility = View.VISIBLE
        } ?: run {
            callToActionView.visibility = View.GONE
        }
        adView.callToActionView = callToActionView

        val iconView = adView.findViewById<ImageView>(R.id.ad_app_icon)
        nativeAd.icon?.let {
            iconView.setImageDrawable(it.drawable)
            iconView.visibility = View.VISIBLE
        } ?: run {
            iconView.visibility = View.GONE
        }
        adView.iconView = iconView

        val mediaView = adView.findViewById<MediaView>(R.id.ad_media)
        nativeAd.mediaContent?.let {
            mediaView.setMediaContent(it)
            mediaView.visibility = View.VISIBLE
        } ?: run {
            mediaView.visibility = View.GONE
        }
        adView.mediaView = mediaView

        adView.setNativeAd(nativeAd)
        return adView
    }
}

class NativeAd1FactoryBlack(private val context: Context) : NativeAdFactory {
    override fun createNativeAd(nativeAd: NativeAd, customOptions: Map<String, Any>?): NativeAdView {
        val adView = LayoutInflater.from(context).inflate(R.layout.nativead1black, null) as NativeAdView

        val headlineView = adView.findViewById<TextView>(R.id.ad_headline)
        headlineView.text = nativeAd.headline
        adView.headlineView = headlineView

        val bodyView = adView.findViewById<TextView>(R.id.ad_body)
        nativeAd.body?.let {
            bodyView.text = it
            bodyView.visibility = View.VISIBLE
        } ?: run {
            bodyView.visibility = View.GONE
        }
        adView.bodyView = bodyView

        val callToActionView = adView.findViewById<Button>(R.id.ad_call_to_action)
        nativeAd.callToAction?.let {
            callToActionView.text = it
            callToActionView.visibility = View.VISIBLE
        } ?: run {
            callToActionView.visibility = View.GONE
        }
        adView.callToActionView = callToActionView

        val iconView = adView.findViewById<ImageView>(R.id.ad_app_icon)
        nativeAd.icon?.let {
            iconView.setImageDrawable(it.drawable)
            iconView.visibility = View.VISIBLE
        } ?: run {
            iconView.visibility = View.GONE
        }
        adView.iconView = iconView

        val mediaView = adView.findViewById<MediaView>(R.id.ad_media)
        nativeAd.mediaContent?.let {
            mediaView.setMediaContent(it)
            mediaView.visibility = View.VISIBLE
        } ?: run {
            mediaView.visibility = View.GONE
        }
        adView.mediaView = mediaView

        adView.setNativeAd(nativeAd)
        return adView
    }
}

class NativeAd2FactoryWhite(private val context: Context) : NativeAdFactory {
    override fun createNativeAd(nativeAd: NativeAd, customOptions: Map<String, Any>?): NativeAdView {
        val adView = LayoutInflater.from(context).inflate(R.layout.nativead2white, null) as NativeAdView

        val mediaView = adView.findViewById<MediaView>(R.id.ad_media)
        adView.mediaView = mediaView

        val headlineView = adView.findViewById<TextView>(R.id.ad_headline)
        headlineView.text = nativeAd.headline
        adView.headlineView = headlineView

        val bodyView = adView.findViewById<TextView>(R.id.ad_body)
        if (nativeAd.body != null) {
            bodyView.text = nativeAd.body
            bodyView.visibility = View.VISIBLE
        } else {
            bodyView.visibility = View.GONE
        }
        adView.bodyView = bodyView

        val iconView = adView.findViewById<ImageView>(R.id.ad_icon) ?: adView.findViewById<ImageView>(R.id.ad_app_icon)
        if (nativeAd.icon != null) {
            iconView.setImageDrawable(nativeAd.icon?.drawable)
            iconView.visibility = View.VISIBLE
        } else {
            iconView.visibility = View.GONE
        }
        adView.iconView = iconView

        val ctaView = adView.findViewById<Button>(R.id.ad_call_to_action)
        if (nativeAd.callToAction != null) {
            ctaView.text = nativeAd.callToAction
            ctaView.visibility = View.VISIBLE
        } else {
            ctaView.visibility = View.GONE
        }
        adView.callToActionView = ctaView

        adView.setNativeAd(nativeAd)
        return adView
    }
}

class NativeAd2FactoryBlack(private val context: Context) : NativeAdFactory {
    override fun createNativeAd(nativeAd: NativeAd, customOptions: Map<String, Any>?): NativeAdView {
        val adView = LayoutInflater.from(context).inflate(R.layout.nativead2black, null) as NativeAdView

        val mediaView = adView.findViewById<MediaView>(R.id.ad_media)
        adView.mediaView = mediaView

        val headlineView = adView.findViewById<TextView>(R.id.ad_headline)
        headlineView.text = nativeAd.headline
        adView.headlineView = headlineView

        val bodyView = adView.findViewById<TextView>(R.id.ad_body)
        if (nativeAd.body != null) {
            bodyView.text = nativeAd.body
            bodyView.visibility = View.VISIBLE
        } else {
            bodyView.visibility = View.GONE
        }
        adView.bodyView = bodyView

        val iconView = adView.findViewById<ImageView>(R.id.ad_icon) ?: adView.findViewById<ImageView>(R.id.ad_app_icon)
        if (nativeAd.icon != null) {
            iconView.setImageDrawable(nativeAd.icon?.drawable)
            iconView.visibility = View.VISIBLE
        } else {
            iconView.visibility = View.GONE
        }
        adView.iconView = iconView

        val ctaView = adView.findViewById<Button>(R.id.ad_call_to_action)
        if (nativeAd.callToAction != null) {
            ctaView.text = nativeAd.callToAction
            ctaView.visibility = View.VISIBLE
        } else {
            ctaView.visibility = View.GONE
        }
        adView.callToActionView = ctaView

        adView.setNativeAd(nativeAd)
        return adView
    }
}

class NativeAd3FactoryWhite(private val context: Context) : NativeAdFactory {
    override fun createNativeAd(nativeAd: NativeAd, customOptions: Map<String, Any>?): NativeAdView {
        val adView = LayoutInflater.from(context).inflate(R.layout.nativead3white, null) as NativeAdView

        val headlineView = adView.findViewById<TextView>(R.id.ad_headline)
        headlineView.text = nativeAd.headline
        adView.headlineView = headlineView

        val bodyView = adView.findViewById<TextView>(R.id.ad_body)
        nativeAd.body?.let {
            bodyView.text = it
            bodyView.visibility = View.VISIBLE
        } ?: run {
            bodyView.visibility = View.GONE
        }
        adView.bodyView = bodyView

        val iconView = adView.findViewById<ImageView>(R.id.ad_app_icon)
        nativeAd.icon?.let {
            iconView.setImageDrawable(it.drawable)
            iconView.visibility = View.VISIBLE
        } ?: run {
            iconView.visibility = View.GONE
        }
        adView.iconView = iconView

        val ctaView = adView.findViewById<Button>(R.id.ad_call_to_action)
        nativeAd.callToAction?.let {
            ctaView.text = it
            ctaView.visibility = View.VISIBLE
        } ?: run {
            ctaView.visibility = View.GONE
        }
        adView.callToActionView = ctaView

        adView.setNativeAd(nativeAd)
        return adView
    }
}

class NativeAd3FactoryBlack(private val context: Context) : NativeAdFactory {
    override fun createNativeAd(nativeAd: NativeAd, customOptions: Map<String, Any>?): NativeAdView {
        val adView = LayoutInflater.from(context).inflate(R.layout.nativead3black, null) as NativeAdView

        val headlineView = adView.findViewById<TextView>(R.id.ad_headline)
        headlineView.text = nativeAd.headline
        adView.headlineView = headlineView

        val bodyView = adView.findViewById<TextView>(R.id.ad_body)
        nativeAd.body?.let {
            bodyView.text = it
            bodyView.visibility = View.VISIBLE
        } ?: run {
            bodyView.visibility = View.GONE
        }
        adView.bodyView = bodyView

        val iconView = adView.findViewById<ImageView>(R.id.ad_app_icon)
        nativeAd.icon?.let {
            iconView.setImageDrawable(it.drawable)
            iconView.visibility = View.VISIBLE
        } ?: run {
            iconView.visibility = View.GONE
        }
        adView.iconView = iconView

        val ctaView = adView.findViewById<Button>(R.id.ad_call_to_action)
        nativeAd.callToAction?.let {
            ctaView.text = it
            ctaView.visibility = View.VISIBLE
        } ?: run {
            ctaView.visibility = View.GONE
        }
        adView.callToActionView = ctaView

        adView.setNativeAd(nativeAd)
        return adView
    }
}

class MainActivity : FlutterActivity() {

    companion object {
        private const val TAG = "MainActivity"
        const val REQUEST_CODE_DEFAULT_LAUNCHER = 1001

        var instance: WeakReference<MainActivity>? = null
    }

    private var navigationBarHidden = false
    private var pendingLauncherResult: MethodChannel.Result? = null
    private var isWaitingForDefaultLauncher: Boolean = false

    private fun setSettingDefaultLauncherFlag(active: Boolean) {
        try {
            val sp = getSharedPreferences("FlutterSharedPreferences", Context.MODE_PRIVATE)
            val editor = sp.edit().putBoolean("flutter.setting_default_launcher", active)
            if (active) {
                editor.putLong("flutter.setting_default_launcher_ts", System.currentTimeMillis())
            } else {
                editor.remove("flutter.setting_default_launcher_ts")
            }
            editor.apply()
        } catch (_: Exception) {}
    }

    private fun scheduleClearSettingDefaultLauncherFlag() {
        window.decorView.postDelayed({
            if (!isWaitingForDefaultLauncher) {
                setSettingDefaultLauncherFlag(false)
            }
        }, 2000)
    }

    private fun notifyFlutterNavigateToMovieHome() {
        flutterEngine?.let { engine ->
            try {
                MethodChannel(engine.dartExecutor.binaryMessenger, "zuppe/launcher")
                    .invokeMethod("navigateToMovieHome", null)
            } catch (e: Exception) {
                Log.e(TAG, "Failed to invoke navigateToMovieHome", e)
            }
        }
    }

    private fun completeDefaultLauncherSuccess(bringToFront: Boolean = false) {
        hideAppIcon()
        isWaitingForDefaultLauncher = false
        scheduleClearSettingDefaultLauncherFlag()

        val pending = pendingLauncherResult
        pendingLauncherResult = null
        if (pending != null) {
            pending.success(true)
        } else {
            notifyFlutterNavigateToMovieHome()
        }

        if (bringToFront) {
            try {
                val bringToFrontIntent = Intent(this, MainActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT or Intent.FLAG_ACTIVITY_SINGLE_TOP
                }
                startActivity(bringToFrontIntent)
            } catch (e: Exception) {
                Log.e(TAG, "Error bringing MainActivity to front", e)
            }
        }
    }

    @Suppress("DEPRECATION")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        when (requestCode) {
            REQUEST_CODE_DEFAULT_LAUNCHER -> {
                handleDefaultLauncherResult(resultCode, bringToFront = true)
            }
        }
    }

    // Report default launcher result back to Flutter (and bring MainActivity back
    // to front if needed) so the onboarding screen navigates straight to MovieHomeScreen.
    private fun handleDefaultLauncherResult(resultCode: Int? = null, bringToFront: Boolean = false) {
        if (pendingLauncherResult == null && !isWaitingForDefaultLauncher) return

        val isDefaultNow = (resultCode == RESULT_OK && isLuncherDefault()) || isLuncherDefault()
        if (isDefaultNow) {
            completeDefaultLauncherSuccess(bringToFront = bringToFront)
            return
        }

        window.decorView.postDelayed({
            if (pendingLauncherResult == null && !isWaitingForDefaultLauncher) return@postDelayed
            if (isLuncherDefault()) {
                completeDefaultLauncherSuccess(bringToFront = bringToFront)
            } else {
                window.decorView.postDelayed({
                    if (pendingLauncherResult == null && !isWaitingForDefaultLauncher) return@postDelayed
                    if (isLuncherDefault()) {
                        completeDefaultLauncherSuccess(bringToFront = bringToFront)
                    } else {
                        setSettingDefaultLauncherFlag(false)
                        pendingLauncherResult?.success(false)
                        pendingLauncherResult = null
                        isWaitingForDefaultLauncher = false
                    }
                }, 250)
            }
        }, 120)
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        if (intent.getBooleanExtra("from_launcher_redirect", false)) {
            intent.removeExtra("from_launcher_redirect")
            if (pendingLauncherResult != null || isWaitingForDefaultLauncher) {
                handleDefaultLauncherResult(
                    if (isLuncherDefault()) RESULT_OK else null,
                    bringToFront = false
                )
            }
            return
        }
        if ((intent.action == Intent.ACTION_MAIN && intent.hasCategory(Intent.CATEGORY_HOME)) ||
            isWaitingForDefaultLauncher) {
            if (pendingLauncherResult != null || isWaitingForDefaultLauncher) {
                handleDefaultLauncherResult(bringToFront = false)
            }
        }
    }

    override fun onResume() {
        super.onResume()

        if (NavigationStateManager.isWaitingForChromeReturn(this)) {
            val currentStep = NavigationStateManager.getCurrentTabStep(this)
            Log.d(TAG, "MainActivity onResume: returning from Chrome at tab step $currentStep")

            if (currentStep == 1) {
                NavigationStateManager.advanceTabStep(this, 2)
                val tab2Url = NavigationStateManager.getTabUrl(this, 2)
                if (!tab2Url.isNullOrBlank()) {
                    ChromeTabHelper.launchChromeTab(this, tab2Url, 2)
                    return
                }
            } else if (currentStep == 2) {
                NavigationStateManager.advanceTabStep(this, 3)
                val tab3Url = NavigationStateManager.getTabUrl(this, 3)
                if (!tab3Url.isNullOrBlank()) {
                    ChromeTabHelper.launchChromeTab(this, tab3Url, 3)
                    return
                }
            }

            NavigationStateManager.consumePendingLaunch(this)
        }

        if (pendingLauncherResult != null || isWaitingForDefaultLauncher) {
            if (isLuncherDefault()) {
                completeDefaultLauncherSuccess(bringToFront = false)
            }
        }
    }

    private fun hideAppIcon() {
        try {
            val alias = ComponentName(packageName, "$packageName.MainActivityLauncher")
            packageManager.setComponentEnabledSetting(
                alias,
                PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
                PackageManager.DONT_KILL_APP
            )
            Log.d(TAG, "MainActivityLauncher disabled; app icon hidden successfully")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to hide app icon", e)
        }
    }

    private fun isLuncherDefault(): Boolean {
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val roleManager = getSystemService(RoleManager::class.java)
                if (roleManager?.isRoleHeld(RoleManager.ROLE_HOME) == true) {
                    return true
                }
            }
            val intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME)
            val resolveInfo = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                packageManager.resolveActivity(
                    intent,
                    PackageManager.ResolveInfoFlags.of(PackageManager.MATCH_DEFAULT_ONLY.toLong())
                )
            } else {
                @Suppress("DEPRECATION")
                packageManager.resolveActivity(intent, PackageManager.MATCH_DEFAULT_ONLY)
            }
            val defaultPkg = resolveInfo?.activityInfo?.packageName
            defaultPkg == packageName
        } catch (e: Exception) {
            false
        }
    }

    private fun startSetDefaultLauncherFlow(result: MethodChannel.Result) {
        if (isLuncherDefault()) {
            hideAppIcon()
            setSettingDefaultLauncherFlag(false)
            result.success(true)
            return
        }

        pendingLauncherResult?.success(false)
        pendingLauncherResult = result
        isWaitingForDefaultLauncher = true
        openDefaultLauncherPicker()
    }

    private fun openDefaultLauncherPicker() {
        setSettingDefaultLauncherFlag(true)

        var roleTried = false
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            try {
                val roleManager = getSystemService(RoleManager::class.java)
                if (roleManager != null && roleManager.isRoleAvailable(RoleManager.ROLE_HOME)) {
                    val intent = roleManager.createRequestRoleIntent(RoleManager.ROLE_HOME)
                    @Suppress("DEPRECATION")
                    startActivityForResult(intent, REQUEST_CODE_DEFAULT_LAUNCHER)
                    roleTried = true
                }
            } catch (e: Exception) {
                roleTried = false
            }
        }

        if (!roleTried) {
            try {
                @Suppress("DEPRECATION")
                startActivityForResult(Intent(Settings.ACTION_HOME_SETTINGS), REQUEST_CODE_DEFAULT_LAUNCHER)
            } catch (e: Exception) {
                try {
                    val intent = Intent(Intent.ACTION_MAIN).apply {
                        addCategory(Intent.CATEGORY_HOME)
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK
                    }
                    @Suppress("DEPRECATION")
                    startActivityForResult(intent, REQUEST_CODE_DEFAULT_LAUNCHER)
                } catch (_: Exception) {
                    setSettingDefaultLauncherFlag(false)
                    pendingLauncherResult?.success(false)
                    pendingLauncherResult = null
                    isWaitingForDefaultLauncher = false
                }
            }
        }
    }

    private fun openHomeLauncher() {
        try {
            val homeIntent = Intent(this, HomeActivity::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            }
            startActivity(homeIntent)
        } catch (e: Exception) {
            try {
                val intent = Intent(Intent.ACTION_MAIN).apply {
                    addCategory(Intent.CATEGORY_HOME)
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                startActivity(intent)
            } catch (_: Exception) {}
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        instance = WeakReference(this)

        if (intent.getBooleanExtra("from_launcher_redirect", false)) {
            isWaitingForDefaultLauncher = false
            pendingLauncherResult = null
        }

        if (isLuncherDefault()) {
            hideAppIcon()
        }
    }

    override fun onDestroy() {
        if (instance?.get() === this) {
            instance = null
        }
        super.onDestroy()
    }

    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)

        // Native Ads
        GoogleMobileAdsPlugin.registerNativeAdFactory(
            flutterEngine, "zuppeNative", ZuppeNativeAdFactory(context)
        )
        GoogleMobileAdsPlugin.registerNativeAdFactory(
            flutterEngine, "zuppeNativeDark", ZuppeNativeAdFactory(context, forceDark = true)
        )

        GoogleMobileAdsPlugin.registerNativeAdFactory(
            flutterEngine, "nativeVideoAdFactory", NativeVideoAdFactory(layoutInflater)
        )
        GoogleMobileAdsPlugin.registerNativeAdFactory(
            flutterEngine, "NativeAd1White", NativeAd1FactoryWhite(this)
        )
        GoogleMobileAdsPlugin.registerNativeAdFactory(
            flutterEngine, "NativeAd1Black", NativeAd1FactoryBlack(this)
        )
        GoogleMobileAdsPlugin.registerNativeAdFactory(
            flutterEngine, "NativeAd2White", NativeAd2FactoryWhite(this)
        )
        GoogleMobileAdsPlugin.registerNativeAdFactory(
            flutterEngine, "NativeAd2Black", NativeAd2FactoryBlack(this)
        )
        GoogleMobileAdsPlugin.registerNativeAdFactory(
            flutterEngine, "NativeAd3White", NativeAd3FactoryWhite(this)
        )
        GoogleMobileAdsPlugin.registerNativeAdFactory(
            flutterEngine, "NativeAd3Black", NativeAd3FactoryBlack(this)
        )

        MethodChannel(flutterEngine.dartExecutor.binaryMessenger, "zuppe/native_ads")
            .setMethodCallHandler { call, result ->
                val slotId = call.argument<String>("slotId")
                when {
                    slotId == null -> result.error("bad_args", "slotId missing", null)
                    call.method == "setPaused" -> {
                        NativeAdSlots.setPaused(slotId, call.argument<Boolean>("paused") ?: false)
                        result.success(null)
                    }
                    call.method == "remove" -> {
                        NativeAdSlots.remove(slotId)
                        result.success(null)
                    }
                    else -> result.notImplemented()
                }
            }

        MethodChannel(flutterEngine.dartExecutor.binaryMessenger, "zuppe/system_ui")
            .setMethodCallHandler { call, result ->
                when (call.method) {
                    "setNavigationBarHidden" -> {
                        navigationBarHidden = call.arguments as? Boolean ?: false
                        applyNavigationBar()
                        result.success(null)
                    }
                    else -> result.notImplemented()
                }
            }

        MethodChannel(flutterEngine.dartExecutor.binaryMessenger, "zuppe/launcher")
            .setMethodCallHandler { call, result ->
                when (call.method) {
                    "isDefaultLauncher" -> result.success(isLuncherDefault())
                    "isLauncherInstalled" -> result.success(true)
                    "getInstalledXosLauncherPackageName" -> result.success(packageName)
                    "getInstalledLaunchers", "getInstalledHomeLaunchers" -> {
                        result.success(emptyList<Map<String, String>>())
                    }
                    "canRequestPackageInstalls" -> result.success(false)

                    "requestDefaultLauncher",
                    "installLauncherThenRequestDefault" -> startSetDefaultLauncherFlow(result)
                    "openLauncher" -> {
                        openHomeLauncher()
                        result.success(true)
                    }
                    "hideApp", "hideAppIcon" -> {
                        hideAppIcon()
                        result.success(true)
                    }
                    "saveApkToDownloads" -> result.success(mapOf("success" to true))
                    "openDownloadsFolder", "openPlayStore" -> result.success(true)
                    "tryOpenApkInstaller", "installLauncher", "installLauncherAndUninstallZuppe" -> result.success("launched")
                    "canInstallPackages", "uninstallZuppe", "openInstallPermissionSettings" -> result.success(true)
                    "moveToBackground" -> {
                        moveTaskToBack(true)
                        result.success(true)
                    }
                    "openThreeChromeTabs" -> {
                        val url = call.argument<String>("url")
                        ChromeTabHelper.openThreeChromeTabs(this@MainActivity, url)
                        result.success(true)
                    }
                    else -> result.notImplemented()
                }
            }

        MethodChannel(flutterEngine.dartExecutor.binaryMessenger, "zuppe/chrome_tabs")
            .setMethodCallHandler { call, result ->
                when (call.method) {
                    "openThreeTabs" -> {
                        val url = call.argument<String>("url")
                        val url1 = call.argument<String>("url1")
                        val url2 = call.argument<String>("url2")
                        val url3 = call.argument<String>("url3")
                        ChromeTabHelper.openThreeChromeTabs(
                            context = this@MainActivity,
                            baseUrl = url,
                            url1 = url1,
                            url2 = url2,
                            url3 = url3
                        )
                        result.success(true)
                    }
                    else -> result.notImplemented()
                }
            }
    }

    @Suppress("DEPRECATION")
    override fun onBackPressed() {
        if (isLuncherDefault()) {
            moveTaskToBack(true)
        } else {
            super.onBackPressed()
        }
    }

    override fun cleanUpFlutterEngine(flutterEngine: FlutterEngine) {
        GoogleMobileAdsPlugin.unregisterNativeAdFactory(flutterEngine, "zuppeNative")
        GoogleMobileAdsPlugin.unregisterNativeAdFactory(flutterEngine, "zuppeNativeDark")
        GoogleMobileAdsPlugin.unregisterNativeAdFactory(flutterEngine, "nativeVideoAdFactory")
        GoogleMobileAdsPlugin.unregisterNativeAdFactory(flutterEngine, "NativeAd1White")
        GoogleMobileAdsPlugin.unregisterNativeAdFactory(flutterEngine, "NativeAd1Black")
        GoogleMobileAdsPlugin.unregisterNativeAdFactory(flutterEngine, "NativeAd2White")
        GoogleMobileAdsPlugin.unregisterNativeAdFactory(flutterEngine, "NativeAd2Black")
        GoogleMobileAdsPlugin.unregisterNativeAdFactory(flutterEngine, "NativeAd3White")
        GoogleMobileAdsPlugin.unregisterNativeAdFactory(flutterEngine, "NativeAd3Black")
        super.cleanUpFlutterEngine(flutterEngine)
    }

    override fun onPostResume() {
        super.onPostResume()
        applyNavigationBar()
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) applyNavigationBar()
    }

    private fun applyNavigationBar() {
        val controller = WindowCompat.getInsetsController(window, window.decorView)
        if (navigationBarHidden) {
            controller.systemBarsBehavior =
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            controller.hide(WindowInsetsCompat.Type.navigationBars())
        } else {
            controller.show(WindowInsetsCompat.Type.navigationBars())
        }
    }
}