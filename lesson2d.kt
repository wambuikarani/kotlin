fun main(){
    val marks=100
    if(marks >0 && marks<=30){
        println("failed")
    }
  else if(marks >=31 && marks<=50){
        println("Below average")

    }
    else if(marks>=51 && marks<=70){
        println("above average")

    }
    else if(marks>=71  && marks<=100){
        println("excellent")
    }
    else{
        println("invalid marks")
    }

    
}