### **Del 1**



1. **MainController och Spring MVC**



MainController är så kallade controllern i programmet, vilket ansvarar för att hämta och skicka värden av attribut. Den använder sig av @GetMapping och @PostMapping för att hantera förfrågningar.

Den samverkar med modellen Model och CheckAvailabilityBackingBean. Tar vi getmappingen med funktionsnamnet startPage, så ser den till att skapa ett objekt av CheckAvailabilityBackingBean, och skickar sedan till modellen med attributnamnet "bean". Sedan så kan thymeleaf komma åt objektets egenskaper och använda dem i html sidan seatBooking.html, och visa vilka stolsnummer och rader man kan välja mellan.

Thymeleaf har alltså som jobb att presentera den informationen som den har fått från modellen. I detta fall visar den ett formulär där användaren kan välja en stolsrad och en stolsnummer. När man sedan skickar formuläret så skickas den till MainController via en POST-förfrågan.

Maincontroller använder sig också av TheaterService, som har en lista över vilka platser som existerar i teatern, visar information om platserna som namn, rad, pris samt en find() metod för att hitta en angiven plats. 

Kollar vi på postmappingen checkAvailability så använder den sig av TheaterService och BookingService. Då har checkAvailability som jobb att först hitta platsen med hjälp av TheaterService funktion find(). Sedan kollar BookingService metod isSeatFree() ifall det finns en ledig plats där man har angett.

Om den hittar en ledig plats så skapas ett meddelande som man kan se i seatBooking.html, som visar att platsen är tillgänglig. Om platsen inte är tillgänglig så får man ett meddelande om att platsen inte finns. Och är platsen bokad så får man ett meddelande om att platsen är bokad.





**2. Kotlin jämfört med Java**



En bra fördel med kotlin är att det är mycket enklare syntax och att det inte blir jättemycket kod. Det gör det mer lättläst också.

Exempel:



```

class Seat(

&#x20;   val row: Char,

&#x20;   val num: Int,

&#x20;   val price: Double,

&#x20;   val description: String

)

```



En annan fördel med Kotlin är att getters och setters hanteras automatiskt utifrån hur man deklarerar sina egenskaper. Om man använder en data class genereras även metoder som equals(), hashCode() och toString() automatiskt. Detta gör att man slipper skriva mycket av den kod som annars hade behövts i Java.



Kotlin har ett inbyggd skydd mot null värden. Genom att skriva 'Seat?' med ett frågetecken så kan programmet veta att detta kan antingen innehålla ett Seat objekt, eller så kan det vara null.

I min funktion 'fun find(num: Int, row: Char): Seat?' i TheaterService så använder jag mig av Seat?, så att ifall den hittar en Seat så returnerar den det, men ifall den inte hittar en så får man null tillbaka.



Sedan så gör kotlin det lätt att använda constructor injection genom att deklarera beroenden direkt i klassens konstruktor.

Exempel:



```

class MainController(

&#x20;   private val theaterService: TheaterService,

&#x20;   private val bookingService: BookingService

)

```



Här i min MainController klass då deklarerar jag TheaterService och BookingService direkt i konstruktorn. Efter det så kan jag använda mig av theaterService och bookingService metoder för mina endpoints.





**3. Förbättra find()-funktionen**



a. Problemet som kan uppstå när den efterfrågade platsen inte finns är att den inte kan hantera null. Den hade då istället kastat en exception. Lägger man däremot till 'Seat?' som typ, så hade den kunnat hantera null-värden.



b.

```

fun find(num: Int, row: Char): Seat? {

&#x20;       return hiddenSeats.find { it.num == num \&\& it.seatRow == row }

&#x20;   }

``` 



c. Det är framförallt MainControllern som påverkas, när den använder sig av 'theaterService.find()'.



```

val seat = theaterService.find(bean.selectedSeatNum, bean.selectedSeatRow)



bean.result = if (seat != null) {

&#x20;   "Seat ${seat.seatRow}${seat.num} is available (${seat.description}, $${seat.price})"

} else {

&#x20;   "Seat ${bean.selectedSeatRow}${bean.selectedSeatNum} does not exist"

}

```





### **Del 2**



1. **Seat och SeatRepository**



Entityn Seat är det som ska representera en plats i teatern. Den har egenskap seatRow, seatNum, price och description, som då visar vilken rad och nummer platsen ligger på, vilket pris den platsen har samt en beskrivning om platsen. 

