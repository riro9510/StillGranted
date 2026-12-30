package io.github.riro9510.stillgranted.core

import org.junit.Assert.assertEquals
import org.junit.Test

class ManufacturerTest {

    @Test
    fun `redmi se reconoce como Xiaomi`() =
        assertEquals(Manufacturer.XIAOMI, Manufacturer.from("Xiaomi", "Redmi"))

    @Test
    fun `no importan las mayusculas`() =
        assertEquals(Manufacturer.SAMSUNG, Manufacturer.from("SAMSUNG", "samsung"))

    @Test
    fun `si el fabricante no coincide usa la marca`() =
        assertEquals(Manufacturer.TRANSSION, Manufacturer.from("TECNO MOBILE LIMITED", "TECNO"))

    @Test
    fun `honor viejo con fabricante huawei queda como Huawei`() =
        assertEquals(Manufacturer.HUAWEI, Manufacturer.from("HUAWEI", "HONOR"))

    @Test
    fun `nulos dan UNKNOWN`() =
        assertEquals(Manufacturer.UNKNOWN, Manufacturer.from(null, null))
}