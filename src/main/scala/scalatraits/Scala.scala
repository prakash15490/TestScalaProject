package scalatraits
// Multiple Traits Implementation
trait Scala {
  def scala(): Unit = {
    println("Scala is a programing")
  }
}

trait Java{
  def java(): Unit = {
    println("Java is a programing")
  }
}

class Language extends Scala with Java
object Demos {
  def main(args: Array[String]): Unit = {
    val obj = new Language()
    obj.java()
    obj.scala()

  }
}