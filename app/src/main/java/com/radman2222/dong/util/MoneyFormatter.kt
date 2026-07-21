package com.radman2222.dong.util

import java.math.BigDecimal
import java.text.DecimalFormat

private val moneyFormatter = DecimalFormat("#,##0.##")

fun BigDecimal.formatMoney(): String =
    moneyFormatter.format(this)