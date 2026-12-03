package TraitAssignment

trait CheckPayments {
  def makePayment(amount: Double): String

}

case class CreditCard(cardNumber: String) extends CheckPayments {
  def makePayment(amount: Double): String = {
    s"CreditCard Payment $amount success Successful"
  }
}

case class UPI(upiNumber: String) extends CheckPayments {
  override def makePayment(amount: Double): String = {
    s"UPI payment $amount success Successfully"
  }
}

object account {

  def main(args: Array[String]): Unit = {

    val CreditBalance = CreditCard("1314142")
    val UpiId = UPI("account1@oksbi")

    println(CreditBalance.makePayment(2000))
    println(UpiId.makePayment(3000))
  }

}




