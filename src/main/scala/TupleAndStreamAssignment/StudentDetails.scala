package TupleAndStreamAssignment

object StudentDetails {
  private val studentData: Map[Int, String] = Map(
    101 -> "sivapraksh",
    102 -> "prakash",
    102 -> "siva",
    104 -> "arumugam",
    105 -> "kumar",
    106 -> "Raj",
    107 -> "ravi",
    108 -> "Arvind",
    109 -> "Dhoni",
    1010 -> "Mahesh"
  )

  private def findStudent(student: Map[Int, String], id: Int): Option[String] = {
    student.get(id)
  }

  private def addNewStudent(students: Map[Int, String], id: Int, name: String): Map[Int, String] = {
    students + (id -> name)
  }

  private def removeExistingStudent(students: Map[Int, String], id: Int, name: String): Map[Int, String] = {
    students - id
  }

  def checkStudentExists(students: Map[Int, String], id: Int): Boolean = {

    students.contains(id)
  }


  private def checkAllStudentNames(students: Map[Int, String]): Iterable[String] = {

    students.values
  }

  def main(args: Array[String]): Unit = {

    findStudent(studentData, 102) match {
      case Some(name) => println(s"Found The student Name : $name")
      case None => println("Student Name Not Found")
    }

    findStudent(studentData, 100) match {
      case Some(name) => println(s"Found The student Name : $name")
      case None => println("Student Name Not Found")
    }

    val addNewName = addNewStudent(studentData, 1011, "Sachin")
    println(s"Add New Student Details: $addNewName)")

    val DeleteStudentData = removeExistingStudent(studentData, 102, "Prakash")
    println(s"Remove Existing Student Details : $DeleteStudentData")

    println(s"Find Existing With Student Data: ${checkStudentExists(studentData, 101)}")

    println(s"Find Existing Without Student Data: ${checkStudentExists(studentData, 1066)}")

    println(s"Find all student names :${checkAllStudentNames(studentData)}")


  }

}
