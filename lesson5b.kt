

import kotlin.with// define our class
class Rectangle{

    // attributes
    val width=40
    val length=20
    // member functions


    fun calculateArea(){
        val area=length*width
        println("the area is $area")

    }
    fun perimeter(){
        val perimeter=2*(length+width)
        println("the perimeter is $perimeter")
    }
}
    // define our functions
    fun main(){
        val myobject=Rectangle()
    println(myobject.length)
    println(myobject.width)
    println(myobject.calculateArea())
    println(myobject.perimeter())

    }

    










