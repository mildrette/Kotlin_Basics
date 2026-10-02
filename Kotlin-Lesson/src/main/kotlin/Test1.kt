fun main(){
//    test for what I have learned so far

    val name = "dreamer"
    val age = 95
    val height = 19.5
    val isLearning = true

//    val country = "Cameroon"
//    country = "France"
//     it will give and error because val can not be reassigned only var can be

    println("My name is $name")
    println("I am $age years old")
    println("my height is $height")
    println("I am Learning Kotlin: $isLearning")

    introduce("Dreamer", 80, "Cameroon")
    introduce("Wisdom", 50, "Nigeria")

    val result = add(30 , 40)
    println(result)

    val presentAge = myAge(2000, 2026)
    println(presentAge)

    personInfo("Dreamer", 2000, "Cameroon")
}

fun introduce(name: String, age: Int, country: String){
    println("Hello, my name is $name")
    println("I am $age years old")
    println("I am from $country")
}

fun add(add1:Int, add2: Int): Int{
    return add1 + add2
}

fun myAge(birthYear: Int, presentYear: Int): Int{
    return presentYear - birthYear
}

fun personInfo(name: String, birthYear: Int, country: String){

    println("Hello $name")
    println("You are $birthYear years old")
    println("you are from $country")
}