package listassignment

object CheckAllEvenNumber {
  private def validateAllEvenNumber(number: List[Int]): List[Int] = {
    number.filter(Even => Even%2 == 0)
  }
  def main(args:Array[String]): Unit ={

    val evenNumber = List (10, 15,  20, 11, 15, 40, 35, 30)

    validateAllEvenNumber(evenNumber).foreach(println)

  }

}
