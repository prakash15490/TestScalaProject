package TupleAndStreamAssignment

object EmployeeDetails {

  def employeeHighestSalary(employee: List[(Int, String, Int)]): (Int, String, Int) = {

    employee.maxBy(_._3)

  }

  private def maxAmount(employee: List[(Int, String, Int)]): List[(Int, String, Int)] = {
    employee.filter(_._3 > 50000)

  }

  private def averageSalary(employee: List[(Int, String, Int)]): Double = {
    employee.map(_._3).sum / employee.size
  }

  private def employeesSalary(employee: List[(Int, String, Int)]): List[(Int, String, Int)] = {
    employee.sortBy(_._3)
  }

  private def extractEmployeeNames(employee: List[(Int, String, Int)]): List[String] = {
    employee.map(_._2)
  }

  def main(args: Array[String]): Unit = {

    val employeeInformation = List(
      (101, "sivapraksh", 10000),
      (102, "prakash", 20000),
      (102, "siva", 30000),
      (104, "arumugam", 40000),
      (105, "kumar", 50000),
      (106, "Raj", 60000),
      (107, "ravi", 70000),
      (108, "Arvind", 80000),
      (109, "Dhoni", 1000),
      (1010, "Mahesh", 5000)
    )

    println("\nFind Employee Highest Salary:" + employeeHighestSalary(employeeInformation))

    println("\nFind employees Earning More Than 50,000: ")
    maxAmount(employeeInformation).foreach(println)

    println("\nCalculate The Average Salary: " + averageSalary(employeeInformation))

    println("\nSort Employees By Salary: ")
    employeesSalary(employeeInformation).foreach(println)

    println("\nExtract Only Employee Names: ")
    extractEmployeeNames(employeeInformation).foreach(println)

  }

}
