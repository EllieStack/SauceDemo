import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class loginTest extends BaseTest {

    @Test
    public void CheckSuccess(){
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        String title = driver.findElement(By.className("title")).getText();
        Assert.assertEquals(title, "Products");
    }

    @Test
    public void CheckLoginWithEmptyPassword(){
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("login-button")).click();
        String title = driver.findElement(By.xpath("//div[@class='error-message-container error']")).getText();
        Assert.assertEquals(title, "Epic sadface: Password is required");
    }

    @Test
    public void CheckLoginWithEmptyLogin(){
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        String title = driver.findElement(By.xpath("//div[@class='error-message-container error']")).getText();
        Assert.assertEquals(title, "Epic sadface: Username is required");
    }

    @Test
    public void CheckLoginWithEmptyName(){
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("login-button")).click();
        String title = driver.findElement(By.xpath("//div[@class='error-message-container error']")).getText();
        Assert.assertEquals(title, "Epic sadface: Username is required");
    }
}
