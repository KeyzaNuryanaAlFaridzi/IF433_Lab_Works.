package oop_00000153666_KeyzaNuryanaAlFaridzi.week10

class WalletRepository<T> {
    private val items = mutableListOf<T>()

    fun add(item: T) {
        items.add(item)
    }

    fun getAll(): List<T> {
        return items.toList()
    }

    fun <R : Any> filterBy(predicate: (T) -> Boolean): List<T> {
        return items.filter(predicate)
    }

    fun findByName(name: String, selector: (T) -> String): List<T> {
        return items.filter { selector(it).equals(name, ignoreCase = true) }
    }
}
