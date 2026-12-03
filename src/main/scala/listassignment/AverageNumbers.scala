package listassignment

object AverageNumbers {
  private def findAverage(number : List[Int]): Double= {
    number.sum / number.size
  }
  def main(args: Array[String]): Unit = {

    val numbers = List (10, 15,  20, 11, 15, 40, 35, 30)

    println("Average Number : " +findAverage(numbers))

  }

}
