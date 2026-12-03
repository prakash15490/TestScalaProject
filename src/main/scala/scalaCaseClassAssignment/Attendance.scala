package scalaCaseClassAssignment


case class Attendance(employeeId: Int, employeeName: String, dayPresent: Int, totalWorkingDays: Int)

def calculateAttendancePercentage(employee: Attendance): Double = {
  (employee.dayPresent.toDouble / employee.totalWorkingDays) * 100
}

object StudentsAttendance {
  def main(args: Array[String]): Unit = {

    val employees = List(

      Attendance(101, "sivaPrakash", 12, 22),
      Attendance(102, "siva", 15, 22),
      Attendance(103, "prakash", 22, 22),
      Attendance(104, "kumar", 10, 22),
      Attendance(105, "arumugam", 13, 22),
      Attendance(106, "sivakumar", 11, 22),
      Attendance(107, "Prasanta", 17, 22),
      Attendance(108, "Raj", 14, 22),
      Attendance(109, "amara", 19, 22),
      Attendance(1010, "Iranian", 20, 22)
    )

    employees.foreach { employee => println(s"${employee.employeeName} Attendance Percentage : ${calculateAttendancePercentage(employee)}%")
    }

    val highestAttendanceEmployee = employees.maxBy(employee => calculateAttendancePercentage(employee))
    println(s"\n${highestAttendanceEmployee.employeeName} Highest Attendance Percentage ${calculateAttendancePercentage(highestAttendanceEmployee)}%")

    val attendanceBelowPercentage = employees.filter(employee => calculateAttendancePercentage(employee) < 75)
    attendanceBelowPercentage.foreach(employee => println(s"\n${employee.employeeName} Attendance Is Below 75% : ${calculateAttendancePercentage(employee)}%"))

    val sortAttendancePercentage = employees.sortBy(employee => calculateAttendancePercentage(employee)).reverse
    sortAttendancePercentage.foreach(employee => println(s"\n${employee.employeeName} Sort Attendance Percentage : ${calculateAttendancePercentage(employee)}%")
    )


  }
}
