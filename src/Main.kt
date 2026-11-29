fun main(args: Array<String>) {
    val user1 = User("Name 1")
    val user2 = User("Name 2")
    val user3 = User("Name 3")
    val user4 = User("Name 4")
    val user5 = User("Name 5")
    val user6 = User("Alex")
    val user7 = User("Alex")

    val names = mutableSetOf<String>("Name 1", "Name 2", "Name 3", "Name 1")

    names.add("Name 4")

    names.forEach { println(it) }
}

class User(val name: String)