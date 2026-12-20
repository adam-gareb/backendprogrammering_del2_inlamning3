package se.yrgo.theater.control

import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.PostMapping
import se.yrgo.theater.CheckAvailabilityBackingBean
import se.yrgo.theater.data.SeatRepository
import se.yrgo.theater.service.TheaterService
import se.yrgo.theater.services.BookingService

@Controller
class MainController(
    private val theaterService: TheaterService,
    private val bookingService: BookingService,
    private val seatRepository: SeatRepository
) {

    @GetMapping("/helloworld")
    fun helloWorld(model: Model): String {
        model.addAttribute("message", "Hello from Kotlin!")
        return "helloworld"
    }

    //homePage i uppgiften
    @GetMapping("/")
    fun startPage(model: Model): String {
        model.addAttribute("bean", CheckAvailabilityBackingBean())
        return "seatBooking"
    }

    // Innan JPA
//    @PostMapping("/checkAvailability")
//    fun checkAvailability(
//        @ModelAttribute("bean") bean: CheckAvailabilityBackingBean,
//        model: Model
//    ): String {
//        val seat = theaterService.find(bean.selectedSeatNum, bean.selectedSeatRow)
//
//        bean.result = if (seat != null) {
//            "Seat ${seat.seatRow}${seat.seatNum} is available (${seat.description}, $${seat.price})"
//        } else {
//            "Seat ${bean.selectedSeatRow}${bean.selectedSeatNum} does not exist"
//        }
//
//        return "seatBooking"
//    }

    @PostMapping("/checkAvailability")
    fun checkAvailability(
        @ModelAttribute("bean") bean: CheckAvailabilityBackingBean,
        model: Model
    ): String {
        val seat = theaterService.find(bean.selectedSeatNum, bean.selectedSeatRow)

        bean.result = when {
            seat == null ->
                "Seat ${bean.selectedSeatRow}${bean.selectedSeatNum} does not exist"
            bookingService.isSeatFree(seat) ->
                "Seat ${seat.seatRow}${seat.seatNum} is available (${seat.description}, $${seat.price})"
            else ->
                "Seat ${seat.seatRow}${seat.seatNum} is booked"
        }

        model.addAttribute("bean", bean)
        return "seatBooking"
    }

    @GetMapping("/bootstrap")
    fun createInitialData(model: Model): String {
        seatRepository.saveAll(theaterService.seats)
        return startPage(model)
    }
}