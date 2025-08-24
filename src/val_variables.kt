
fun main() {
    val pi = 3.1415
    val helloMsg = "Hello"

    //pi = 3.1415 // the compilet throw an error because pi is a val variable "vañ cannot be reassigned"

    println(pi)     //3.1415
    println(helloMsg)   // Hello

    val boolFalse: Boolean
    //println(boolFalse) //error line "booleanFalse must be initialized
    boolFalse = false //initialized
    println(boolFalse) // no error here

    //list creation
    //val myMutableList = mutableListOf(1,2,3,4,5)

    //trying to update the list
    //myMutableList = mutableListOf(1,2,3,4,5,6) // error line val cannot be reassigned

    /*
    It is always possible to change the
    internal state of a val variable
     */

    //list creation
    val myMutableList = mutableListOf(1,2,3,4,5)

    //adding a new element
    myMutableList.add(6) // it works

    //printing the list
    println(myMutableList) // [1,2,3,4,5,6]
}