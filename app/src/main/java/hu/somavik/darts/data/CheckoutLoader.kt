package hu.somavik.darts.data

import android.content.Context
import hu.somavik.darts.R
import hu.somavik.darts.data.model.Checkout

object CheckoutLoader {
    private var checkoutMap = mapOf<Int, Checkout>()

    fun load(context: Context) {
        checkoutMap = context.resources.openRawResource(R.raw.darts_checkout_table).bufferedReader().useLines { lines ->
            lines.drop(1).mapNotNull { line ->
                val tokens = line.split(",")
                val score = tokens.firstOrNull()?.trim()?.toIntOrNull() ?: return@mapNotNull null
                val d1 = tokens.getOrNull(1)?.trim()?.takeIf { it.isNotBlank() && it != "Bogie" } ?: return@mapNotNull null
                val d2 = tokens.getOrNull(2)?.trim()?.takeIf { it.isNotBlank() }
                val d3 = tokens.getOrNull(3)?.trim()?.takeIf { it.isNotBlank() }

                score to Checkout(d1, d2, d3)
            }.toMap()
        }
    }

    fun getRecommendation(score: Int): Checkout? = checkoutMap[score]
}
