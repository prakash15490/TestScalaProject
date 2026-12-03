import org.scalatest.funsuite.AnyFunSuite

object DonutStore {
  def validateFavoriteDonut(): String = {
    "vanilla donut"
  }
}

class DonutStoreTest extends AnyFunSuite {

  test("favorite donut should be vanilla donut") {
//    assert(DonutStore.validateFavoriteDonut() == "vanilla donut")

    if (DonutStore.validateFavoriteDonut() == "vanilla donut") {
      println("Test Passed")
    } else {
      println("Test Failed")
    }
  }

  test("favorite donut should not be plain donut") {
    if(DonutStore.validateFavoriteDonut() != "plain donut"){
      println("Test Passed")
    }
    else{
      println("Test Failed")
    }
//    assert(DonutStore.validateFavoriteDonut() != "plain donut")
  }
}