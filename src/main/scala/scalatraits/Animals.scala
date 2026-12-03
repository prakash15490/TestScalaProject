package scalatraits

//1. Animal Trait
trait Animals {
  def sound(): Unit
}

class Dogs extends Animals {

  def sound(): Unit = {
    println("Dog barks")
  }
}

object Demo {

  def main(args: Array[String]): Unit = {

    val obj = new Dogs()

    obj.sound()


  }

}

//2. Vehicle Trait

trait Vehicle {
  def start(): Unit

}

class Car extends Vehicle {

  def start(): Unit = {
    println("Start teh car")
  }

}

object Demo2 {
  def main(args: Array[String]): Unit = {

    val obj = new Car()
    obj.start()

  }
}
//3. Employee Trait

trait Employee {
  def wrk(): Unit
}

class Tester extends Employee {

  def wrk(): Unit = {
    println("Tester is testing application")
  }
}

object Demo3 {
  def main(args: Array[String]): Unit = {
    val obj = new Tester()
    obj.wrk()
  }

}

//4. Trait with Method Body

trait Login {

  def login(): Unit = {
    println("Login Success")
  }
}

class User extends Login

object Demo4 {
  def main(args: Array[String]): Unit = {
    val obj = new User()
    obj.login()
  }

}
//5. Bank Account

trait Account {
  def deposit(): Unit
}
class SavingsAccount extends Account {
  def deposit(): Unit = {
    println("Amount Deposited Successfully")

  }
}

object demo5 {
  def main(args: Array[String]): Unit = {
    val obj = new SavingsAccount()

    obj.deposit()

  }
}


//6. Multiple Traits

trait Fly {
  def fly(): Unit = {
    println("Flying")
  }
}
trait Swim {
  def swim(): Unit = {
    println("Swimming")
  }
}

class Duck extends Fly with Swim

object Demo6 {
  def main(args: Array[String]): Unit = {
    val obj = new Duck()
    obj.fly()
    obj.swim()
  }

}

//7. QA Real-Time Example

trait TestEnvironment {
  def setup():Unit
}
class LoginTest extends TestEnvironment {
  def setup(): Unit = {
    println("Browser Launch Successful")
  }
}
object Demo7 {
  def main(args: Array[String]): Unit = {
    val obj = new LoginTest()
    obj.setup()

  }
}

//8. Mixed Question

trait Printable {
  def printData(): Unit
}
trait Sharable {
  def shareData(): Unit
}

class Report extends Printable with Sharable {
def printData(): Unit = {
  println("Report Printed")
}
def shareData(): Unit ={
  println("Report Shared")
}
}
object Demo8 {
  def main(args: Array[String]): Unit = {
    val obj = new Report()
    obj.printData()
    obj.shareData()

  }
}