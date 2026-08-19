package hu.somavik.darts.data

import android.content.Context
import hu.somavik.darts.R // Ne felejtsd el importálni az R osztályt!
import hu.somavik.darts.data.model.Checkout

object CheckoutLoader {
    private var checkoutMap = mapOf<Int, Checkout>()

    fun load(context: Context) {
        val map = mutableMapOf<Int, Checkout>()

        // Így nyitjuk meg a res/raw mappából:
        context.resources.openRawResource(R.raw.darts_checkout_table).bufferedReader().useLines { lines ->
            lines.drop(1).forEach { line ->
                val tokens = line.split(",")
                if (tokens.size >= 2) {
                    val score = tokens[0].trim().toIntOrNull()
                    if (score != null) {
                        val d1 = tokens.getOrNull(1)?.trim()
                        val d2 = tokens.getOrNull(2)?.trim()?.ifEmpty { null }
                        val d3 = tokens.getOrNull(3)?.trim()?.ifEmpty { null }

                        if (d1 != null && d1 != "Bogie") {
                            map[score] = Checkout(d1, d2, d3)
                        }
                    }
                }
            }
        }
        checkoutMap = map
    }

    fun getRecommendation(score: Int): Checkout? {
        return checkoutMap[score]
    }
}