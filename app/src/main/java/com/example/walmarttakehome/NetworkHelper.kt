package com.example.walmarttakehome

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import okhttp3.*
import java.io.IOException

object NetworkHelper {
    private val client = OkHttpClient()

    fun fetchCountries(callback: (List<Country>?, Exception?) -> Unit) {
        val request = Request.Builder()
            .url("https://gist.githubusercontent.com/peymano-wmt/32dcb892b06648910ddd40406e37fdab/raw/db25946fd77c5873b0303b858e861ce724e0dcd0/countries.json")
            .build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                callback(null, e)
            }

            override fun onResponse(call: Call, response: Response) {
                response.body?.string()?.let { json ->
                    try {
                        val gson = Gson()
                        val type = object : TypeToken<List<Country>>() {}.type
                        val countries: List<Country> = gson.fromJson(json, type)
                        callback(countries, null)
                    } catch (ex: Exception) {
                        callback(null, ex)
                    }
                } ?: callback(null, IOException("Empty response"))
            }
        })
    }
}