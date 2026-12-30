package io.github.riro9510.stillgranted.core

import android.os.Build
enum class Manufacturer {
    XIAOMI,
    OPPO,
    SAMSUNG,
    VIVO,
    HUAWEI,
    HONOR,
    TRANSSION,
    MOTOROLA,
    GOOGLE,
    UNKNOWN;

    companion object {

        private val aliasMap: Map<String, Manufacturer> = mapOf(
            // Xiaomi
            "xiaomi" to XIAOMI,
            "redmi"  to XIAOMI,
            "poco"   to XIAOMI,

            // Oppo group
            "oppo"    to OPPO,
            "realme"  to OPPO,
            "oneplus" to OPPO,

            // Samsung
            "samsung" to SAMSUNG,

            // Vivo
            "vivo" to VIVO,
            "iqoo" to VIVO,

            // Huawei
            "huawei" to HUAWEI,

            // Honor
            "honor" to HONOR,

            // Transsion
            "tecno"   to TRANSSION,
            "infinix" to TRANSSION,
            "itel"    to TRANSSION,

            // Motorola
            "motorola" to MOTOROLA,

            // Google
            "google" to GOOGLE
        )
        fun from(manufacturer: String?, brand: String?): Manufacturer {
            val m = manufacturer?.trim()?.lowercase().orEmpty()
            val b = brand?.trim()?.lowercase().orEmpty()

            return aliasMap[m]
                ?: aliasMap[b]
                ?: UNKNOWN
        }
        fun current(): Manufacturer = from(Build.MANUFACTURER, Build.BRAND)
    }
}