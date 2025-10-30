// we define the class
class Triangle{
    // attributes
    val base=100
    val height=40
    val sideA=10
    val sideB=20
    val sideC=30

    // MEMBER FUNCTIONS
    fun calculateArea(){
      val area=0.5*(base*height)
      println("The area is $area")


    }
    fun calculateperimeter(){
        val perimeter=sideA+sideB+sideC
        println("The perimeter is $perimeter")
    }
}

    // define our function
    fun main(){
      val  myshape=Triangle()
      println(myshape.base)
      println(myshape.height)
      println(myshape.sideA)
      println(myshape.sideB)
      println(myshape.sideC)
      println(myshape.calculateArea())
      println(myshape.calculateperimeter())
      


      




    }


