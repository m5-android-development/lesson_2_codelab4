const val rocks = 3

object Constants {
    const val CONSTANT2 = "object constant"
}

fun constants() {
    val foo = Constants.CONSTANT2
}

class MyClass {
    companion object {
        const val CONSTANT3 = "constant in companion"
    }
}


// ==============================
// ==============================

class Choice {
    companion object {
        var name: String = "lyric"
        fun showDescription(name: String) = println("My favorite $name")
    }
}

// ==============================
// ==============================

fun String.hasSpaces() = indexOf(' ') > -1

open class AquariumPlant(val color: String, private val size: Int)

fun AquariumPlant.isRed() = color == "red"    // OK
// fun AquariumPlant.isBig() = size > 50         // gives error

class GreenLeafyPlant(size: Int) : AquariumPlant("green", size)

fun AquariumPlant.print() = println("AquariumPlant")
fun GreenLeafyPlant.print() = println("GreenLeafyPlant")
val AquariumPlant.isGreen: Boolean
    get() = color == "green"

fun AquariumPlant?.pull() {
    this?.apply {
        println("removing $this")
    }
}


fun extensionFunctions() {
    val plant = GreenLeafyPlant(size = 10)
    plant.print()
    println("\n")
    val aquariumPlant: AquariumPlant = plant
    aquariumPlant.print()
    println("AquariumPlant is = ${aquariumPlant.isGreen}")

    val aqPlant: AquariumPlant? = null
    aqPlant.pull()
}

// ==============================
// ==============================

fun main() {
    println(Choice.name)
    Choice.showDescription("pick")
    Choice.showDescription("selection")

    // ==============================

    val equipment = "fish net" to "catching fish"
    println("${equipment.first} used for ${equipment.second}")

    val numbers = Triple(6, 9, 42)
    println(numbers.toString())
    println(numbers.toList())

    val equipment2 = ("fish net" to "catching fish") to "equipment"
    println("${equipment2.first} is ${equipment2.second}\n")
    println("${equipment2.first.second}")

    val (tool, use) = equipment
    println("$tool is used for $use")
    val (n1, n2, n3) = numbers
    println("$n1 $n2 $n3")

    // ==============================

    val list = listOf(1, 5, 3, 4)
    println(list.sum())

//    val list2 = listOf("a", "bbb", "cc")
//    println(list2.sum())

    val list2 = listOf("a", "bbb", "cc")
    println(list2.sumOf { it.length })

    for (s in list2.listIterator()) {
        println("$s ")
    }

    val scientific = hashMapOf(
        "guppy" to "poecilia reticulata",
        "catfish" to "corydoras",
        "zebra fish" to "danio rerio"
    )
    println(scientific.get("guppy"))
    println(scientific.get("zebra fish"))
//    println("scientific.get("swordtail"")
    println(scientific.getOrDefault("swordtail", "sorry, I don't know"))
    println(scientific.getOrElse("swordtail") { "sorry, I don't know" })

    // ==============================

    constants()
    extensionFunctions()
}