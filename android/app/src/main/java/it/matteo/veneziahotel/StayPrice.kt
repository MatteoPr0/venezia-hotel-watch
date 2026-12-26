package it.matteo.veneziahotel

import kotlin.math.abs
import kotlin.math.max
import kotlin.math.roundToInt

/*
 * I siti mostrano a volte il prezzo di tutto il soggiorno e a volte quello di una notte,
 * con lo stesso riquadro. Qui si decide quale dei due è; se non si capisce, niente prezzo:
 * meglio un alloggio in meno che un totale sbagliato.
 */

private fun near(a: Double, b: Double) = abs(a - b) <= max(3.0, b * 0.02)

/** Numeri in un testo italiano: "€ 1.473" → 1473 */
private fun amounts(text: String): List<Int> =
    Regex("\\d[\\d.]*").findAll(text).mapNotNull { it.value.replace(".", "").toIntOrNull() }.toList()

/**
 * Totale del soggiorno a partire dal prezzo mostrato, o null se non è chiaro.
 *
 * [shown] il prezzo nel riquadro; [around] le scritte attorno ("3 notti, 2 adulti", "a notte"…);
 * [perStay] il totale nei dati della pagina, se c'è: vale solo se torna con il prezzo mostrato.
 */
fun stayTotal(shown: Int?, around: String, perStay: Double?, nights: Int): Int? {
    if (shown == null || shown <= 0) return null
    if (nights <= 1) return shown
    if (perStay != null && perStay > 0) {
        if (near(shown.toDouble(), perStay)) return shown
        if (near(shown.toDouble() * nights, perStay)) return perStay.roundToInt()
    }
    val t = around.lowercase()
    // "notte" al singolare: il prezzo è di una notte sola. Se accanto c'è anche il totale, si usa quello
    if (Regex("\\bnotte\\b").containsMatchIn(t))
        return amounts(t).firstOrNull { near(it.toDouble(), shown.toDouble() * nights) } ?: (shown * nights)
    if (Regex("\\b$nights\\s+notti\\b").containsMatchIn(t)) return shown
    return null
}
