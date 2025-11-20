
package com.example.hw2_5

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment

class MainFragment : Fragment() {

    private val TAG = "LifeCycle - Fragment"

    override fun onAttach(context: Context) {
        super.onAttach(context)
        Log.d(TAG, "onAttach: Fragment 已附加到 Activity")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate: Fragment 已建立")
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        Log.d(TAG, "onCreateView: Fragment 正在建立視圖")
        // 載入 fragment_main.xml 布局
        return inflater.inflate(R.layout.activity_main2, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d(TAG, "onViewCreated: Fragment 視圖已建立")
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart: Fragment 已啟動")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume: Fragment 已可見")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause: Fragment 已暫停")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop: Fragment 已停止")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d(TAG, "onDestroyView: Fragment 視圖已銷毀")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy: Fragment 已銷毀")
    }

    override fun onDetach() {
        super.onDetach()
        Log.d(TAG, "onDetach: Fragment 已分離")
    }
}
