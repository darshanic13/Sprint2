package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
//import org.openqa.selenium.support.ui.Select;

import genericLibraries.WebDriverUtilities;

public class HomePage {

		WebDriverUtilities utilities;


			// --- Age Above 60 Radios ---
	    @FindBy(id = "aboveyes")
	    WebElement ageAbove60YesRadio;

	    @FindBy(id = "aboveno")
	    WebElement ageAbove60NoRadio;

	    // --- Age Below 10 Radios ---
	    @FindBy(id = "belowyes")
	    WebElement ageBelow10YesRadio;

	    @FindBy(id = "belowno")
	    WebElement ageBelow10NoRadio;

	    // --- Contact with Confirmed Cases Radios ---
	    @FindBy(id = "contactyes")
	    WebElement contactYesRadio;

	    @FindBy(id = "contactno")
	    WebElement contactNoRadio;

	    // --- Living Situation Dropdown ---
	    @FindBy(id = "livingwith")
	    WebElement livingSituationDropdown;

	    // --- Symptoms Checkboxes ---
	    @FindBy(id = "symptom1")
	    WebElement symptomTiredCheckbox;

	    @FindBy(id = "symptom2")
	    WebElement symptomCoughCheckbox;

	    @FindBy(id = "symptom3")
	    WebElement symptomRunnyNoseCheckbox;

	    @FindBy(id = "symptom4")
	    WebElement symptomHeadacheCheckbox;

	    @FindBy(id = "symptom5")
	    WebElement symptomLossTasteSmellCheckbox;
	    
	    @FindBy(id= "VirusTest")
	    WebElement submitButton;

	    // --- Constructor ---
	    public HomePage(WebDriver driver, WebDriverUtilities utilities) {
	    	this.utilities = utilities;
	    	PageFactory.initElements(driver, this);
	    }

	    
	    // --- Methods to Select Radio Buttons ---
	    public void selectAgeAbove60(boolean isYes) {
	        if (isYes) {
	            ageAbove60YesRadio.click();
	        } else {
	            ageAbove60NoRadio.click();
	        }
	    }

	    public void selectAgeBelow10(boolean isYes) {
	        if (isYes) {
	            ageBelow10YesRadio.click();
	        } else {
	            ageBelow10NoRadio.click();
	        }
	    }

	    public void selectContactWithCases(boolean isYes) {
	        if (isYes) {
	            contactYesRadio.click();
	        } else {
	            contactNoRadio.click();
	        }
	    }

	    // --- Method to Select Living Situation --- this is manual way 
	    public void selectLivingSituation(String optionText) {
	       utilities.dropDown(livingSituationDropdown, optionText);
	    }
	    
	    

	    // --- Methods to Select/Deselect Each Symptom ---
	    public void selectSymptomTired(boolean select) {
	        if (select && !symptomTiredCheckbox.isSelected()) {
	            symptomTiredCheckbox.click();
	        } else if (!select && symptomTiredCheckbox.isSelected()) {
	            symptomTiredCheckbox.click();
	        }
	    }

	    public void selectSymptomCough(boolean select) {
	        if (select && !symptomCoughCheckbox.isSelected()) {
	            symptomCoughCheckbox.click();
	        } else if (!select && symptomCoughCheckbox.isSelected()) {
	            symptomCoughCheckbox.click();
	        }
	    }

	    public void selectSymptomRunnyNose(boolean select) {
	        if (select && !symptomRunnyNoseCheckbox.isSelected()) {
	            symptomRunnyNoseCheckbox.click();
	        } else if (!select && symptomRunnyNoseCheckbox.isSelected()) {
	            symptomRunnyNoseCheckbox.click();
	        }
	    }

	    public void selectSymptomHeadache(boolean select) {
	        if (select && !symptomHeadacheCheckbox.isSelected()) {
	            symptomHeadacheCheckbox.click();
	        } else if (!select && symptomHeadacheCheckbox.isSelected()) {
	            symptomHeadacheCheckbox.click();
	        }
	    }

	    public void selectSymptomLossTasteSmell(boolean select) {
	        if (select && !symptomLossTasteSmellCheckbox.isSelected()) {
	            symptomLossTasteSmellCheckbox.click();
	        } else if (!select && symptomLossTasteSmellCheckbox.isSelected()) {
	            symptomLossTasteSmellCheckbox.click();
	        }
	    }
	    
	    public void clickBtn() {
	    	submitButton.click();
	    }

	    // --- Optional: Single Method to Select All Symptoms at Once ---
	    public void selectSymptoms(
	            boolean tired,
	            boolean cough,
	            boolean runnyNose,
	            boolean headache,
	            boolean lossTasteSmell
	    ) {
	        selectSymptomTired(tired);
	        selectSymptomCough(cough);
	        selectSymptomRunnyNose(runnyNose);
	        selectSymptomHeadache(headache);
	        selectSymptomLossTasteSmell(lossTasteSmell);
	    }
	}

	

