package com.shield.app.blocklist

data class Keyword(val pattern: String, val regex: Regex = Regex(pattern, RegexOption.IGNORE_CASE))
