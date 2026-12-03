package listassignment

object SumAllNumbers {

  private def sumNumbers(numbers: List[Int]): Int = {
    numbers.sum
  }
  def main(args: Array[String]): Unit = {

    val SumOfNumber = List(10, 15,  20, 11, 15, 40, 35, 30)

   println("Sum of All Number : " +sumNumbers(SumOfNumber))

  }

}
