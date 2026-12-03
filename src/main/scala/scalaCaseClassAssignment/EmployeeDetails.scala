package scalaCaseClassAssignment

case class EmployeeDetails(Id: Int, name: String, Role: String)
object one {

  def main(args: Array[String]): Unit = {
    val emp = EmployeeDetails(1,"siva","QA")
    println(emp)
  }

  }


