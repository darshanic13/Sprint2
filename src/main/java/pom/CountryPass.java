package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericLibraries.WebDriverUtilities;

public class CountryPass {

    WebDriverUtilities utilities;

    // --- Buttons ---
    @FindBy(id = "home")
    private WebElement homeBtn;
    
    @FindBy(id= "vaccination")
    private WebElement vaccinationBtn;

    // --- Input fields ---
    @FindBy(id = "nameCountry")
    private WebElement nameField;

    @FindBy(id = "emailCountry")
    private WebElement emailField;

    // Mobile number in 3 parts
    @FindBy(id = "mobile1country")
    private WebElement mobilePart1Field;

    @FindBy(id = "mobile2country")
    private WebElement mobilePart2Field;

    @FindBy(id = "mobile3country")
    private WebElement mobilePart3Field;

    @FindBy(id = "passport")
    private WebElement passportField;

    @FindBy(id = "members")
    private WebElement membersField;

    @FindBy(id = "DateCountry")
    private WebElement dateField;

    @FindBy(id = "textareaCountry")
    private WebElement commentsField;
    
    @FindBy(id= "countrySubmit")
    private WebElement submitBtn;

    // --- Dropdowns ---
    @FindBy(id = "Country")
    private WebElement countryDropdown;

    @FindBy(id = "reasonCountry")
    private WebElement reasonDropdown;

    @FindBy(id = "countryTravelBy")
    private WebElement travelDropdown;

    // --- Gender radio buttons ---
    @FindBy(xpath = "//input[@name='GenderCountry' and @value='male']")
    private WebElement genderMaleRadio;

    @FindBy(xpath = "//input[@name='GenderCountry' and @value='female']")
    private WebElement genderFemaleRadio;

    @FindBy(xpath = "//input[@name='GenderCountry' and @value='others']")
    private WebElement genderOtherRadio;

    // --- Virus test checkbox ---
    @FindBy(id = "virustest")
    private WebElement virusTestCheckbox;

    // --- Constructor ---
    public CountryPass(WebDriver driver, WebDriverUtilities utilities) {
        this.utilities = utilities;
        PageFactory.initElements(driver, this);
    }

    // --- Actions ---

    public void clickHomeButton() {
        homeBtn.click();
    }
    
    public void clickSubmitButton() {
    	submitBtn.click();
    }
    
    public void clickVaccinationButton() {
    	vaccinationBtn.click();
    }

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

    public void enterPassportNumber(String passport) {
        if (passport == null || passport.trim().isEmpty()) {
            throw new IllegalArgumentException("Passport number cannot be empty.");
        }
        passportField.clear();
        passportField.sendKeys(passport);
    }

    public void enterMembersCount(String count) {
        membersField.clear();
        membersField.sendKeys(count);
    }

    public void enterDate(String date) {
        if (date == null || !date.matches("\\d{4}-\\d{2}-\\d{2}")) {
            throw new IllegalArgumentException("Date must be in format YYYY-MM-DD.");
        }
        dateField.clear();
        dateField.sendKeys(date);
    }

    public void enterComments(String comments) {
        commentsField.clear();
        commentsField.sendKeys(comments);
    }

    public void selectCountry(String country) {
        utilities.dropDown(countryDropdown, country);
    }

    public void selectReason(String reason) {
        utilities.dropDown(reasonDropdown, reason);
    }

    public void selectTravelBy(String travelBy) {
        utilities.dropDown(travelDropdown, travelBy);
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

    public void selectVirusTest(boolean select) {
        if (select && !virusTestCheckbox.isSelected()) {
            virusTestCheckbox.click();
        } else if (!select && virusTestCheckbox.isSelected()) {
            virusTestCheckbox.click();
        }
    }
}
