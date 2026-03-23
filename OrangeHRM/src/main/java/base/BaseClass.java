package base;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import Utils.ExtentManager;

public class BaseClass {

	public WebDriver driver = null;
	public Properties prop = null;
	public ExtentTest logger;

	@BeforeMethod
	public void InIt(Method method) {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		prop = new Properties();
		try (FileInputStream fStream = new FileInputStream(
				System.getProperty("user.dir") + "/src/test/resources/orange_hrm.properties")) {
			prop.load(fStream);

		} catch (Exception e) {

			e.printStackTrace();
		}

		logger = ExtentManager.getReportInstance().createTest(method.getName());

	}

	@AfterMethod
	public void tearDown(ITestResult result) {

		if (result.getStatus() == ITestResult.FAILURE) {
			logger.fail(result.getThrowable());
		} else if (result.getStatus() == ITestResult.SUCCESS) {
			logger.pass("Test Passed");
		}

		driver.quit();
		ExtentManager.getReportInstance().flush();
	}

	/************** Reporting Failure method *************/

	public void reportFail(String reportString) {
		logger.log(Status.FAIL, reportString);
		try {
			takeScreenShotOnFailure();
		} catch (IOException e) {

			e.printStackTrace();
		}
		Assert.fail(reportString);

	}

	/************** Report pass *************/

	public void reportPass(String reportString) {
		logger.log(Status.PASS, reportString);

	}

	/************** ScreenShot Method *************/

	public void takeScreenShotOnFailure() throws IOException {

		Date currentDate = new Date();

		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");
		String formattedDate = dateFormat.format(currentDate);

		String screenshotFile = formattedDate + ".png";

		File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		String destination = ExtentManager.screenShotPath + "\\" + screenshotFile;

		FileUtils.copyFile(srcFile, new File(destination));

		String ScreenshotPath = "screenshots/" + screenshotFile;

		logger.fail("Test Failed", MediaEntityBuilder.createScreenCaptureFromPath(ScreenshotPath).build());
	}

}
