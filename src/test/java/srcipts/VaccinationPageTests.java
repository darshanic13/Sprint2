package srcipts;

import org.testng.annotations.Test;
import genericLibraries.BaseClass;
import pom.CountryPass;
import pom.VaccinationPage;

public class VaccinationPageTests extends BaseClass {

    @Test
    public void testValidVaccinationSubmission() throws Exception {
        // Navigate to Vaccination Page
        CountryPass countryPass = new CountryPass(driver, utilities);
        countryPass.clickVaccinationButton();

        VaccinationPage vaccinationPage = new VaccinationPage(driver, utilities);
        vaccinationPage.enterName(propertyfile.getData("name"));
        vaccinationPage.enterEmail(propertyfile.getData("email"));
        vaccinationPage.enterAge(propertyfile.getData("age"));
        vaccinationPage.enterMobile(propertyfile.getData("mobile1"), propertyfile.getData("mobile2"), propertyfile.getData("mobile3"));
        vaccinationPage.enterAddress(propertyfile.getData("address"));
        vaccinationPage.selectGender(propertyfile.getData("gender"));
        vaccinationPage.enterAadhaar(propertyfile.getData("aadhar"));
        vaccinationPage.selectSugarLevel(true);
        vaccinationPage.selectBloodPressure(true);
        vaccinationPage.clickSubmitButton();
        Thread.sleep(2000);
    }

    @Test
    public void testInvalidAadhaarVaccination() throws Exception {
        CountryPass countryPass = new CountryPass(driver, utilities);
        countryPass.clickVaccinationButton();

        VaccinationPage vaccinationPage = new VaccinationPage(driver, utilities);
        vaccinationPage.enterName(propertyfile.getData("name"));
        vaccinationPage.enterEmail(propertyfile.getData("email"));
        vaccinationPage.enterAge(propertyfile.getData("age"));
        vaccinationPage.enterMobile(propertyfile.getData("mobile1"), propertyfile.getData("mobile2"), propertyfile.getData("mobile3"));
        vaccinationPage.enterAddress(propertyfile.getData("address"));
        vaccinationPage.selectGender(propertyfile.getData("gender"));
        // invalid Aadhaar
        vaccinationPage.enterAadhaar("123");
        vaccinationPage.selectSugarLevel(true);
        vaccinationPage.selectBloodPressure(true);
        vaccinationPage.clickSubmitButton();
        Thread.sleep(2000);
    }

    @Test
    public void testInvalidAgeVaccination() throws Exception {
        CountryPass countryPass = new CountryPass(driver, utilities);
        countryPass.clickVaccinationButton();

        VaccinationPage vaccinationPage = new VaccinationPage(driver, utilities);
        vaccinationPage.enterName(propertyfile.getData("name"));
        vaccinationPage.enterEmail(propertyfile.getData("email"));
        //invalid age
        vaccinationPage.enterAge(propertyfile.getData("-50"));
        vaccinationPage.enterMobile(propertyfile.getData("mobile1"), propertyfile.getData("mobile2"), propertyfile.getData("mobile3"));
        vaccinationPage.enterAddress(propertyfile.getData("address"));
        vaccinationPage.selectGender(propertyfile.getData("gender"));
        vaccinationPage.enterAadhaar(propertyfile.getData("aadhar"));
        vaccinationPage.selectSugarLevel(true);
        vaccinationPage.selectBloodPressure(true);
        vaccinationPage.clickSubmitButton();
        Thread.sleep(5000);
    }
    
    @Test
    public void testBlankMandatoryFieldsVaccination() throws Exception {
        CountryPass countryPass = new CountryPass(driver, utilities);
        countryPass.clickVaccinationButton();

        VaccinationPage vaccinationPage = new VaccinationPage(driver, utilities);
        vaccinationPage.enterName("");
        vaccinationPage.enterEmail("");
        vaccinationPage.enterAge("");
        vaccinationPage.enterMobile("","","");
        vaccinationPage.enterAadhaar("");
        vaccinationPage.clickSubmitButton();
        Thread.sleep(2000);
    }
}
