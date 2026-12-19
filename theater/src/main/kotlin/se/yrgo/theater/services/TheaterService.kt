package se.yrgo.theater.service

import org.springframework.stereotype.Service
import se.yrgo.theater.domain.Seat

@Service
class TheaterService {

    private val hiddenSeats = mutableListOf<Seat>()

    //Innan JPA
//    init {
//        for (row in 'A'..'O') {
//            for (num in 1..36) {
//                hiddenSeats.add(Seat(row, num, getPrice(row, num), getDescription(row, num)))
//            }
//        }
//    }

    init {
        for (row in 'A'..'O') {
            for (num in 1..36) {
                hiddenSeats.add(
                    Seat(
                        seatRow = row,
                        num = num,
                        price = getPrice(row, num),
                        description = getDescription(row, num)
                    )
                )
            }
        }
    }

    val seats: List<Seat>
        get() = hiddenSeats.toList()

    private fun getPrice(row: Char, num: Int): Double {
        return when {
            row >= 'N' -> 14.50
            num <= 3 || num >= 34 -> 16.50
            row == 'A' -> 21.0
            else -> 18.0
        }
    }

    private fun getDescription(row: Char, num: Int): String {
        return when {
            row == 'O' -> "Back Row"
            row == 'N' -> "Cheaper Seat"
            num <= 3 || num >= 34 -> "Restricted View"
            row <= 'B' -> "Best View"
            else -> "Standard Seat"
        }
    }

    fun find(num: Int, row: Char): Seat? {
        return hiddenSeats.find { it.num == num && it.seatRow == row }
    }
}