package scalaCaseClassAssignment

case class ProductManagement(id: Int,name: String, price: Double) {

}

object test {

  def main(args: Array[String]): Unit = {
    val productDetails =  List (

      ProductManagement(1,"Hp",5000),
      ProductManagement(2,"Dell",7000),
      ProductManagement(3,"Apple",8000),
      ProductManagement(4,"Lenovo",1000),
      ProductManagement(5,"Linux",500),
    ).filter(_.price > 1000)

println(productDetails)
  }

}
