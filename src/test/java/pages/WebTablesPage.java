package pages;

import com.codeborne.selenide.*;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class WebTablesPage extends BasePage {


    private final SelenideElement addBtn = $("#addNewRecordButton");


    private final SelenideElement firstName = $("#firstName");
    private final SelenideElement lastName = $("#lastName");
    private final SelenideElement userEmail = $("#userEmail");
    private final SelenideElement age = $("#age");
    private final SelenideElement salary = $("#salary");
    private final SelenideElement department = $("#department");
    private final SelenideElement submitBtn = $("#submit");


    public void openWebTables() {
        open("https://demoqa.com/webtables");
        removeDemoQaAds();
    }


    public WebTablesPage clickAdd() {
        removeDemoQaAds();
        addBtn.shouldBe(visible).scrollIntoView(true);
        safeClick(addBtn);
        return this;
    }

    public WebTablesPage fillRegistrationForm(String fName, String lName, String email,
                                              String ageVal, String salaryVal, String dept) {
        firstName.shouldBe(visible).setValue(fName);
        lastName.setValue(lName);
        userEmail.setValue(email);
        age.setValue(ageVal);
        salary.setValue(salaryVal);
        department.setValue(dept);
        return this;
    }

    public WebTablesPage submitForm() {
        submitBtn.shouldBe(enabled).scrollIntoView(true);
        safeClick(submitBtn);
        return this;
    }


    public WebTablesPage clickEditByEmail(String email) {
        removeDemoQaAds();

        SelenideElement row = rowByEmail(email).shouldBe(visible);
        SelenideElement editBtn = row.$("span[title='Edit']");

        editBtn.scrollIntoView(true).shouldBe(visible);
        safeClick(editBtn);
        return this;
    }


    public WebTablesPage updateDepartment(String newDepartment) {
        department.shouldBe(visible).clear();
        department.setValue(newDepartment);
        return this;
    }


    public void verifyDepartmentByEmail(String email, String expectedDepartment) {
        removeDemoQaAds();
        SelenideElement row = rowByEmail(email).shouldBe(visible);

        row.$$("div.rt-td").get(5).shouldHave(text(expectedDepartment));
    }


    private SelenideElement rowByEmail(String email) {

        ElementsCollection rows = $$(".rt-tr-group");
        return rows.findBy(text(email));
    }

}
