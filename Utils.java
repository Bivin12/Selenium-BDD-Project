package resources;

import java.time.Duration;
import java.util.Random;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Utils {

	public static int RandomValue() {
		Random rand = new Random();
		// Generate random integers in range 0 to 1000000
		int rand_int1 = rand.nextInt(1000000);
		return rand_int1;

	}

	public static int Random() {
		Random rand = new Random();
		// Generate random integers in range 0 to 10000
		int rand_int2 = rand.nextInt(10000);
		return rand_int2;

	}

	public static void waitForSeconds(WebDriver driver, int seconds) throws InterruptedException {
		if (seconds > 5) {
			System.out.print("Waiting for " + seconds + " seconds...");
			waiter(seconds);
		} else {
			Thread.sleep(seconds * 1000);
		}
	}

	public static boolean waitForElementVisible(WebDriver driver, WebElement element, long seconds) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOf(element));
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public static boolean waitForElementClickable(WebDriver driver, WebElement element, long seconds) {

		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(element));
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}

	}
	
	public static void logMessage(){
	
	Logger log = LogManager.getLogger(Utils.class.getName());
	
	}

	public static void waiter(int seconds) throws InterruptedException {
		if (seconds == 0)
			return;
		Thread.sleep(1000);
		System.out.print(".");
		waiter(seconds - 1);

	}

}
