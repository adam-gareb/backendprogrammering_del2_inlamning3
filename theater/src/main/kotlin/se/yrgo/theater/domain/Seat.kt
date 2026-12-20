package se.yrgo.theater.domain

import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType

@Entity
class Seat(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    val seatRow: Char,
    val seatNum: Int,
    val price: Double,
    val description: String
) {

}