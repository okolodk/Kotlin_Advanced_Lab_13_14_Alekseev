val rockPlanets = arrayOf<String>("Mercury", "Venus", "Earth", "Mars")

val gasPlanets = arrayOf("Jupiter", "Saturn", "Uranus", "Neptune")

val solarSystem = rockPlanets + gasPlanets
val newSolarSystem = arrayOf(
    "Mercury",
    "Venus",
    "Earth",
    "Mars",
    "Jupiter",
    "Saturn",
    "Uranus",
    "Neptune",
    "Pluto"
)
fun main() {
//    println(solarSystem[0])
//    println(solarSystem[1])
//    println(solarSystem[2])
//    println(solarSystem[3])
//    println(solarSystem[4])
//    println(solarSystem[5])
//    println(solarSystem[6])
//    println(solarSystem[7])
//    println(newSolarSystem[8])
//    val solarSystem = mutableListOf(
//        "Mercury",
//        "Venus",
//        "Earth",
//        "Mars",
//        "Jupiter",
//        "Saturn",
//        "Uranus",
//        "Neptune",)
//    println(solarSystem.size)
//    solarSystem.add("Pluto")
//    solarSystem.add(3, "Theia")
//
//    solarSystem.removeAt(9)
//    println(solarSystem.contains("Pluto"))
//
//    for (planet in solarSystem) {
//        println(planet)
//    }

//    val solarSystem = mutableSetOf(    "Mercury",
//        "Venus",
//        "Earth",
//        "Mars",
//        "Jupiter",
//        "Saturn",
//        "Uranus",
//        "Neptune",)
//    println(solarSystem.size)
//    solarSystem.add("Pluto")
//    println(solarSystem.contains("Pluto"))
//    solarSystem.add("Pluto")
//    println(solarSystem.size)
//    solarSystem.remove("Pluto")
//    println(solarSystem.contains("Pluto"))


    val solarSystem = mutableMapOf(
        "Mercury" to 0,
        "Venus" to 0,
        "Earth" to 1,
        "Mars" to 2,
        "Jupiter" to 79,
        "Saturn" to 82,
        "Uranus" to 27,
        "Neptune" to 14
    )

    println(solarSystem.size)

    solarSystem["Pluto"] = 5
    println(solarSystem.size)

    println(solarSystem["Pluto"])
    println(solarSystem.get("Sluto"))

    solarSystem.remove("Pluto")
    println(solarSystem.size)

    solarSystem["Jupiter"] = 78
    println(solarSystem["Jupiter"])
}