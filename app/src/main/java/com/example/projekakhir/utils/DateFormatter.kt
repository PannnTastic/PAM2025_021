package com.example.projekakhir.utils

import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object DateFormatter {

    private val inputFormats = listOf(
        SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US),
        SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US),
        SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX", Locale.US),
        SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US),
        SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US),
        SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US),
        SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX", Locale.US),
        SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US),
        SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US)
    )

    /**
     * Format date string to Indonesian locale with date and time
     * Output: "20 Des 2025, 18:00"
     */
    fun formatDateTime(dateString: String?): String {
        if (dateString.isNullOrBlank()) return "-"
        return parseAndFormat(dateString, "dd MMM yyyy, HH:mm")
    }

    /**
     * Format date string to Indonesian locale with date only
     * Output: "20 Des 2025"
     */
    fun formatDate(dateString: String?): String {
        if (dateString.isNullOrBlank()) return "-"
        return parseAndFormat(dateString, "dd MMM yyyy")
    }

    /**
     * Format date string to Indonesian locale with full date and time
     * Output: "Sabtu, 20 Desember 2025 18:00"
     */
    fun formatFullDateTime(dateString: String?): String {
        if (dateString.isNullOrBlank()) return "-"
        return parseAndFormat(dateString, "EEEE, dd MMMM yyyy HH:mm")
    }

    /**
     * Format date string to short format
     * Output: "20/12/2025"
     */
    fun formatShortDate(dateString: String?): String {
        if (dateString.isNullOrBlank()) return "-"
        return parseAndFormat(dateString, "dd/MM/yyyy")
    }

    /**
     * Format date string for display in card/list items
     * Output: "20 Des 2025, 18:00 WIB"
     */
    fun formatForDisplay(dateString: String?): String {
        if (dateString.isNullOrBlank()) return "-"
        return parseAndFormat(dateString, "dd MMM yyyy, HH:mm") + " WIB"
    }

    /**
     * Format date string for transaction list
     * Output: "20 Des 2025"
     */
    fun formatTransactionDate(dateString: String?): String {
        if (dateString.isNullOrBlank()) return "-"
        return parseAndFormat(dateString, "dd MMM yyyy")
    }

    private fun parseAndFormat(dateString: String, outputPattern: String): String {
        val outputFormat = SimpleDateFormat(outputPattern, Locale("id", "ID"))

        var parsedDate: Date? = null
        for (format in inputFormats) {
            try {
                format.isLenient = false
                parsedDate = format.parse(dateString)
                if (parsedDate != null) break
            } catch (e: Exception) {
                continue
            }
        }

        return parsedDate?.let { outputFormat.format(it) } ?: dateString
    }
}

object CurrencyFormatter {

    /**
     * Format number to Indonesian Rupiah
     * Output: "Rp 150.000"
     */
    fun formatRupiah(amount: Int?): String {
        if (amount == null) return "Rp 0"
        val format = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
        return format.format(amount).replace(",00", "")
    }

    /**
     * Format number to Indonesian Rupiah with full format
     * Output: "Rp 150.000,00"
     */
    fun formatRupiahFull(amount: Int?): String {
        if (amount == null) return "Rp 0,00"
        val format = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
        return format.format(amount)
    }

    /**
     * Format number to Indonesian Rupiah without currency symbol
     * Output: "150.000"
     */
    fun formatNumber(amount: Int?): String {
        if (amount == null) return "0"
        val format = NumberFormat.getNumberInstance(Locale("id", "ID"))
        return format.format(amount)
    }
}

