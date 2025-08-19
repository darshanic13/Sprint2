package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericLibraries.WebDriverUtilities;

public class VaccinationPage {

    WebDriverUtilities utilities;

   
    // --- Text fields ---
    @FindBy(id = "nameVaccination")
    private WebElement nameField;

    @FindBy(id = "emailVaccination")
    private WebElement emailField;

    @FindBy(id = "ageVaccination")
    private WebElement ageField;

    @FindBy(id = "address")
    private WebElement addressField;

    @FindBy(id = "aadhaarVaccination")
    private WebElement aadhaarField;

    // --- Mobile number parts ---
    @FindBy(xpath = "//input[@class='tel-number-field' and @name='tel_no_1']")
    private WebElement mobilePart1Field;

    @FindBy(xpath = "//input[@class='tel-number-field' and @name='tel_no_2']")
    private WebElement mobilePart2Field;

    @FindBy(xpath = "//input[@class='tel-number-field' and @name='tel_no_3']")
    private WebElement mobilePart3Field;

    // --- Gender Radio Buttons ---
    @FindBy(xpath = "//input[@name='GenderVaccination' and @value='male']")
    private WebElement genderMaleRadio;

    @FindBy(xpath = "//input[@name='GenderVaccination' and @value='female']")
    private WebElement genderFemaleRadio;

    @FindBy(xpath = "//input[@name='GenderVaccination' and @value='others']")
    private WebElement genderOtherRadio;

    // --- Sugar Level Checkbox ---
    @FindBy(id = "sugar")
    private WebElement sugarLevelCheckbox;

    // --- Blood Pressure Checkbox ---
    @FindBy(id = "BP")
    private WebElement bloodPressureCheckbox;
    
    // ----button---
    @FindBy(id="vaccinationSubmit")
    private WebElement submitBtn;
    
    
    
    
    // --- Constructor ---
    public VaccinationPage(WebDriver driver, WebDriverUtilities utilities) {
        this.utilities = utilities;
        PageFactory.initElements(driver, this);
    }
    
    
    
    

    // --- Actions ---

    public void enterName(String name) {
        nameField.clear();
        nameField.sendKeys(name);
    }

    public void enterEmail(String email) {
        if (email == null || !email.matches("^.+@.+\\..+$")) {
            throw new IllegalArgumentException("Invalid email format: " + email);
        }
        emailField.clear();
        emailField.sendKeys(email);
    }

    public void enterAge(String age) {
        ageField.clear();
        ageField.sendKeys(age);
    }

    public void enterAddress(String address) {
        addressField.clear();
        addressField.sendKeys(address);
    }

    public void enterAadhaar(String aadhaar) {
        if (aadhaar == null || aadhaar.trim().isEmpty() || aadhaar.length()!=12) {
            throw new IllegalArgumentException("Aadhaar cannot be empty.");
        }
        aadhaarField.clear();
        aadhaarField.sendKeys(aadhaar);
    }

    public void enterMobile(String part1, String part2, String part3) {
        if (part1.length() != 3 || part2.length() != 3 || part3.length() != 4) {
            throw new IllegalArgumentException("Mobile parts must be lengths 3,3,4 respectively.");
        }

        mobilePart1Field.clear();
        mobilePart1Field.sendKeys(part1);

        mobilePart2Field.clear();
        mobilePart2Field.sendKeys(part2);

        mobilePart3Field.clear();
        mobilePart3Field.sendKeys(part3);
    }

    public void selectGender(String gender) {
        if (gender.equalsIgnoreCase("Male")) {
            genderMaleRadio.click();
        } else if (gender.equalsIgnoreCase("Female")) {
            genderFemaleRadio.click();
        } else if (gender.equalsIgnoreCase("Others")) {
            genderOtherRadio.click();
        } else {
            throw new IllegalArgumentException("Invalid gender: " + gender);
        }
    }

    public void selectSugarLevel(boolean select) {
        if (select && !sugarLevelCheckbox.isSelected()) {
            sugarLevelCheckbox.click();
        } else if (!select && sugarLevelCheckbox.isSelected()) {
            sugarLevelCheckbox.click();
        }
    }

    public void selectBloodPressure(boolean select) {
        if (select && !bloodPressureCheckbox.isSelected()) {
            bloodPressureCheckbox.click();
        } else if (!select && bloodPressureCheckbox.isSelected()) {
            bloodPressureCheckbox.click();
        }
    }
    
    public void clickSubmitButton() {
    	submitBtn.click();
    }
}
