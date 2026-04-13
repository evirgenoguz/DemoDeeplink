package com.evirgenoguz.demodeeplink

import android.content.Intent
import android.graphics.drawable.AnimatedVectorDrawable
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashActivity : AppCompatActivity() {

    private var isReady = false

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        splashScreen.setKeepOnScreenCondition { !isReady }
        splashScreen.setOnExitAnimationListener { view ->
            // Manually start the animated drawable so it plays on API < 31 as well
            val drawable = (view.iconView as? android.widget.ImageView)?.drawable
            when (drawable) {
                is AnimatedVectorDrawable -> drawable.start()
                is AnimatedVectorDrawableCompat -> drawable.start()
            }
            view.remove()
        }
        super.onCreate(savedInstanceState)

        val uri = intent.takeIf { it.action == Intent.ACTION_VIEW }?.data?.toString()

        lifecycleScope.launch {
            delay(1500)
            startActivity(
                Intent(this@SplashActivity, MainActivity::class.java)
                    .putExtra("deeplink_uri", uri)
            )
            isReady = true
            finish()
        }
    }
}
