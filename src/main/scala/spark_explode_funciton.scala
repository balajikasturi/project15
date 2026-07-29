import org.apache.spark.sql.SparkSession
import org.apache.spark.sql.functions._

object ExplodeExample22 {

  def main(args: Array[String]): Unit = {

    val spark = SparkSession.builder()
      .appName("Explode Example")
      .master("local[*]")
      .getOrCreate()

    import spark.implicits._

    // Sample Data
    val data = Seq(
      (1, Seq("Laptop", "Mouse", "Keyboard")),
      (2, Seq("Mobile", "Headphones"))
    )

    // Create DataFrame
    val df = data.toDF("id", "products")

    println("Original Data")
    df.show(false)

    // Explode Array
    val result = df.select(
      $"id",
      explode($"products").as("product")
    )

    println("After Explode")
    result.show(false)

    spark.stop()
  }
}