package scalaCaseClassAssignment

case class BankAccount(accountNumber: Int, holderName: String, balance: Double)
object test1 {
  def main(args: Array[String]): Unit = {

    val account = List(

      BankAccount(102093028, "Siva", 100000),
      BankAccount(177093065, "prakash", 50000),
      BankAccount(652093064, "sivaPrakash", 15000)
    ).maxBy(_.balance)


    println(account)
  }

}
