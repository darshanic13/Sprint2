package srcipts;

import org.testng.annotations.Test;
import genericLibraries.BaseClass;
import pom.CountryPass;

public class CountryPassTests extends BaseClass {

    @Test
    public void testValidCountryPassSubmission() throws Exception {
        CountryPass countryPass = new CountryPass(driver, utilities);
        countryPass.enterName(propertyfile.getData("name"));
        countryPass.enterEmail(propertyfile.getData("email"));
        countryPass.enterMobile(propertyfile.getData("mobile1"), propertyfile.getData("mobile2"), propertyfile.getData("mobile3"));
        countryPass.selectCountry(propertyfile.getData("country"));
        countryPass.selectGender(propertyfile.getData("gender"));
        countryPass.enterPassportNumber(propertyfile.getData("passportNumber"));
        countryPass.selectVirusTest(true);
        countryPass.selectReason(propertyfile.getData("reason"));
        countryPass.selectTravelBy(propertyfile.getData("travelBy"));
        countryPass.enterMembersCount(propertyfile.getData("memberCount"));
        countryPass.enterDate(propertyfile.getData("date"));
        countryPass.enterComments(propertyfile.getData("comment"));
        countryPass.clickSubmitButton();
        Thread.sleep(2000);
    }

    @Test
    public void testInvalidEmailCountryPass() throws Exception {
        CountryPass countryPass = new CountryPass(driver, utilities);
        countryPass.enterName(propertyfile.getData("name"));
        // invalid email (hardcoded or from separate data file)
        countryPass.enterEmail("invalidemail");
        // Rest remains same
        countryPass.enterMobile(propertyfile.getData("mobile1"), propertyfile.getData("mobile2"), propertyfile.getData("mobile3"));
        countryPass.selectCountry(propertyfile.getData("country"));
        countryPass.selectGender(propertyfile.getData("gender"));
        countryPass.enterPassportNumber(propertyfile.getData("passportNumber"));
        countryPass.selectVirusTest(true);
        countryPass.selectReason(propertyfile.getData("reason"));
        countryPass.selectTravelBy(propertyfile.getData("travelBy"));
        countryPass.enterMembersCount(propertyfile.getData("memberCount"));
        countryPass.enterDate(propertyfile.getData("date"));
        countryPass.enterComments(propertyfile.getData("comment"));
        countryPass.clickSubmitButton();
        Thread.sleep(2000);
    }

    @Test
    public void testInvalidDateCountryPass() throws Exception {
        CountryPass countryPass = new CountryPass(driver, utilities);
        countryPass.enterName(propertyfile.getData("name"));
        countryPass.enterEmail(propertyfile.getData("email"));
        countryPass.enterMobile(propertyfile.getData("mobile1"), propertyfile.getData("mobile2"), propertyfile.getData("mobile3"));
        countryPass.selectCountry(propertyfile.getData("country"));
        countryPass.selectGender(propertyfile.getData("gender"));
        countryPass.enterPassportNumber(propertyfile.getData("passportNumber"));
        countryPass.selectVirusTest(true);
        countryPass.selectReason(propertyfile.getData("reason"));
        countryPass.selectTravelBy(propertyfile.getData("travelBy"));
        countryPass.enterMembersCount(propertyfile.getData("memberCount"));
        // Invalid date
        countryPass.enterDate("invalid-date");
        countryPass.enterComments(propertyfile.getData("comment"));
        countryPass.clickSubmitButton();
        Thread.sleep(2000);
    }
}
