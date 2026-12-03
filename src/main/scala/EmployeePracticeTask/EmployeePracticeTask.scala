package EmployeePracticeTask

case class  Employee(employeeId: Int,employeeName: String,department: String,salary: Double)

object EmployeePracticeTask {
  def main(args: Array[String]): Unit = {
    val studentRecord = List(

      Employee(101,"sivaPrakash","QA",20.0),
      Employee(102,"Prakash","MSW",50.0),
      Employee(103,"siva","Bsc(cs)",250.0),
      Employee(104,"Raj","  BCA",50000.0),
      Employee(105,"Kumar","Maths",600000.0),
      Employee(106,"sivakumar","BTech",900000.0),
      Employee(107,"Prabhakar","BE",4500.0),
      Employee(108,"Amara","ME",12000.0),
      Employee(109,"vathi","MBA",14000.0),
      Employee(1010,"Kartik","CA",100000.0),
    )

//    studentRecord.foreach(data => println(data))
//
//   studentRecord.map(_.employeeName).foreach(println)

//    studentRecord.filter(_.salary > 50000).foreach(println)
//
//    val countSalary = studentRecord.count(_.salary > 50000)
//    println(countSalary)
//
//    studentRecord.find(_.department == "QA").foreach(println)
//
//    val salaryGreaterThan  = studentRecord.exists(_.salary > 100000)
//    println(salaryGreaterThan)
//
//    val allRecord = studentRecord.forall(_.salary >20000)
//    println(allRecord)
//
//   val maxSalary =  studentRecord.maxBy(_.salary)
//    println(maxSalary)
//
//    val minSalary = studentRecord.minBy(_.salary)
//    println(minSalary)
//
//    studentRecord.sortBy(_.salary).foreach(println)
//
//    //1. Get only employee names whose salary > 50000
//    studentRecord.filter(_.salary>5000).map(_.employeeName).foreach(data => println(data))
//
//    //2. Find Top 3 highest paid employees
//    studentRecord.sortBy(_.salary).reverse.take(3).foreach(println)
//
//    //Find Total Salary of all employees
//
//    val totalSalary = studentRecord.map(_.salary).sum
//    println(totalSalary)
//
//    //4. Sort employees by name
//
//    studentRecord.sortBy(_.employeeName).foreach(name => println(name))
//
//    //5. Group employees by department
//    studentRecord.groupBy(_.department).foreach(department => println(department))

    //1. Find average salary.

//   val average=  studentRecord.map(_.salary).sum /studentRecord.size
//    println(average)
//
//    //2. Get employee names whose salary is between 50000 and 150000.
//    studentRecord.filter(emp => emp.salary >= 50000 && emp.salary <= 100000).map(_.employeeName).foreach(println)
//
//    //3. Find second highest salary employee.
//    val highest = studentRecord.sortBy(_.salary).reverse(2)
//    println(highest)
//
//    // 4. Find all departments and their employee count.
//    val count = studentRecord.count(_.department == "QA")
//    println(count)
//
//   studentRecord.groupBy(_.department).map{case(department, employees) => department -> employees.size }.foreach(println)
//
//    //Check whether QA department exists.
//    val check = studentRecord.exists(_.department == "QA")
//    println(check)
    //Find all employees whose salary is greater than 100000.
//    studentRecord.filter(_.salary > 100000).foreach(salary => println(salary))
//
//    //Get only employee names from the MBA department.
//
//    studentRecord.filter(_.department == "MBA").map(_.employeeName).foreach(println)
//
//    //Find the employee with the third highest salary.
//
//  val thirdHighestSalary =  studentRecord.sortBy(_.salary).reverse(2)
//    println(thirdHighestSalary)
//
//    //Group employees by salary category.
//
//   val sal =  studentRecord.groupBy(employee =>
//      if(employee.salary >= 10000) "High"
//      else "Low"
//
//    )
//sal.foreach(println)

    //1. Find the lowest 2 salary employees.

    studentRecord.sortBy(_.salary).take(2).foreach(println)
    //Find the second lowest salary employee.
    studentRecord.sortBy(_.salary).take(1).foreach(println)
    //3. Get only employee names in descending salary order.
    studentRecord.sortBy(_.salary).reverse.map(_.employeeName).foreach(println)

    println("Hi Capgemini")


  }



}
