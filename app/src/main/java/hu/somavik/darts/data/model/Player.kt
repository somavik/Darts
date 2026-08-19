package hu.somavik.darts.data.model

data class Player(
    val id: Long? = null,
    val name: String,
    val score: Int = 501,
    val legsWon: Int = 0,
    val dartsThrownInLeg: Int = 0
)
