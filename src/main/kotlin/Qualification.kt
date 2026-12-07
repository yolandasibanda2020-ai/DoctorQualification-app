package model

data class Qualification(
    val id: Int,
    var level: String,
    var specialism: String,
    var cost: Double,
    val doctorId: Int
)