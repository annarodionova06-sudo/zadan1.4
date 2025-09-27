//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("Введите число1: ")
    val num1= readln().toDouble()
    println("Введите число2: ")
    val num2 = readln().toDouble()
    println("Введите операцию /, *, +, -: ")
    val opert = readln()
    if(opert == "/")
    {
        if (num2 == 0.0) {
            println("Делить на ноль нельзя")}
        else
        {
            val result = num1 / num2
            println("$result")
        }
    }
    else if(opert == "*")
    {
        val result = num1 * num2
        println("$result")
    }
    else if(opert == "+")
    {
        val result = num1 + num2
        println("$result")
    }
    else if(opert == "-")
    {
        val result = num1 - num2
        println("$result")
    }
}