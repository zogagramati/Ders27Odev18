package stepdefinitions;

import io.cucumber.java.en.*;
import pages.ButtonsPage;
import pages.ElementsPage;


public class ClickButtonSteps {

    private final ElementsPage elementsPage = new ElementsPage();
    private final ButtonsPage buttonsPage = new ButtonsPage();

    @Given("I open DemoQA Elements page")
    public void iOpenDemoQaElementsPage() {
        elementsPage.openElements();
    }

    @When("I go to Buttons page from Elements menu")
    public void iGoToButtonsPageFromElementsMenu() {
        elementsPage.clickButtonsFromLeftMenu();
    }

    @When("I click the {string} button")
    public void iClickTheButton(String buttonText) {

        if ("Click Me".equals(buttonText)) {
            buttonsPage.clickClickMe();
        } else {
            throw new IllegalArgumentException("Unsupported button: " + buttonText);
        }
    }

    @Then("I should see dynamic click message {string}")
    public void iShouldSeeDynamicClickMessage(String expectedMessage) {
        buttonsPage.verifyDynamicClickMessage(expectedMessage);
    }
}
