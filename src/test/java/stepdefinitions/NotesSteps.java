package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class NotesSteps {

    WebDriver driver;

    @Given("I open the notes page")
    public void i_open_the_notes_page() {
        System.out.println("Opening the notes page...");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testpages.eviltester.com/styled/apps/notes/simplenotes.html");
    }

    @When("I add multiple notes")
    public void i_add_multiple_notes() {
        System.out.println("Adding multiple simple notes...");
        String[][] notes = {
                {"Grocery", "Buy milk and bread"},
                {"Project X", "Meeting at 5 PM"},
                {"Weekend", "Go hiking"},
                {"API Key", "Keep it safe"},
                {"Book", "Read The Martian"},
                {"Car", "Change oil"},
                {"Feature Idea", "Add dark mode"},
                {"Quote", "Stay positive"},
                {"Pasta", "Boil water and add sauce"},
                {"Thoughts", "Call the dentist"}
        };

        for (String[] note : notes) {
            WebElement title = driver.findElement(By.id("note-title-input"));
            WebElement body = driver.findElement(By.id("note-details-input"));
            WebElement addButton = driver.findElement(By.id("add-note"));

            title.clear();
            body.clear();
            title.sendKeys(note[0]);
            body.sendKeys(note[1]);
            addButton.click();
        }
    }

    @Then("I should see them added successfully")
    public void i_should_see_them_added_successfully() {
        System.out.println("Checking if all notes are displayed...");

        List<WebElement> notesList = driver.findElements(By.className("note-in-list"));

        System.out.println("Found notes on page: " + notesList.size());
        Assert.assertEquals("Number of displayed notes should be 10", 10, notesList.size());

        System.out.println("All 10 notes are displayed successfully!");

        driver.quit();
    }
}
