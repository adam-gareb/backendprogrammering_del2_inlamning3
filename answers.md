### **Del 1**



1. **MainController och Spring MVC**



MainController är så kallade controllern i programmet, vilket ansvarar för att hämta och skicka värden av attribut. Den använder sig av @GetMapping och @PostMapping för att hantera förfrågningar.

Den samverkar med modellen Model och CheckAvailabilityBackingBean. Tar vi getmappingen med funktionsnamnet startPage, så ser den till att skapa ett objekt av CheckAvailabilityBackingBean, och skickar sedan till modellen med attributnamnet "bean". Sedan så kan thymeleaf komma åt objektets egenskaper och använda dem i html sidan seatBooking.html, och visa vilka stolsnummer och rader man kan välja mellan.

Thymeleaf har alltså som jobb att presentera den informationen som den har fått från modellen. I detta fall visar den ett formulär där användaren kan välja en stolsrad och en stolsnummer. När man sedan skickar formuläret så skickas den till MainController via en POST-förfrågan.

Maincontroller använder sig också av TheaterService, som har en lista över vilka platser som existerar i teatern, visar information om platserna som namn, rad, pris samt en find() metod för att hitta en angiven plats. 

Kollar vi på postmappingen checkAvailability så använder den sig av TheaterService. Då har checkAvailability som jobb att kolla ifall det finns en ledig plats där man har angett. Om den hittar en ledig plats så skapas ett meddelande som man kan se i seatBooking.html, som visar att platsen är tillgänglig. Om platsen inte är tillgänglig så får man istället ett meddelande om att platsen inte finns.

BookingService är skapad med en metod för att kolla ifall en angiven plats är ledig eller inte, men än så länge används den inte i controllern.





**2. Kotlin jämfört med Java**



En bra fördel med kotlin är att det är mycket enklare syntax och att det inte blir jättemycket kod. Det gör det mer lättläst också.

Exempel:



class Seat(

&#x20;   val row: Char,

&#x20;   val num: Int,

&#x20;   val price: Double,

&#x20;   val description: String

) 



Här i klassen Seat så lägger jag in mina fält direkt in i klassens konstruktor. Det behövs heller inte skapas några getters, setters, equals eller toString, för detta skapar kotlin automatiskt. 

Detta jämfört med java är mycket mindre kod.



Kotlin har ett inbyggd skydd mot null värden. Genom att skriva 'Seat?' med ett frågetecken så kan programmet veta att detta kan antingen innehålla ett Seat objekt, eller så kan det vara null.

I min funktion 'fun find(num: Int, row: Char): Seat?' i TheaterService så använder jag mig av Seat?, så att ifall den hittar en Seat så returnerar den det, men ifall den inte hittar en så får man null tillbaka.



Sedan så gör kotlin det lätt att använda constructor injection genom att deklarera beroenden direkt i klassens konstruktor.

Exempel:



class MainController(

&#x20;   private val theaterService: TheaterService,

&#x20;   private val bookingService: BookingService

)



Här i min MainController klass då deklarerar jag TheaterService och BookingService direkt i konstruktorn. Efter det så kan jag använda mig av theaterService och bookingService metoder för min endpoint.





**3. Förbättra find()-funktionen**



dsjk

