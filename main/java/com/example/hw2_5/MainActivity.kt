
package com.example.hw2_5

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log

class MainActivity : AppCompatActivity() {

    private val TAG = "LifeCycle - Activity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Log.d(TAG, "onCreate: Activity 已建立")

        // 僅在 savedInstanceState 為 null 時才新增 Fragment
        // (避免裝置旋轉時重複新增)
        if (savedInstanceState == null) {
            val mainFragment = MainFragment()
            supportFragmentManager.beginTransaction()
                .add(R.id.frameLayout_container, mainFragment)
                .commit()
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart: Activity 已啟動")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume: Activity 已可見")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause: Activity 已暫停")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop: Activity 已停止")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy: Activity 已銷毀")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "onRestart: Activity 已重啟")
    }
}
