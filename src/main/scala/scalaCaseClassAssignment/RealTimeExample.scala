package scalaCaseClassAssignment

case class RealTimeExample(id: Int,testName: String, status: String)
object test3 {

  def main(args: Array[String]): Unit = {
    val testcase = List(

      RealTimeExample(1,"Login test","passed"),
      RealTimeExample(2,"Logout test","failed"),
      RealTimeExample(3,"search product","passed"),
      RealTimeExample(4,"checkout product","fail")

    ).filter(_.status == "passed")

    println(testcase)
  }
}
