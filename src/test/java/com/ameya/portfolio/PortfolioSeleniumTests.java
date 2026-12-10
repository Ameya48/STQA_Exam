package com.ameya.portfolio;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PortfolioSeleniumTests {

    private static final String BASE_URL = System.getProperty(
            "baseUrl",
            "https://portfolio-two-taupe-32hpsrfh8d.vercel.app/"
    );

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1440,900");
        // Uncomment for headless execution:
        // options.addArguments("--headless=new");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(BASE_URL);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("nav")));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @Order(1)
    @DisplayName("1. Verify Navigation Bar Links and Section Scrolling Functionality")
    void testNavigationBarLinksAndSectionScrolling() {
        String[] sectionIds = {"about", "skills", "projects", "achievements", "contact"};

        for (String id : sectionIds) {
            WebElement navLink = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("nav a[href='#" + id + "']")
            ));
            assertTrue(navLink.isDisplayed(), "Nav link for #" + id + " should be visible");

            navLink.click();

            // Wait for URL hash or section visibility
            wait.until(d -> d.getCurrentUrl().contains("#" + id)
                    || isElementInViewport(By.id(id)));

            WebElement section = driver.findElement(By.id(id));
            assertTrue(section.isDisplayed(), "Section #" + id + " should be displayed");
        }
    }

    @Test
    @Order(2)
    @DisplayName("2. Verify Project Category Filtering (ALL, FULL STACK, WEB, BLOCKCHAIN, SYSTEMS)")
    void testProjectCategoryFiltering() {
        WebElement projectsSection = driver.findElement(By.id("projects"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'start'});", projectsSection);

        String[] categories = {"ALL", "FULL STACK", "WEB", "BLOCKCHAIN", "SYSTEMS"};

        for (String category : categories) {
            WebElement filterBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//section[@id='projects']//button[normalize-space(.)='" + category + "']")
            ));
            scrollToAndClick(filterBtn);

            // Verify at least one project card or empty-state container renders cleanly without error
            List<WebElement> cards = driver.findElements(
                    By.cssSelector("#projects article, #projects [data-testid='project-card'], #projects .group")
            );
            assertFalse(cards.isEmpty(), "Projects should be rendered for category: " + category);
        }
    }

    @Test
    @Order(3)
    @DisplayName("3. Verify Flagship Project Tab Switching (METRICS / CODE CORE) and Case Study Modal Open/Close")
    void testFlagshipProjectTabSwitchingAndCaseStudyModal() {
        WebElement projectsSection = driver.findElement(By.id("projects"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'start'});", projectsSection);

        // Switch to CODE CORE tab
        WebElement codeCoreTab = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//section[@id='projects']//button[contains(normalize-space(.), 'CODE CORE')]")
        ));
        scrollToAndClick(codeCoreTab);

        // Switch back to METRICS tab
        WebElement metricsTab = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//section[@id='projects']//button[contains(normalize-space(.), 'METRICS')]")
        ));
        scrollToAndClick(metricsTab);

        // Open VIEW CASE STUDY modal
        WebElement caseStudyBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//section[@id='projects']//button[contains(normalize-space(.), 'VIEW CASE STUDY')]")
        ));
        scrollToAndClick(caseStudyBtn);

        // Verify modal is open (match dialog or modal close button, avoiding permanent .fixed.inset-0 background)
        WebElement modalCloseBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'fixed') and contains(@class,'inset-0')]//button[.//*[name()='svg'] or contains(translate(., 'abcdefghijklmnopqrstuvwxyz', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'), 'CLOSE')]")
        ));
        assertTrue(modalCloseBtn.isDisplayed(), "Case Study modal close button should be visible");

        // Close modal via close button
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", modalCloseBtn);
        wait.until(ExpectedConditions.invisibilityOf(modalCloseBtn));
    }

    @Test
    @Order(4)
    @DisplayName("4. Verify Resume Modal Viewer Open, Download Link, and Close Functionality")
    void testResumeModalViewerDownloadAndClose() {
        // Click Resume trigger in Navbar
        WebElement resumeTrigger = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//nav//button[contains(translate(normalize-space(.), 'abcdefghijklmnopqrstuvwxyz', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'), 'RESUME')]")
        ));
        resumeTrigger.click();

        // Verify iframe is present in ResumeModal
        WebElement iframe = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("iframe[src*='.pdf'], iframe")
        ));
        assertTrue(iframe.isDisplayed(), "Resume PDF iframe should be visible");

        // Verify OPEN FULL PAGE and DOWNLOAD PDF links
        WebElement openFullPageLink = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[contains(normalize-space(.), 'OPEN FULL PAGE')]")
        ));
        assertNotNull(openFullPageLink.getAttribute("href"), "OPEN FULL PAGE should have an href");

        WebElement downloadPdfLink = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//a[contains(normalize-space(.), 'DOWNLOAD PDF')]")
        ));
        assertNotNull(downloadPdfLink.getAttribute("href"), "DOWNLOAD PDF should have an href");

        // Close modal
        WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("[role='dialog'] button[aria-label*='Close' i], .fixed.inset-0 button")
        ));
        closeBtn.click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("iframe")));
    }

    @Test
    @Order(5)
    @DisplayName("5. Verify Contact Form Required Field Validation and Submission Confirmation")
    void testContactFormRequiredFieldValidationAndSubmission() {
        WebElement contactSection = driver.findElement(By.id("contact"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", contactSection);

        List<WebElement> formInputs = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.cssSelector("#contact form input")
        ));
        assertTrue(formInputs.size() >= 2, "Contact form should have at least name and email inputs");

        WebElement nameInput = formInputs.get(0);
        WebElement emailInput = driver.findElement(
                By.cssSelector("#contact form input[type='email'], #contact form input:nth-of-type(2)")
        );
        WebElement messageInput = driver.findElement(
                By.cssSelector("#contact form textarea")
        );
        WebElement submitBtn = driver.findElement(
                By.cssSelector("#contact form button[type='submit']")
        );

        // 1. Verify HTML5 required validation on empty submit
        scrollToAndClick(submitBtn);
        Boolean isNameValid = (Boolean) ((JavascriptExecutor) driver)
                .executeScript("return arguments[0].checkValidity();", nameInput);
        assertFalse(isNameValid, "Name field should fail validation when empty");

        // 2. Fill out the form
        nameInput.sendKeys("Ameya Test");
        emailInput.sendKeys("ameya.test@example.com");
        if (formInputs.size() >= 3) {
            formInputs.get(2).sendKeys("STQA Automated Test");
        }
        messageInput.sendKeys("Testing contact form submission confirmation.");

        // 3. Submit and verify confirmation state
        scrollToAndClick(submitBtn);
        WebElement confirmation = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//section[@id='contact']//*[contains(translate(., 'abcdefghijklmnopqrstuvwxyz', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'), 'SENT') or contains(translate(., 'abcdefghijklmnopqrstuvwxyz', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'), 'THANK') or contains(translate(., 'abcdefghijklmnopqrstuvwxyz', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'), 'CONFIRM')]")
        ));
        assertTrue(confirmation.isDisplayed(), "Submission confirmation should be displayed");
    }

    private void scrollToAndClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", element
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    private boolean isElementInViewport(By locator) {
        WebElement el = driver.findElement(locator);
        return (Boolean) ((JavascriptExecutor) driver).executeScript(
                "var r = arguments[0].getBoundingClientRect();" +
                "return r.top < window.innerHeight && r.bottom > 0;", el
        );
    }
}
