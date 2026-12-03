package scalaCaseClassAssignment

import scala.Boolean.>

case class StudentManagement(Id: Int,name: String,mark: Int) {
}

object three {
  def main(args: Array[String]): Unit = {
    val  student = List (

      StudentManagement(1,"siva",81),
      StudentManagement(2, "prakash", 90),
      StudentManagement(3,"sivaPrakash",10)

    )
      val obj = student.filter(_. mark > 80)

    println(obj)


  }

}
