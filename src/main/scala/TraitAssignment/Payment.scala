package TraitAssignment

trait Payment {
  def makePayment(amount: Double): String
}

class BankAccount extends Payment {

  def makePayment(amount: Double): String = {
    "Payment Successful"
  }
}

object test {

  def main(args: Array[String]): Unit = {
    val payment = BankAccount()

    println(payment.makePayment(1000))
  }


}