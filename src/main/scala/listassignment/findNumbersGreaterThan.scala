package listassignment

object findNumbersGreaterThan {
  private def findNumbersGreater(numbers: List[Int],Limit: Int): List[Int] = {
    numbers.filter(x=> x > Limit)
  }
  def main(args: Array[String]): Unit = {

    val  num = List(10, 15,  20, 11, 15, 40, 35, 30)
    findNumbersGreater(num,20).foreach(println)

  }

}
