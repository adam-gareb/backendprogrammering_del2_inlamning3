package se.yrgo.theater.control

import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.PostMapping
import se.yrgo.theater.CheckAvailabilityBackingBean
import se.yrgo.theater.service.TheaterService
import se.yrgo.theater.services.BookingService

@Controller
class MainController(
    private val theaterService: TheaterService,
    private val bookingService: BookingService
) {

    @GetMapping("/helloworld")
    fun helloWorld(model: Model): String {
        model.addAttribute("message", "Hello from Kotlin!")
        return "helloworld"
    }

    @GetMapping("/")
    fun startPage(model: Model): String {
        model.addAttribute("bean", CheckAvailabilityBackingBean())
        return "seatBooking"
    }

    @PostMapping("/checkAvailability")
    fun checkAvailability(
        @ModelAttribute("bean") bean: CheckAvailabilityBackingBean,
        model: Model
    ): String {
        val seat = theaterService.find(bean.selectedSeatNum, bean.selectedSeatRow)

        bean.result = if (seat != null) {
            "Seat ${seat.row}${seat.num} is available (${seat.description}, $${seat.price})"
        } else {
            "Seat ${bean.selectedSeatRow}${bean.selectedSeatNum} does not exist"
        }

        return "seatBooking"
    }
}