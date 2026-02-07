import io.restassured.RestAssured;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

// Reporting Imports
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

public class RouteReadyTests {

    // 1. Initialize the Report Engine
    ExtentReports extent = new ExtentReports();
    ExtentSparkReporter spark = new ExtentSparkReporter("RouteReadyReport.html");

    @BeforeSuite
    public void setupReport() {
        extent.attachReporter(spark);
    }

    @AfterSuite
    public void saveReport() {
        // This command "writes" the final report to your folder
        extent.flush();
    }

    @Test
    public void testCreateNewPost() {
        // 2. Create a entry in the report for this test
        ExtentTest test = extent.createTest("Create New Post Verification");

        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        test.info("Connecting to: " + RestAssured.baseURI);

        String requestBody = "{" +
                "  \"title\": \"Learning API Testing\"," +
                "  \"body\": \"I am building RouteReady!\"," +
                "  \"userId\": 1" +
                "}";

        test.info("Sending request body: " + requestBody);

        given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("/posts")
                .then()
                .statusCode(201)
                .body("title", equalTo("Learning API Testing"))
                .log().all();

        // 3. Log a pass status in the report
        test.pass("Post created successfully with status code 201");
    }

    @Test
    public void testDeletePost() {
        // 2. Create a entry in the report for this test
        ExtentTest test = extent.createTest("Delete Post Verification");

        test.info("Targeting post ID: 1 for deletion");

        given()
                .baseUri("https://jsonplaceholder.typicode.com")
                .when()
                .delete("/posts/1")
                .then()
                .statusCode(200)
                .log().all();

        // 3. Log a pass status in the report
        test.pass("Post deleted successfully. Server returned status 200.");
        System.out.println("RouteReady: Post deleted successfully!");
    }
}