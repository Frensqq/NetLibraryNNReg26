package com.example.netlibrary.network

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities

class AndroidNetworkMonitor(private  val context: Context): NetworkMonitor {
    override fun IsConnected(): Boolean {
     val connectivityManager = context.getSystemService(Context.NETWORK_STATS_SERVICE) as ConnectivityManager
     val network = connectivityManager.activeNetwork?:return false
     val capabilities = connectivityManager.getNetworkCapabilities(network)?:return false
     return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }
}