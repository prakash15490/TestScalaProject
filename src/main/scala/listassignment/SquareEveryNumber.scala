package listassignment

object SquareEveryNumber {

  private def squareNumber(numbers: List[Int]): List[Int] = {
    numbers.map(Number  => Number  * Number )
  }
  def main(args: Array[String]): Unit = {
    val checkNumber = List(10, 15, 20, 11, 15, 40, 35, 30)
    squareNumber(checkNumber).foreach(x=>println(x))

  }
}
