package listassignment

object MinimumNumber {

  private def minNumber(numbers: List[Int]): Int = {
    numbers.min

  }
  def main(args: Array[String]): Unit = {
    val min = List (10, 15,  20, 11, 15, 40, 35, 30)

    println("Minimum Number in the List : "+ minNumber(min))

  }

}
