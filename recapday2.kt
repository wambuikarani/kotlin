fun main(){

    // for loop looping numbers from 10 to 1
    for (number in 10 downTo 1){
        println("$number")}
         //looping numbers from 200 to -100
     for (digits in 200 downTo -100){  
     println("$digits")}  
     
    //  looping through an array
    var numbers=arrayOf(1,2,3,4,5,6,7,8,9,10)
    for(number in numbers){
        if(number%2==0){
            println("even number is $number")
        }
        else{
            println("odd number is $number")
        }
    }
        
    }
    



    

