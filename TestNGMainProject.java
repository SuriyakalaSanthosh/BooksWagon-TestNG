package BooksWagonProject;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class TestNGMainProject {
	WebDriver d;
	  @BeforeSuite
	  public void SelectArtAndFilmPhotography() {
		  d = new ChromeDriver();
		  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  d.manage().window().maximize();
		  d.get("https://www.bookswagon.com/");
		  d.findElement(By.className("closeghana")).click();
		  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  d.findElement(By.cssSelector("a.desktopdropdowninit")).click();
		  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  d.findElement(By.xpath("//*[@id=\"aspnetForm\"]/div[9]/ul/li[1]/a")).click();
		  System.out.println("before suite");
	  }
	  
	  @BeforeClass
	  public void SelectArtForms() {
		  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  d.findElement(By.id("7")).click();
		  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  WebElement e = d.findElement(By.id("ddlSort"));
		  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		  Select s =new Select(e);
		  s.selectByIndex(1);  
		  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  d.findElement(By.id("27")).click();
		  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		  System.out.println("Before class");
	  }
	  
	  @Test
	  public void SelectProduct() {
		  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		  d.findElement(By.linkText("The Beauty of Everyday Things")).click();
		  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		  Actions a = new Actions(d);
		  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		  a.scrollByAmount(0, 1100).perform();
		  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		  List<WebElement> e1 = d.findElements(By.xpath("//*[@id=\"bookdetail\"]/div[2]"));
		  for(WebElement i:e1)
		  {
			  System.out.println("Product details are :" +i.getText());
		  }
		  a.scrollByAmount(0, -1100).perform();
		  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		  System.out.println("Test");
	  }
	  
	  @AfterClass
	  public void ChooseABookJava() {
		  d.findElement(By.xpath("//*[@id=\"ctl00_li1\"]/a")).click();
		  d.findElement(By.id("ctl00_imglogo")).click();
		  d.findElement(By.id("inputbar")).sendKeys("Java" +Keys.ENTER);
		  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  d.findElement(By.linkText("Java for Dummies")).click();
		  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		  d.findElement(By.id("ctl00_imglogo")).click();
		  d.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  System.out.println("After Class");
	  }	  
	
	  @AfterSuite
	  public void close() throws InterruptedException { 
		  Thread.sleep(3000);
		  d.quit();
		  System.out.println("AfterSuite");
	  }
}
 