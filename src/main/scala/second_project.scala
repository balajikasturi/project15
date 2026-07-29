//import org.apache.spark.sql.SparkSession
//import org.apache.spark.sql.expressions.Window
//import org.apache.spark.sql.functions.{abs, add_months, avg, base64, broadcast, ceil, coalesce, col, count, current_date, current_timestamp, date_add, date_format, date_sub, datediff, dayofmonth, dayofweek, dense_rank, desc, floor, format_string, instr, lag, lead, lit, lpad, ltrim, max, month, months_between, pow, rand, randn, rank, regexp_extract, round, row_number, rpad, rtrim, sqrt, substring, substring_index, sum, to_date, to_timestamp, translate, trim, trunc, unbase64, upper, weekofyear, when, year}
//
////object second_project {
////
////  def main(args: Array[String]): Unit = {
////
////
////    // Top inverted triangle
////    var num = 15
////    for (i <- 5 to 1 by -1) {
////      for (j <- 1 to i) {
////        print(num + " ")
////        num -= 1
////      }
////      println()
////    }
////
////    // Bottom normal triangle
////    for (i <- 2 to 5) {
////      for (j <- 1 to i) {
////        print(i + " ")
////      }
////      println()
////    }
////  }
////}
////
//
//
//
//
//
//
//
//      //    //    1stway
////
////    val spark = SparkSession.builder()
////      .appName("spark-program")
////      .master("local[1]")
////      .getOrCreate()
////
////
////    //    val ddlschema="id Int,name String,salary Int,city String"
////
////
////    val df=spark.read
////      .format("csv")
////      .option("header",true)
////      .option("path","G:/info.csv")
////      .load()
////
////df.show()
//
////    }}
//
////
//
//import org.apache.spark.sql.SparkSession
//
////object SimpleRDD {
////
////  def main(args: Array[String]): Unit = {
////
////    val spark = SparkSession.builder()
////      .master("local[*]")
////      .appName("RDD Example")
////      .getOrCreate()
////
////    val sc = spark.sparkContext
////
////    // Create RDD with 4 partitions
////    val rdd = sc.parallelize(1 to 8, 4)
////
////    // Print partitions
////    rdd.glom().collect().zipWithIndex.foreach {
////      case (data, index) =>
////        println(s"Partition ${index + 1}: ${data.mkString(", ")}")
////    }
////
////  }
////}
//
//
////import org.apache.spark.sql.SparkSession
////
////object SplitExample {
////
////  def main(args: Array[String]): Unit = {
////
////    val spark = SparkSession.builder()
////      .master("local[*]")
////      .appName("Split Example")
////      .getOrCreate()
////
////    val sc = spark.sparkContext
////
////    // Employee data
////    val rdd = sc.parallelize(List(
////      "Balaji,HCL,5000,Chennai,Developer"
////    ))
////
////    // Split data using comma
////    val result = rdd.map(x => x.split(","))
////
////    // Print output
////    result.collect().foreach(x => println(x.mkString(" | ")))
////  }
////}
//
//
//
//
////import org.apache.spark.sql.SparkSession
////
////object MapExample {
////
////  def main(args: Array[String]): Unit = {
////
////    val spark = SparkSession.builder()
////      .master("local[*]")
////      .appName("Map Example")
////      .getOrCreate()
////
////    val sc = spark.sparkContext
////
////    // Input data
////    val rdd1 = sc.parallelize(List(
////      "Balaji,HCL,5000,Chennai,Developer"
////    ))
////
////    // Split data
////    val rdd2 = rdd1.map(x => x.split(","))
////
////    // Convert to key-value pair
////    val rdd3 = rdd2.map(x => (x(1), x(2).toInt))
////
////    // Print output
////    rdd3.collect().foreach(println)
////
////
////  }
////}
//
//
////import org.apache.spark.sql.SparkSession
////
////object FlatMapExample {
////
////  def main(args: Array[String]): Unit = {
////
////    val spark = SparkSession.builder()
////      .master("local[*]")
////      .appName("FlatMap Example")
////      .getOrCreate()
////
////    val sc = spark.sparkContext
////
////    // Input data
////    val rdd1 = sc.parallelize(List(
////      "Balaji,HCL,5000,Chennai,Developer"
////    ))
////
////    // flatMap example
////    val rdd2 = rdd1.flatMap(x => x.split(","))
////
////    // Print output
////    rdd2.collect().foreach(println)
////
////    spark.stop()
////  }
////}
//
//
//
//
//
//import org.apache.spark.sql.SparkSession
//
//object ReduceByKeyExample {
//
//  def main(args: Array[String]): Unit = {
//
//    val spark = SparkSession.builder()
//      .master("local[*]")
//      .appName("ReduceByKey Example")
//      .getOrCreate()
//
//    val sc = spark.sparkContext
//
//    // Input data
//    val rdd1 = sc.parallelize(List(
//      "Balaji,HCL,5000,Chennai,Developer",
//      "Ravi,HCL,3000,Mumbai,Tester",
//      "John,TCS,4000,Pune,Developer"
//    ))
//
//    // Step 1: Split data
//    val rdd2 = rdd1.map(x => x.split(","))
//
//    // Step 2: Create (Company, Salary) pair
//    val rdd3 = rdd2.map(x => (x(1), x(2).toInt))
//
//    // Step 3: Reduce by key (sum salary per company)
//    val rdd4 = rdd3.reduceByKey(_ + _)
//
//    // Print result
//    rdd4.collect().foreach(println)
//
//  }
//}