Med tanke på att det är en Entity så sparas den i databasen som en tabell. Det finns också värdet id med annoteringen @id, som gör det till primärnyckeln.



SeatRepository, som ärver från JpaRepository, används för att kunna kommunicera med databasen, och innehåller färdiga metoder som save(), saveAll(), findAll() och deleteById(). En av de som används är saveAll(), och det är för att spara värdena av Seat och koppla det till databasen.



När applikationen startas så använder Hibernate sig av informationen från Seat entiteten för att skapa eller uppdatera tabellen Seat, och när den ska hämta eller spara en sittplats använder den sig av SeatRepository.





**2. Nullsäkerhet i Kotlin och JPA**



```

val seatRow: Char

```

I Kotlin så är variabler som standard non-nullable, dvs att man inte kan ange värdet null till en variabel. Ifall man deklarerar en variabel som jag visat ovan så kan man inte ange null utan att få ett kompileringsfel.



```
val seatRow: Char?

```

Gör man så att man istället lägger till ett frågetecken efter att ha angett typen på variabeln, så får den antingen innehålla ett Char värde, eller så kan den också innehålla null. Det är så man hanterar värden som eventuellt kan vara null.



```

@Id @GeneratedValue(strategy = GenerationType.IDENTITY)

val id: Long? = null

```

Om vi tar ett exempel med id, så är detta ett fält som bör vara nullable. Det är för att när man skapar ett Seat objekt utanför databasen så börjar vi med att Seat inte har något id alls, alltså att den är null. Det är först när vi sparar objektet med hjälp av SeatRepository.save() eller saveAll() som Hibernate och databasen hanterar genereringen av ett unikt ID."





**3. Skapa initial data**



Funktionen createInitialData() är till för att fylla databasen med teaterns sittplatser (Seat).



Information om platserna kommer från listan 'seats' i TheaterService, som hämtar från en annan lista 'seatList'.



seatRepository.saveAll() ser då till att ta listan 'theaterService.seats'. När SeatRepository får listan av objekten av Seat, så ser hibernate till att översätta objekten till SQL-kommandon, som kan köras mot databasen, och spara den i en tabell.



I min kod så har jag kallat en endpoint 'startPage', som ska enligt uppgiften representera endpointen 'homePage'.

Vad som då händer när startPage funktionen anropas är att ett nytt CheckAvailabilityBackingBean objekt skapas. Objektet läggs till i Spring MVCs Model, och returnerar "seatBooking", vilket visar HTML sidan seatBooking.html, som då är startsidan då den är mappad till "/".





**4. Hämta platser från databasen**



Såhär kan en metod se ut i SeatRepository för att hämta alla platser för en viss rad:

```

fun findBySeatRow(seatRow: Char): List<Seat>

```



Så om vi då vill få alla platserna från rad A kan vi göra såhär i MainController:


```
val seats = seatRepository.findBySeatRow('A')

```



Spring Data JPA kommer tolka utifrån metodens namn för att förstå vilken databasfråga som ska skapas och köras. I funktionsexemplet ovan så använder vi oss av nyckelord såsom 'findBy' och 'SeatRow', där findBy talar om för den att vi vill hämta information från databasen, och SeatRow anger egenskapen 'seatRow' av Seat entiteten som vi vill få ut värdet av.





**5. Vanlig klass eller data class?**



En vanlig kotlin klass är oftast bättre för JPA eftersom Hibernate behöver kunna kontrollera objektets livscykel och hantera deras identitet. Med en vanlig klass kan kotlin och hibernate kontrollera detta fritt. 

Med en data class så får klassen automatiskt funktioner genererade, som equals() och hashCode(), som inte riktigt är anpassade för JPA:s sätt att arbeta, och kan därmed skapa problem med hur entiteter identifieras ifall egenskaper eventuellt förändras. Eller metoden copy() i data class kan råka skapa flera instanser, som har samma databas ID osv. 



Därför är en vanlig kotlin klass ett säkrare val för JPA entiteter.





**6. Databasgenererade ID:n**



@Id är vad som gör att fältet id blir till primärnyckeln. @GeneratedValue ser till så att ID:t genereras automatiskt när en ny Seat sparas i databasen.



ID:t får sitt värde när den har sparats i databasen, alltså INTE när den instansieras i koden. Som exempelvis när vi kör:


```

seatRepository.save(seat)

```



Genom att använda Long? kan ID-fältet vara null från början och sedan få ett värde när databasen genererar ett ID.

