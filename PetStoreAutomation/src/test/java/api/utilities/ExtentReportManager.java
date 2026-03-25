
package api.utilities;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportManager implements ITestListener {

    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    public ExtentTest test;

    String reportName;

    public void onStart(ITestContext testContext) {

        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
        reportName = "Test-Report-" + timeStamp + ".html";

        sparkReporter = new ExtentSparkReporter("./reports/" + reportName);

        sparkReporter.config().setDocumentTitle("RestAssuredAutomationReport");
        sparkReporter.config().setReportName("Rest Assured API Testing");
        sparkReporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        extent.setSystemInfo("Application", "Pest Store User API");
        extent.setSystemInfo("Operating System", System.getProperty("os.name"));
        extent.setSystemInfo("Module", "User Management");
        extent.setSystemInfo("User Name", System.getProperty("user.name"));
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("User", "PawanDange");
    }

    public void onTestSuccess(ITestResult result) {

        test = extent.createTest(result.getName());
        test.pass("Test Case PASSED is: " + result.getName());
    }

    public void onTestFailure(ITestResult result) {

        test = extent.createTest(result.getName());
        test.fail("Test Case FAILED is: " + result.getName());
        test.fail("Test Case FAILED cause is: " + result.getThrowable());
    }

    public void onTestSkipped(ITestResult result) {

        test = extent.createTest(result.getName());
        test.skip("Test Case SKIPPED is: " + result.getName());
    }

    public void onFinish(ITestContext context) {

        extent.flush();

        String path = System.getProperty("user.dir") + "/reports/" + reportName;
        File file = new File(path);

        try {
            java.awt.Desktop.getDesktop().browse(file.toURI());
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}