package com.radman2222.dong.data.database

import androidx.room.TypeConverter
import com.radman2222.dong.domain.Currency
import java.math.BigDecimal
import java.time.LocalDate

class Converters {

    @TypeConverter
    fun fromLocalDate(date: LocalDate?): String? =
        date?.toString()

    @TypeConverter
    fun toLocalDate(value: String?): LocalDate? =
        value?.let(LocalDate::parse)

    @TypeConverter
    fun fromCurrency(currency: Currency): String =
        currency.name

    @TypeConverter
    fun toCurrency(value: String): Currency =
        Currency.valueOf(value)

    @TypeConverter
    fun fromBigDecimal(value: BigDecimal): String =
        value.toPlainString()

    @TypeConverter
    fun toBigDecimal(value: String): BigDecimal =
        BigDecimal(value)
}