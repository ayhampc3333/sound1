package com.example.vidoeview

import android.content.Context
import android.media.AudioManager
import android.media.MediaPlayer
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.MediaController
import kotlinx.android.synthetic.main.activity_main.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        var isMuted = false
        button.setOnClickListener {
            val audioManager = getSystemService(Context.AUDIO_SERVICE) as AudioManager
            if (!isMuted) {
                audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, 0, 0) // كتم الصوت
                button.text = "🔊 إلغاء الكتم"
                isMuted = true
            } else {
                val maxVolume = audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC)
                audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, maxVolume , 0) // إعادة الصوت
                button.text = "🔇 كتم الصوت"
                isMuted = false
            }
        }
        videoView.setVideoURI(Uri.parse("android.resource://" +packageName+ "/" +R.raw.qraan))
        var madil=MediaController(this)
videoView.setMediaController(madil)
        videoView.start()



    }
}