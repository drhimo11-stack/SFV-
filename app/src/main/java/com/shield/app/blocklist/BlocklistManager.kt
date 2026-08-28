package com.shield.app.blocklist

import android.content.Context
import java.util.concurrent.CopyOnWriteArrayList

class BlocklistManager private constructor(private val context: Context) {
    private val repo = BlocklistRepository(context)
    @Volatile private var loaded = false
    private val blocks = CopyOnWriteArrayList<Keyword>()
    private val whites = CopyOnWriteArrayList<Keyword>()
    private val lock = Any()
    private fun ensureLoaded() {
        if (loaded) return
        synchronized(lock) {
            if (loaded) return
            val starter = context.resources.openRawResource(com.shield.app.R.raw.blocked_keywords).bufferedReader().useLines { it.filter { s -> s.isNotBlank() && !s.trim().startsWith("#") }.toList() }
            blocks.addAll(starter.map { Keyword(it.trim()) })
            loaded = true
        }
    }
    suspend fun refresh() { ensureLoaded(); blocks.clear(); whites.clear(); val items=repo.all(); val starter=context.resources.openRawResource(com.shield.app.R.raw.blocked_keywords).bufferedReader().useLines{it.filter{!it.trim().startsWith("#")&&it.isNotBlank()}.toList()}; blocks.addAll(starter.map{Keyword(it.trim())}); items.filter{!it.whitelist}.forEach{runCatching{blocks.add(Keyword(it.pattern))}}; items.filter{it.whitelist}.forEach{runCatching{whites.add(Keyword(it.pattern))}} }
    fun match(text: String): String? { ensureLoaded(); if (whites.any { it.regex.containsMatchIn(text) }) return null; return blocks.firstOrNull { it.regex.containsMatchIn(text) }?.regex?.find(text)?.value }
    fun repository()=repo
    companion object { @Volatile private var instance: BlocklistManager? = null; fun get(c: Context): BlocklistManager = instance ?: synchronized(this) { instance ?: BlocklistManager(c.applicationContext).also { instance = it } } }
}
