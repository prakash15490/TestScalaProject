package scalatraits

trait Animal {
  def sound(): Unit
}

class Dog extends Animal {

  def sound(): Unit = {
    println("Dog makes a sound")
  }
}

object One {
  def main(args: Array[String]): Unit = {

    val obj = new Dog()
    obj.sound()

  }

}