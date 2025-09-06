import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class BankingTest {

    @Test
    public void testDeposit() {
        // buka browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        try {
            // buka website
            driver.get("https://www.globalsqa.com/angularJs-protractor/BankingProject/");
            System.out.println("Buka halaman Banking Project");

            // klik tombol Customer Login
            WebElement customerLoginBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(By.cssSelector("button[ng-click='customer()']"))
            );
            customerLoginBtn.click();
            System.out.println("Klik Customer Login");

            // pilih dropdown Your Name
            WebElement selectName = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("userSelect"))
            );
            new Select(selectName).selectByVisibleText("Hermoine Granger");
            System.out.println("Pilih nama Hermoine Granger");

            // klik tombol Login
            driver.findElement(By.cssSelector("button.btn.btn-default[type='submit']")).click();
            System.out.println("Klik tombol Login");

            // klik tombol Deposit
            WebElement depositButton = wait.until(
                    ExpectedConditions.elementToBeClickable(By.cssSelector("button[ng-click='deposit()']"))
            );
            depositButton.click();
            System.out.println("Klik tombol Deposit");

            //dapetin initial balance
            WebElement initialBalanceElement = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("(//strong[@class='ng-binding'])[2]"))
            );
            int initialBalance = Integer.parseInt(initialBalanceElement.getText());
            System.out.println("Balance awal = " + initialBalance);

            // input deposit amount
            int amount = 1000;
            WebElement amountInput = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='amount']"))
            );

// isi jumlah deposit
            amountInput.sendKeys(String.valueOf(amount));
            System.out.println("Input jumlah deposit = " + amount);


            // klik submit Deposit
            driver.findElement(By.cssSelector("button.btn.btn-default[type='submit']")).click();
            System.out.println("Klik tombol Submit Deposit");

            // ambil pesan sukses
            WebElement successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@ng-show='message']")));
            String msgText = successMsg.getText();
            Assert.assertEquals(msgText, "Deposit Successful");
            System.out.println("Pesan sukses = " + msgText);

            // ambil balance setelah deposit
            WebElement balanceElement = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("(//strong[@class='ng-binding'])[2]"))
            );

            String balanceText = balanceElement.getText();
            int balance = Integer.parseInt(balanceText);
            Assert.assertEquals(balance, initialBalance + amount);
            System.out.println("Balance setelah deposit = " + balance);

        } finally {
            driver.quit();
            System.out.println("Browser ditutup");
        }
    }
}
