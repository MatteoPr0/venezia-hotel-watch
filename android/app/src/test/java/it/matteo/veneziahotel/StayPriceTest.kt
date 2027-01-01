package it.matteo.veneziahotel

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class StayPriceTest {
    @Test fun totaleDelSoggiorno() =
        assertEquals(1473, stayTotal(1473, "3 notti, 2 adulti € 1.473 Include tasse e costi", null, 3))

    @Test fun prezzoANotteDiventaTotale() =
        assertEquals(1473, stayTotal(491, "€ 491 a notte Include tasse e costi", null, 3))

    @Test fun prezzoANotteConTotaleAccanto() =
        assertEquals(1475, stayTotal(491, "€ 491 a notte € 1.475 in totale", null, 3))

    @Test fun notteVinceSuTreNotti() =
        assertEquals(1473, stayTotal(491, "3 notti, 2 adulti Prezzo per notte € 491", null, 3))

    @Test fun datiDellaPagina() {
        assertEquals(1474, stayTotal(491, "€ 491", 1474.2, 3))
        assertEquals(1474, stayTotal(1474, "€ 1.474", 1474.2, 3))
        // anche contro una scritta fuorviante
        assertEquals(1474, stayTotal(491, "3 notti, 2 adulti € 491", 1474.2, 3))
    }

    @Test fun datiCheNonTornanoSiIgnorano() {
        assertNull(stayTotal(491, "€ 491", 9000.0, 3))
        assertEquals(1473, stayTotal(1473, "3 notti, 2 adulti", 9000.0, 3))
    }

    @Test fun seNonSiCapisceNientePrezzo() {
        assertNull(stayTotal(491, "€ 491 Include tasse e costi", null, 3))
        assertNull(stayTotal(491, "7 notti € 491", null, 3))
        assertNull(stayTotal(null, "3 notti", null, 3))
    }

    @Test fun unaNotteSola() = assertEquals(491, stayTotal(491, "", null, 1))
}
