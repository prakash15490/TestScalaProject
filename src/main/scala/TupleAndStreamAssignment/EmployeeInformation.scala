package TupleAndStreamAssignment

object EmployeeInformation {

  private def employeeHighestSalary(employee: List[(Int, String, Int)]): (Int, String, Int) = {
    employee.maxBy(_._3)
  }

  private def employeesEarningMore(employee: List[(Int, String, Int)]): List[(Int, String, Int)] = {
    employee.filter(_._3 > 50000)
  }

  private def calculateAverageSalary(employee: List[(Int, String, Int)]): Double = {
    employee.map(_._3).sum / employee.size
  }

  private def sortEmployeeSalary(employee: List[(Int, String, Int)]): List[(Int, String, Int)] = {

    employee.sortBy(_._3)
  }

  private def onlyEmployeeNames(employee: List[(Int, String, Int)]): List[String] = {
    employee.map(_._2)
  }
  private def extractEmployeeId(employee: List[(Int, String, Int)]): List[Int] = {
    employee.map(_._1)
  }
  def main(args: Array[String]): Unit = {

    val employee = List(

      (101, "Prakash", 50000),
      (102, "siva", 60000),
      (103, "sivakuamr", 5000),
      (104, "kumar", 3000),
      (105, "arumugam", 40000),
      (106, "arun", 20000),
      (107, "muthu", 30000),
      (108, "Amara", 70000),
      (109, "Guna", 80000),
      (110, "Raj", 10000)
    )

    println("\nHighest Salary Employee: " + employeeHighestSalary(employee))

    println("\nEmployees Earning More Than 50000:")
    employeesEarningMore(employee).foreach(println)

    println("\nCalculate The average Salary: " + calculateAverageSalary(employee))

    println("\nSort Employees By Salary:")
    sortEmployeeSalary((employee)).foreach(println)

    println("\nExtract Only Employee Names:")
    onlyEmployeeNames(employee).foreach(println)


  }

}
