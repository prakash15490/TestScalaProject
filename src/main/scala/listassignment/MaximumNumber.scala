package listassignment

object MaximumNumber {

  private def maxNumber(number: List[Int]): Int ={
    number.max
  }
  def main(args: Array[String]): Unit = {

    val max = List(10, 15,  20, 11, 15, 40, 35, 30)

    println("Maximum Number in the List : " +maxNumber(max))

  }
}
