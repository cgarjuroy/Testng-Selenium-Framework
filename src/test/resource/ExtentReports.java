import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReports implements ITestListener{
	ExtentSparkReporter spark;
	ExtentReporter reporter;
	//Extent extent;
	  public void onTestStart(ITestResult result) {
		  }

	  public void onTestSuccess(ITestResult result) {
		  }
	  
	  public void onTestFailure(ITestResult result) {
		  }

	  public void onTestSkipped(ITestResult result) {
		    
		  }

	  public void onTestFailedWithTimeout(ITestResult result) {
		    onTestFailure(result);
		  }

	  public void onStart(ITestContext context) {

		  }

	  public void onFinish(ITestContext context) {

		  }
}
