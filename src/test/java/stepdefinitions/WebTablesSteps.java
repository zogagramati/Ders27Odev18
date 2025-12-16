package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import pages.WebTablesPage;

public class WebTablesSteps {

    private final WebTablesPage webTablesPage = new WebTablesPage();

    @Given("I open DemoQA WebTables page")
    public void iOpenDemoQaWebTablesPage() {
        webTablesPage.openWebTables();
    }

    @When("I add a new record with firstName {string} lastName {string} email {string} age {string} salary {string} department {string}")
    public void iAddANewRecord(String firstName, String lastName, String email, String age, String salary, String department) {
        webTablesPage
                .clickAdd()
                .fillRegistrationForm(firstName, lastName, email, age, salary, department)
                .submitForm();
    }

    @When("I edit the record with email {string} and set department to {string}")
    public void iEditTheRecord(String email, String newDepartment) {
        webTablesPage
                .clickEditByEmail(email)
                .updateDepartment(newDepartment)
                .submitForm();
    }

    @Then("the record with email {string} should have department {string}")
    public void theRecordShouldHaveDepartment(String email, String expectedDepartment) {
        webTablesPage.verifyDepartmentByEmail(email, expectedDepartment);
    }
}
