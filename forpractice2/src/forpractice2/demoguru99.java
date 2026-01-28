package forpractice2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demoguru99 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver;
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/newtours/");
		driver.findElement(By.xpath("/html/body/div[2]/table/tbody/tr/td[2]/table/tbody/tr[2]/td/table/tbody/tr/td[2]/a")).click();
		driver.findElement(By.name("firstName")).sendKeys("Rutvi");
		driver.findElement(By.name("lastName")).sendKeys("Shah");
		driver.findElement(By.name("phone")).sendKeys("1234768900");
		driver.findElement(By.name("userName")).sendKeys("user1@test.com ");
		driver.findElement(By.name("address1")).sendKeys("prhladnagar");
		driver.findElement(By.name("city")).sendKeys("Ahmedabad");
		driver.findElement(By.name("state")).sendKeys("Ahmedabad");
		driver.findElement(By.name("postalCode")).sendKeys("13245678");
		driver.findElement(By.id("email")).sendKeys("\"user1@test.com \"");
		driver.findElement(By.name("password")).sendKeys("user1");
		driver.findElement(By.name("confirmPassword")).sendKeys("user1");
		driver.findElement(By.name("submit")).click();
		driver.findElement(By.xpath("/html/body/div[2]/table/tbody/tr/td[2]/table/tbody/tr[4]/td/table/tbody/tr/td[2]/table/tbody/tr[3]/td/p[2]/font/a")).click();
		driver.findElement(By.name("userName")).sendKeys("user1@test.com ");
		driver.findElement(By.name("password")).sendKeys("user1");
		driver.findElement(By.name("submit")).click();
		driver.findElement(By.xpath("/html/body/div[2]/table/tbody/tr/td[2]/table/tbody/tr[2]/td/table/tbody/tr/td[1]/a")).click();
		
		
		
		
		
		

	}

}
