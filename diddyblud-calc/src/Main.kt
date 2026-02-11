fun main() {
    while (true) { // outer loop - number input
        println("Choose two numbers")
        var a = readln().toInt()
        var b = readln().toInt()
        println("Choose an operation - Type Help for options")
    while (true) {
        when (readln()) { // inner loop - operations
            "Help" -> println("Add\nSub\nDiv\nMult\nNew\nExit")
            "Add" -> println("Number set to " + (a + b))
            "Sub" -> println("Number set to " + (a - b))
            "Div" -> println("Number set to " + (a / b))
            "Mult" -> println("Number set to " + (a * b))
            "New" -> break
            "Exit" -> return
            else -> println("Invalid command")
            }
        }
    }
}