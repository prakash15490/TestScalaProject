package TupleAndStreamAssignment

object TuplesFunction {

  private def analyze(name: String): Unit = {

    val characterCount = name.length
    println(s"Character Count : $characterCount")

    val wordCount = name.split(" ").length
    println(s"Word Count : $wordCount")

    val vowelsCount = name.count(vowels => "aeiou".contains(vowels))
    println(s"Vowels Count : $vowelsCount")

    val upperCaseText = name.toUpperCase
    println(s"Upper Case Text : $upperCaseText")
    println("------------------------------")

  }


  def main(args: Array[String]): Unit = {

    val scala = List("Java", "Scala", "selenium", "python", "Javascript")
    scala.foreach(analyze)

    val longestWord = scala.maxBy(_.length)
    println(s"Longest Word : $longestWord")
    println("--------------------------------")

  }
}

