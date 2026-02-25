package Calendar.DatePicker;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CalendarTestOptimized {

	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-handle-calendar-in-selenium.html");

		driver.findElement(By.id("datepicker")).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.className("ui-datepicker-calendar")));

		selectDate("14", "November", "2025");

	}

	public static String[] getMonthYear(String monthYearValue) {

		return monthYearValue.split(" ");

	}

	public static void selectDate(String exDay, String exMonth, String exYear) {

		if (exMonth.equals("February") && Integer.parseInt(exDay) > 29) {

			System.out.println("Wrong Date:" + exMonth + ":" + exDay);
			return;
		}

		if (Integer.parseInt(exDay) > 31) {

			System.out.println("Wrong Date:" + exMonth + ":" + exDay);
			return;
		}

		String monthYearValue = driver.findElement(By.className("ui-datepicker-title")).getText();
		System.out.println(monthYearValue); // December 2025

		while (!(getMonthYear(monthYearValue)[0].equals(exMonth) && getMonthYear(monthYearValue)[1].equals(exYear))) {

			driver.findElement(By.xpath("//a[@title='Next']")).click();

			//driver.findElement(By.xpath("//a[@title='Prev']")).click();

			monthYearValue = driver.findElement(By.className("ui-datepicker-title")).getText();

		}

		driver.findElement(By.xpath("//a[text()='" + exDay + "']")).click();

		driver.quit();

	}

}
