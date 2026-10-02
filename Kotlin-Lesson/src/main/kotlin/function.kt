fun main(){
//   function in kotlin
    greet("Dreamer", 28, "cameroon")
    greet("joy", 16, "Togo")
    greet("lum", 10, "Ghana")

    val age = birthAge(2000, 2026)
    println(age)
}

fun greet(name: String, age: Int, country: String ){
    println("Hello $name, you are $age years old from $country")
}

fun birthAge(birthYear: Int, presentYear: Int): Int {
    return presentYear - birthYear
}