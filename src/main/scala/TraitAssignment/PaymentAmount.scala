package TraitAssignment

trait PaymentAmount {
  def makePayment(amount: Double): String

}

case class CreditCardType(cardNumber: String) extends PaymentAmount {
  def makePayment(amount: Double): String = {
    s"CreditCard Payment $amount success Successful"
  }
}

case class UpiPaymentType(upiNumber: String) extends PaymentAmount {
  override def makePayment(amount: Double): String = {
    s"UPI payment $amount success Successfully"
  }
}

object PaymentProcessor {

  def processPayment(bankBalances: PaymentAmount): Unit = {

    bankBalances match {

      case CreditCardType(cardNumber) =>
        println("Payment is through Credit Card")
        println(s"Card Number: $cardNumber")

      case UpiPaymentType(upiId) =>
        println("Payment is through UPI")
        println(s"UPI ID: $upiId")

    }

  }

}

object Main {
  def main(args: Array[String]): Unit = {

    val cc = CreditCardType("53255534")
    val Upi = UpiPaymentType("account5@ybl")

    PaymentProcessor.processPayment(cc)
    PaymentProcessor.processPayment(Upi)

  }
}

