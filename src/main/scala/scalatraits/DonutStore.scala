package scalatraits

class DonutStore {
   def favoriteDonut(): String = {
    "vanilla donut"
  }
}

  object ScalaTest {
    def main(args: Array[String]): Unit = {
      val donut = new DonutStore()

      assert(donut.favoriteDonut() == "vanilla donut")

      assert(donut.favoriteDonut() != "Plain donut")

      println("All test case passed")
    }
  }


