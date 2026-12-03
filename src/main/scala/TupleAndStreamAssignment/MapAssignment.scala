package TupleAndStreamAssignment

object MapAssignment {

  private val studentInformation: Map[Int, String] = Map(

    101 -> "siva",
    102 -> "prakash",
    103 -> "sivaPrakash",
    104 -> "kumar",
    105 -> "sivakumar",
    106 -> "raj",
    107 -> "ravi",
    108 -> "Prasanta",
    109 -> "arumugam",
    1010 -> "Surya"

  )

  def findStudent(students: Map[Int,String],id: Int): Option[String] = {
    students.get(id)
  }

  private def AddNewStudent(students: Map[Int,String], id: Int, name: String): Map[Int,String] = {
    students + (id -> name)

  }

  private def removeExistingStudent(students:Map[Int,String],id:Int): Map[Int,String] = {
    students-id
  }

  def checkStudentExists(students: Map[Int,String],id: Int): Boolean = {
    students.contains(id)
  }

  private def checkAllStudentNames(students: Map[Int, String]): Iterable[String] = {

    students.values
  }


  def main(args: Array[String]): Unit = {

    findStudent(studentInformation, 101) match {
      case Some(name) => println(s"Student Found : $name")
      case None => println("Student Not Found")
    }

    findStudent(studentInformation, 1011) match {
      case Some(name) => println(s"Student Found : $name")
      case None => println("Student Not Found")
    }
   val addNewName =  AddNewStudent(studentInformation,120,"dhoni")
    println(s"After add a  new name : $addNewName")

    val removeStudent = removeExistingStudent(studentInformation,120)
    println(s"Remove exists student data: $removeStudent")

println(s"Existing student data :${checkStudentExists(studentInformation,101)}")

    println(s"Find all student names :${checkAllStudentNames(studentInformation)}")






  }

}
