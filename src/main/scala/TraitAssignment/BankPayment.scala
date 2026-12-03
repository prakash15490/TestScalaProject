package TraitAssignment

trait PaymentDetails {

  def makePayment(amount: Double): String

}

case class CreditCardInfo(cardNumber: String) extends PaymentDetails {
  def makePayment(amount: Double): String = {
    s"CreditCard Payment $amount success Successful"
  }
}

case class upiTransaction(upiNumber: String) extends PaymentDetails {
  override def makePayment(amount: Double): String = {
    s"UPI payment $amount success Successfully"
  }
}

object PaymentDetailProcessor {

  def processPayment(availableBalance: PaymentDetails): Unit = {
    availableBalance match {

      case CreditCardInfo(cardNumber) =>
        println(s"Credit Card Number: $cardNumber")

      case upiTransaction(upiId) =>
        println(s"UPI ID: $upiId")

    }

  }

}

object AccountInformation {
  def main(args: Array[String]): Unit = {
    val creditCard1 = CreditCardInfo("53255534")
    val phonePe = upiTransaction("account5@ybl")
    val masterCard = CreditCardInfo("78965412")
    val googlePay = upiTransaction("account6@oksbi")
    val visaCard = CreditCardInfo("45612378")

    PaymentDetailProcessor.processPayment(creditCard1)
    PaymentDetailProcessor.processPayment(phonePe)
    PaymentDetailProcessor.processPayment(masterCard)
    PaymentDetailProcessor.processPayment(googlePay)
    PaymentDetailProcessor.processPayment(visaCard)

  }
}

