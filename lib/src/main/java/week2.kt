

fun main() {
    //opgave 1
    val emp1 = Employee("Mads", "Hansen", 20000.0)
    val emp2 = Employee("Sara", "Jensen", 25000.0)


    println("${emp1.firstName} year income is ${emp1.monthSalary * 12}")
    println("${emp2.firstName} year income is ${emp2.monthSalary * 12}")


    emp1.monthSalary *= 1.10
    emp2.monthSalary *= 1.10

    println("after raise:")
    println("${emp1.firstName} new year income is ${emp1.monthSalary * 12}")
    println("${emp2.firstName} new year income is ${emp2.monthSalary * 12}")

    //opgave 2
    println("")
    val minLaptop = Laptop("Asus", "i7", 16, 8)
    val minTlf = SmartPhone("iPhone", "A15", 6, "iOS")

    minLaptop.turnOn()
    minLaptop.visSpecs()
    minLaptop.close()

    minTlf.turnOn()
    minTlf.visSpecs()
    minTlf.sendSms()


    //opgave 3
        println("")
        val minSko = Shoe("Nike Air", 899.0, 2)
        val minTshirt = TShirt("Adidas Tee", 250.0, 2)
        val minBog = Book("Hvis der skulle komme et menneske forbi", 199.95, 1)
        val minCykel = Product("flcykel", 500.00, 1)


        minSko.identifyProductCategory()
        minTshirt.identifyProductCategory()
        minBog.identifyProductCategory()
        minCykel.identifyProductCategory()


    //opgave 4
    println("")
    //junior del
    val juniorCirkel = Circle(5.0, "Rød", false)

    println("--- JUNIOR RESULTAT ---")
    println("Farve: ${juniorCirkel.color}")
    println("Areal: ${juniorCirkel.calculateArea()}")
    println("radius: ${juniorCirkel.radius}")

    //senior del
    val seniorCirkel = Circle2(5.0, "Blå", true)

    println("--- SENIOR RESULTAT ---")
    println("Farve: ${seniorCirkel.color}")
    println("Areal: ${seniorCirkel.calculateArea()}")

}


//opgave 1
class Employee(val firstName: String,
               val lastName: String,
               var monthSalary: Double) {
    init {

        if (monthSalary < 0.0) {
            monthSalary = 0.0
        }
    }
}


//opgave 2
open class Computer(val brand: String, val cpu: String, val ram: Int) {
    fun turnOn() = println("$brand turning on.")
    fun visSpecs() = println("Specs is $cpu and $ram GB RAM")
}

class Laptop(brand: String, cpu: String, ram: Int, val batteryTime: Int) : Computer(brand, cpu, ram) {
    fun close() = println("Laptop is closed.")
}

class SmartPhone(brand: String, cpu: String, ram: Int, val os: String) : Computer(brand, cpu, ram) {
    fun sendSms() = println("Sending SMS form my $os telefon.")
}


//opgave 3
open class Product(val name: String, val price: Double, val quantity: Int) {
    open fun identifyProductCategory() {
        println("I am just a product")
    }
}

class Shoe(name: String, price: Double, qty: Int) : Product(name, price, qty) {
    override fun identifyProductCategory() = println("I am a shoe")
}

class TShirt(name: String, price: Double, qty: Int) : Product(name, price, qty) {
    override fun identifyProductCategory() = println("I am a T-shirt")
}

class Book(name: String, price: Double, qty: Int) : Product(name, price, qty) {
    override fun identifyProductCategory() = println("I am a book")
}



//opgave 4

//junior del
open class Shape(val color: String, val isTransparent: Boolean)
class Circle(val radius: Double, color: String, isTransparent: Boolean) : Shape(color, isTransparent) {
    fun calculateArea(): Double {
        return 3.14 * radius * radius
    }

    fun calculatePerimeter(): Double {
        return 2 * 3.14 * radius
    }
}



//senior del
abstract class Shape2(val color: String, val isTransparent: Boolean) {
    abstract fun calculateArea(): Double
    abstract fun calculatePerimeter(): Double
}

class Circle2(private val radius: Double, color: String, isTransparent: Boolean) : Shape(color, isTransparent) {
    fun calculateArea() = Math.PI * radius * radius
    fun calculatePerimeter() = 2 * Math.PI * radius
}



//Når man kigger på de to måder at løse opgaven på, er der faktisk ret stor forskel på, hvordan man tænker.

//Junior-udgaven er meget "lige ud ad landevejen".
//Den bruger bare open klasser og regner arealet ud med 3.14.
//Her er alle variablerne (som radius og farve) også åbne, så man kan rette i dem alle steder fra i programmet.
//Det er meget simpelt sat op, og man kan hurtigt se, hvad der foregår, men det er ikke super sikkert.

//Senior-udgaven er meget mere struktureret.
//Den bruger en abstract klasse til Shape.
//Det betyder, at man har lavet en fast regel om, at alle figurer skal have en beregning for areal og omkreds, ellers får man en fejl.
//Den bruger også private på de vigtige tal, så de er låst inde i klassen.
//Desuden bruger den Math.PI i stedet for bare 3.14 for at være helt præcis.


//Jeg kan faktisk bedst lide Junior-løsningen, hvis jeg bare skal lave noget hurtigt. Den er meget lettere at læse, og man bliver ikke forvirret over alle de regler og låste variabler.
//Men jeg må indrømme, at Senior-løsningen er smartere i længden. Hvis man arbejder på et kæmpe projekt med andre, så er det rart, at koden er "låst", så ingen kommer til at ændre på ens tal ved en fejl. Det gør programmet mere stabilt.

//Jeg har læret abstract. Det er som en kontrakt. Man kan ikke lave en Shape genstand, men man bruger den til at styre, at de andre klasser følger den samme skabelon.
//Jeg har læret indkapsling.Det er måden man beskytter sin data på. Ved at gøre ting private sørger man for, at de ikke bliver rodet sammen med resten af koden.