package scalaCaseClassAssignment

case class Order(orderId: Int, customerId: Int, amount: Double, status: String)

object CustomerDetails {
  def main(args: Array[String]): Unit = {

    val customerData = List(

      Order(101, 201, 10000.00, "completed"),
      Order(102, 202, 1000.0, "cancelled"),
      Order(103, 203, 5000.0, "completed"),
      Order(104, 204, 7500.00, "completed"),
      Order(105, 205, 8000.0, "cancelled"),
      Order(106, 206, 40000.0, "cancelled"),
      Order(107, 207, 35000.0, "completed"),
      Order(108, 208, 6500.0, "cancelled"),
      Order(109, 209, 100000.0, "completed"),
      Order(1010, 2010, 90000.0, "completed"),
      Order(1011, 2011, 95000.0, "completed"),
      Order(1012, 2012, 30000.0, "cancelled"),
      Order(1013, 2013, 7000.0, "completed"),
      Order(1014, 2014, 80000.0, "completed"),
      Order(1015, 2015, 60000.0, "cancelled"),
      Order(106, 2016, 100000.0, "completed"),
      Order(1017, 2017, 2500.0, "cancelled"),
      Order(1018, 2018, 4000.0, "cancelled"),
      Order(1019, 2019, 200000.0, "completed"),
      Order(1020, 2020, 85000.0, "completed")
    )
    val completedData = customerData.filter(_.status == "completed")

    println("\nCompleted Order: " + completedData)

    val cancelledData = customerData.filter(_.status == "cancelled")

    println("\nCancelled Order : " + cancelledData)


    val completedOrdersTotalRevenue = customerData.filter(_.status.equalsIgnoreCase("completed")).map(_.amount).sum
    println("\nCompleted Orders Total Revenue : " + completedOrdersTotalRevenue)

    val spentMostMoney = customerData.maxBy(_.amount)
    println("\nSpent The Most Money : " + spentMostMoney)

    val HighestValueIOrders = customerData.sortBy(_.amount).reverse.take(5)
    println("\nFive Highest Value Orders : " + HighestValueIOrders)


    val totalCompletedOrderAmount = customerData
      .filter(_.status.equalsIgnoreCase("completed"))
      .groupBy(_.customerId)
      .map { case (customerId, customerData) =>
        (customerId, customerData.map(_.amount).sum)
      }
      .filter(_._2 > 100000)

    println("\nTotal Completed Order Amount Greater Than 1,00,000 : " + totalCompletedOrderAmount)

    val orderByCustomer = customerData.groupBy(_.customerId)
    println("\nOrder By Customer:" + orderByCustomer)

  }

}