//// code for read csv and print normal method
//
//import org.apache.spark.sql.SparkSession
//import org.apache.spark.sql.types._
//import org.apache.spark.sql.functions._
//
//object balajidemo {
//
//  def main(args: Array[String]): Unit = {
//
//    val spark = SparkSession.builder()
//      .appName("spark-program")
//      .master("local[*]")
//      .getOrCreate()
//
//    // DDL Schema
//    val ddlschema = "id Int,name String,salary Int,city String"
//
//    // Programmatic Schema
//    val pgschema = StructType(List(
//      StructField("id", IntegerType, true),
//      StructField("name", StringType, true),
//      StructField("salary", IntegerType, true),
//      StructField("city", StringType, true)
//    ))
//
//    try {
//
//      val df = spark.read
//        .format("csv")
//        .option("header", "true")
//        .schema(ddlschema)
//        .option("path", "C:/Users/santh/Downloads/details-2026-04-05.csv")
//        .load()
//
//      df.select(
//        col("id"),
//        col("name"),
//        col("salary"),
//        col("city"),
//        when(col("salary") > 1000, "RICH")
//          .otherwise("POOR")
//          .alias("status")
//      ).show()
//
//    }
//    catch {
//
//      case ex: Exception =>
//        println("Exception occurred")
//        println(ex.getMessage)
//
//    }
//    finally {
//
//      println("I am finally block")
//
//    }
//
//
//  }
//}

// practice for spark sql
//
//import org.apache.spark.sql.SparkSession
//import org.apache.spark.sql.types._
//import org.apache.spark.sql.functions._
//
//object balajidemo {
//
//  def main(args: Array[String]): Unit = {
//
//    // Create Spark Session
//    val spark = SparkSession.builder()
//      .appName("spark-program")
//      .master("local[*]")
//      .getOrCreate()
//
//    // DDL Schema
//    val ddlschema = "id int,name string,salary int,city string"
//
//    // Programmatic Schema
//    val pgschema = StructType(List(
//      StructField("id", IntegerType, true),
//      StructField("name", StringType, true),
//      StructField("salary", IntegerType, true),
//      StructField("city", StringType, true)
//    ))
//
//    try {
//
//      // Read CSV File
//      val df = spark.read
//        .format("csv")
//        .option("header", "true")
//        .schema(pgschema)
//        .option("path",  "C:/Users/santh/Downloads/details-2026-04-05.csv")
//        .load()
//
//      // DataFrame API
//      df.select(
//        col("id"),
//        col("name"),
//        col("salary"),
//        col("city"),
//        when(col("salary") > 1000, "RICH")
//          .otherwise("POOR")
//          .alias("status")
//      ).show()
//
//      // Create Temp View
//      df.createOrReplaceTempView("karthik")
//
//      // Spark SQL
//      spark.sql(
//        """
//          SELECT
//            id,
//            name,
//            salary,
//            city,
//            CASE
//              WHEN salary > 1000 THEN 'RICH'
//              ELSE 'POOR'
//            END AS status
//          FROM karthik
//        """
//      ).show()
//
//    }
//    catch {
//
//      case e: Exception =>
//        println(e.getMessage)
//
//    }
//    finally {
//
//      println("I am finally")
//
//    }
//
//  }
//}



// exception using write code//

//import org.apache.spark.sql.SparkSession
//import org.apache.spark.sql.types._
//import org.apache.spark.sql.functions._
//
//object demordd{
//
//  def main(args: Array[String]): Unit = {
//
//    // Create Spark Session
//    val spark = SparkSession.builder()
//      .appName("spark-program")
//      .master("local[*]")
//      .getOrCreate()
//
//    // DDL Schema
//    val ddlschema = "id int,name string,salary int,city string"
//
//    // Programmatic Schema
//    val pgschema = StructType(List(
//      StructField("id", IntegerType, true),
//      StructField("name", StringType, true),
//      StructField("salary", IntegerType, true),
//      StructField("city", StringType, true)
//    ))
//
//    try {
//
//      // Read CSV File
//      val df = spark.read
//        .format("csv")
//        .option("header", "true")
//        .schema(pgschema)
//        .option("path", "C:/Users/santh/Downloads/details-2026-04-05.csv")
//        .load()
//
//      // DataFrame API
//      df.select(
//        col("id"),
//        col("name"),
//        col("salary"),
//        col("city"),
//        when(col("salary") > 1000, "RICH")
//          .otherwise("POOR")
//          .alias("status")
//      ).show()
//
//      // Function
//      def status(df: org.apache.spark.sql.DataFrame) = {
//
//        df.createOrReplaceTempView("karthik")
//
//        spark.sql(
//          """
//            SELECT
//              id,
//              name,
//              salary,
//              city,
//              CASE
//                WHEN salary > 1000 THEN 'RICH'
//                ELSE 'POOR'
//              END AS status
//            FROM karthik
//          """
//        )
//      }
//
//      // Function Call
//      status(df).show()
//
//    }
//    catch {
//
//      case e: Exception =>
//        println(e.getMessage)
//
//    }
//    finally {
//
//      println("I am finally")
//
//    }
//
//  }
//}
//
//
//

object EvenOdd {
  def main(args: Array[String]): Unit = {
    val num = scala.io.StdIn.readInt()

    if (num % 2 == 0)
      println("Even Number")
    else
      println("Odd Number")
  }
}
