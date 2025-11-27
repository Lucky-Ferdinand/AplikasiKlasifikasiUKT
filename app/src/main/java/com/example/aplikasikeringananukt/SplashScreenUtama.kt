package com.example.aplikasikeringananukt

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.view.View
import com.bumptech.glide.Glide
class SplashScreenUtama : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash_screen_utama)
        Glide.with(this).load("https://storage.googleapis.com/tagjs-prod.appspot.com/v1/Z57VRPiPxP/xwh904xs_expires_30_days.png").into(findViewById(R.id.rfn2krzkmtwe))
        Glide.with(this).load("https://storage.googleapis.com/tagjs-prod.appspot.com/v1/Z57VRPiPxP/lbqrp719_expires_30_days.png").into(findViewById(R.id.rxoznlv5381o))
        Glide.with(this).load("https://storage.googleapis.com/tagjs-prod.appspot.com/v1/Z57VRPiPxP/5wou7bfi_expires_30_days.png").into(findViewById(R.id.rc5wq2kfny6j))
        Glide.with(this).load("https://storage.googleapis.com/tagjs-prod.appspot.com/v1/Z57VRPiPxP/fd8mdc2g_expires_30_days.png").into(findViewById(R.id.ryeuyjclglx))
        Glide.with(this).load("https://storage.googleapis.com/tagjs-prod.appspot.com/v1/Z57VRPiPxP/hzf3rzpe_expires_30_days.png").into(findViewById(R.id.rwjjnxpu74mb))
        Glide.with(this).load("https://storage.googleapis.com/tagjs-prod.appspot.com/v1/Z57VRPiPxP/pm0u8ukh_expires_30_days.png").into(findViewById(R.id.r8q4ytiz6mkc))
    }
}