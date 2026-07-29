//object PalindromeRange {
//  def main(args: Array[String]): Unit = {
//////    val start = 1
//    val end = 200
//
//    println(s"Checking palindromes from $start to $end:")
//
//    for (i <- start to end) {
//      var num = i
//      var og = i
//      var rev = 0
//      var rem = 0
//
//      // Your logic to reverse the number
//      while (num != 0) {
//        rem = num % 10
//        rev = rev * 10 + rem
//        num = num / 10
//      }
//
//      // Check if original matches reversed
//      if (rev == og) {
//        println(s"$og is a Palindrome")
//      }
//    }
//  }
//}

//prime number
//object PrimeNumbers {
//  def isPrime(num: Int): Boolean = {
//    if (num <= 1) return false
//    for (i <- 2 until num) {
//      if (num % i == 0) return false
//    }
//    true
//  }
//
//  def main(args: Array[String]): Unit = {
//    val arr = Array(1, 3, 7, 9, 23, 44, 56, 78)
//
//    println("Prime Numbers:")
//    arr.filter(isPrime).foreach(x => print(x + " "))
//  }
//}

//palindram number
//object PalindromeNumbers {
//  def isPalindrome(num: Int): Boolean = {
//    val original = num
//    var n = num
//    var rev = 0
//
//    while (n > 0) {
//      rev = rev * 10 + n % 10
//      n = n / 10
//    }
//    original == rev
//  }
//
//  def main(args: Array[String]): Unit = {
//    val arr = Array(1, 3, 7, 9, 23, 44, 56, 78)
//
//    println("Palindrome Numbers:")
//    arr.filter(isPalindrome).foreach(x => print(x + " "))
//  }
//}

//

//object TuplePrint {
//  def main(args: Array[String]): Unit = {
//
//        val tup = (10, 20.5, "karthik", true)
//
//        println(tup)        // print full tuple
//        println(tup._1)     // 10
//        println(tup._2)     // 20.5
//        println(tup._3)     // karthik
//        println(tup._4)     // true
//      }
//    }

    //    val tup = (10, 20.5, "karthik", true)
    //    println(tup)
    //  }
    //}

//prime number
//    object PrimeNumbers {
//      def main(args: Array[String]): Unit = {
//        val arr = Array(1, 3, 7, 9, 23, 44, 56, 78)
//
//        for (num <- arr) {
//          var c = 0
//
//          for (j <- 1 to num) {
//            if (num % j == 0) {
//              c += 1
//            }
//          }
//
//          if (c == 2) {
//            println(num)
//          }
//        }
//      }
//    }

// palindrom

//object PalindromeNumbers {
//  def main(args: Array[String]): Unit = {
    //    val arr = Array(1, 3, 7, 9, 23, 44, 56, 78)
    //
    //    for (num <- arr) {
    //      var original = num
    //      var reversed = 0
    //
    //      while (original != 0) {
    //        val digit = original % 10
    //        reversed = reversed * 10 + digit
    //        original = original / 10
    //      }
    //
    //      if (num == reversed) {
    //        println(num)
    //      }
    //    }
    //  }
    //}

//
//    object apr20 {
//      def main(args: Array[String]): Unit = {

        //        val arr = Array(10, 20, 30, 40, 50, 60, 70)
        //        func1(arr)
        //
        //      }
        //
        //      def func1(arr: Array[Int]): Unit = {
        //
        //        arr.foreach(println)
        //
        //        arr(0) = 300
        //
        //        println("After modification:")
        //
        //        arr.foreach(println)
        //      }
        //    }
//
//        object ArithmeticExample {
//          def main(args: Array[String]): Unit = {
//            val a = 10
//            val b = 3
//
//            println((a + b))        // 13
//            println("Subtraction: " + (a - b))     // 7
//            println("Multiplication: " + (a * b))  // 30
//            println("Division: " + (a / b))        // 3
//            println("Modulus: " + (a % b))         // 1
//         }
//




//object ListExample {
//  def main(args: Array[String]): Unit = {
    // create list
    //    val numbers = List(1, 2, 3, 4, 5)

    // print the list
    //    print(numbers)
    //    println(numbers.head)   // first element
    //    println(numbers.tail)   // everything except first
    //    println(numbers(2))     // index access (0-based)
    //    println(1 :: numbers) // add at front
    //    println(numbers :+ 5) // add at end
    //    println(List(1, 2) ++ List(3, 4)) // combine
    //    //  }
    //}


    //        val numbers = List(1, 2, 3)
    //
    //        println("Map result: " + numbers.map(x => x * 2))
    //
    //        val nested = List(List(1, 2), List(3, 4))
    //        println("Flatten result: " + nested.flatten)
    //
    //        val a = List(1, 2, 3)
    //        val b = List("a", "b", "c")
    //        println("Zip result: " + a.zip(b))
    //      }
    //    }

//    val numbers = List(1, 2, 3, 4, 5)
//
//    val result = numbers.map(x => x * 2)
//
//    println(result)
//  }
//}

