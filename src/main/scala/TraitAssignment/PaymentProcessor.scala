package TraitAssignment

trait Payments {
  def makePayment(amount: Double): String

}

case class CreditCards(cardNumber: String) extends Payments {
  def makePayment(amount: Double): String = {
    s"CreditCard Payment $amount success Successful"
  }
}

case class UPIAmount(upiNumber: String) extends Payments {
  override def makePayment(amount: Double): String = {
    s"UPI payment $amount success Successfully"
  }
}

object PaymentProcessors {
  def processPayment(payment: Payments): Unit = {


    println(payment.makePayment(1000))

  }

}

object mainPayment {
  def main(args: Array[String]): Unit = {

    val creditAmount = CreditCards("1023084")
    val UPI = UPIAmount("account2@okhdfcbank")

    PaymentProcessors.processPayment(creditAmount)
    PaymentProcessors.processPayment(UPI)

  }
}
