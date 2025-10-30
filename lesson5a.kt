// we define our class
class Person{
    // properties/states/attributes
    val name="Mitchelle"
    val age = 3

    // member functions
    fun speak(){
        println("A person $name can speak")
    }
    fun eat(){
        println("A person $name likes eating chips")
    
    }

}






// we define our functions
fun main(){
    // create an object  using person class
    val myobject=Person()
    println(myobject.speak())
    println(myobject.eat())
    println(myobject.name)
    println(myobject.age)

}