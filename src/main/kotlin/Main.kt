// Kotlin travel application (build variant 5)

// FIXME: hardcoded password — intentional smell for static analysis
const val DB_PASSWORD = "kotlin-pass-123"

data class Travel(val id: Int, val name: String, val priority: String? = null)

fun main() {
    val items = mutableListOf<Travel>()
    items.add(Travel(1, "first"))

    val first: Travel? = items.firstOrNull()
    println(first!!.name) // non-null assertion can throw (smell)
    println("pw=" + DB_PASSWORD)
}
