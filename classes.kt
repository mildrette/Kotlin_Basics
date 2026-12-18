//// learning classes and objects
fun main(){

    val owner1 = BankAccount("Zoe", 10000)
    val another = BankAccount("Faith", 1500)

    owner1.showbalance()

    owner1.deposite(5000)
    owner1.showbalance()

    owner1.withdraw(3000)
    owner1.showbalance()

    owner1.deposite(1000)
    owner1.showbalance()

    owner1.withdraw(50000)
    owner1.showbalance()


    another.showbalance()

    another.deposite(5000)
    another.showbalance()

    another.withdraw(2000)
    another.showbalance()

    another.deposite(-20000)
    another.showbalance()
}


class BankAccount(var name: String, var balance: Int ){

    fun deposite(amount: Int) {
        if (amount > 0) {
            balance = balance + amount
        } else {
            print("invalid funds, check again")
        }
    }
    fun withdraw(amount: Int){
        if(amount > balance){
            println("Sorry insufficient Balance")
        } else{
            balance = balance - amount
        }
    }

    fun showbalance(){
       print("Hello ${name}, you total balance is ${balance} \n")
    }
}


















//fun main(){
////    val person1= Person(  name = "Zone",
////     age = 20,
////     course = "Programming",
////     location = "Niger"
////    )
////    person1.info()
////    print("Hello my name is  ${person1.name}, and I am ${person1.age} years old learning ${person1.course} in ${person1.location}, i am a first year student. ")
//
//    val account1 = BankAccount( "Zoe", 10000)
//    account1.showBalance()
//
//    account1.deposit(5000)
//    account1.showBalance()
//
//    account1.withdrawal(3000)
//    account1.showBalance()
//
//}
//
////class Person(var name: String, var age: Int, var course: String, var location: String) {
////    fun info(){
////        print("my name is $name, i am $age years old, i am learning $course in $location")
////    }
////}
//
//
//
//class BankAccount(var owner: String, var balance: Int){
//
//    fun deposit(amount: Int) {
//        balance = balance + amount
//    }
//
//    fun withdrawal(amount: Int){
//        balance = balance - amount
//    }
//
//    fun showBalance(){
//        println("$owner has total balance of $balance")
//    }
//
//}