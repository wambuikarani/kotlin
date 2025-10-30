fun main(){
    val  income=100000
    if(income>=0 && income<=5999){
        println(150)

    }
    else if(income>=6000 && income<=7999){
        println(300)
    }
    else if(income>=8000 && income<=11999){
        println(400)
    }
    else if(income>=12000 && income<=14999){
        println(500)
    }
    else if(income>=15000 && income<=19999){
        println(600)
    }
    else if(income>=20000 && income<=24999){
        println(750)
    }
    else if(income>=25000 && income<=29999){
        println(850)
    }
    else if(income>=30000 && income<=49999){
        println(1000)
    }
    else if(income>=50000 && income<=99999){
        println(1500)
    }
    else if(income>=100000){
        println(2000)
    }
    else{
        println("invalid income")
    }









}