//        val nested = List(List(1, 2), List(3, 4))
//
//        println(nested.flatten)
//      }
//    }

//
//    object StudentResultApp {
//      def main(args: Array[String]): Unit = {
//
//        val students = List(
//          ("Arjun", 85),
//          ("Kiran", 45),
//          ("Meena", 72),
//          ("Ravi", 30)
//        )
//
//        for ((name, marks) <- students) {
//
//          val status = if (marks >= 50) {
//            "Pass"
//          } else {
//            "Fail"
//          }
//
//          println(s"Student: $name, Marks: $marks, Result: $status")
//        }
//      }
//    }

//object NumberPattern {
//  def main(args: Array[String]): Unit = {
//    var num = 1
//
//    for (i <- 1 to 5) {          // rows
//      for (j <- 1 to i) {        // columns
//        print(num + " ")
//        num += 1
//      }
//      println()                  // next line
//    }
//  }
//}


//import org.apache.spark.SparkContext
//import org.apache.spark.SparkConf
//
//object TopWord {
//  def main(args: Array[String]): Unit = {
//
//    val conf = new SparkConf()
//      .setAppName("karthik")
//      .setMaster("local[4]")
//
//    val sc = new SparkContext(conf)
//
//    val rdd1 = sc.textFile("C:/Users/santh/Desktop/may3.txt")
//
//    val rdd2 = rdd1.flatMap(x => x.split(" "))
//
//    val rdd3 = rdd2.map(x => (x, 1))
//
//    val rdd4 = rdd3.reduceByKey((x, y) => x + y)
//
//    val rdd5 = rdd4.sortBy(x => x._2, ascending = false)
//
//    rdd5.take(1).foreach(println)
//
//
//  }
//}
//


import org.apache.spark.sql.SparkSession
import org.apache.spark.storage.StorageLevel

object RDDAllExamples {

  def main(args: Array[String]): Unit = {

    // Create Spark Session
    val spark = SparkSession.builder()
      .appName("RDD All Examples")
      .master("local[*]")
      .getOrCreate()

    // Spark Context
    val sc = spark.sparkContext

    println("===== CREATE RDD =====")

    val rdd = sc.parallelize(List(1,2,3,4,5,6,7,8,9,10))

    rdd.collect().foreach(println)

    // ----------------------------------------------------
    println("\n===== MAP =====")

    val mapRDD = rdd.map(x => x * 2)

    mapRDD.collect().foreach(println)

    // ----------------------------------------------------
    println("\n===== FILTER =====")

    val filterRDD = rdd.filter(x => x % 2 == 0)

    filterRDD.collect().foreach(println)

    // ----------------------------------------------------
    println("\n===== FLATMAP =====")

    val textRDD = sc.parallelize(List(
      "spark scala",
      "big data"
    ))

    val flatRDD = textRDD.flatMap(x => x.split(" "))

    flatRDD.collect().foreach(println)

    // ----------------------------------------------------
    println("\n===== DISTINCT =====")

    val distinctRDD = sc.parallelize(List(1,1,2,2,3,4,4))

    distinctRDD.distinct().collect().foreach(println)

    // ----------------------------------------------------
    println("\n===== REDUCE =====")

    val sum = rdd.reduce((x,y) => x + y)

    println("Sum = " + sum)

    // ----------------------------------------------------
    println("\n===== REDUCE BY KEY =====")

    val pairRDD = sc.parallelize(List(
      ("spark",1),
      ("hadoop",1),
      ("spark",2),
      ("scala",1),
      ("scala",2)
    ))

    val reduceByKeyRDD = pairRDD.reduceByKey((x,y) => x + y)

    reduceByKeyRDD.collect().foreach(println)

    // ----------------------------------------------------
    println("\n===== UNION =====")

    val rdd1 = sc.parallelize(List(1,2,3))
    val rdd2 = sc.parallelize(List(3,4,5))

    rdd1.union(rdd2).collect().foreach(println)

    // ----------------------------------------------------
    println("\n===== INTERSECTION =====")

    rdd1.intersection(rdd2).collect().foreach(println)

    // ----------------------------------------------------
    println("\n===== SUBTRACT =====")

    rdd1.subtract(rdd2).collect().foreach(println)

    // ----------------------------------------------------
    println("\n===== CARTESIAN =====")

    rdd1.cartesian(rdd2).collect().foreach(println)

    // ----------------------------------------------------
    println("\n===== REPARTITION =====")

    println("Before repartition : " + rdd.getNumPartitions)

    val repartRDD = rdd.repartition(4)

    println("After repartition : " + repartRDD.getNumPartitions)

    // ----------------------------------------------------
    println("\n===== COALESCE =====")

    val coalRDD = repartRDD.coalesce(2)

    println("After coalesce : " + coalRDD.getNumPartitions)

    // ----------------------------------------------------
    println("\n===== CACHE =====")

    rdd.cache()

    println(rdd.count())

  }
}
