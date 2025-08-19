package srcipts;

import org.testng.annotations.Test;
import genericLibraries.BaseClass;
import pom.CountryPass;
import pom.HomePage;

public class HomePageTests extends BaseClass {

    @Test
    public void testValidHomePageSubmission() throws Exception {
        // Navigate to Home Page
        CountryPass countryPass = new CountryPass(driver, utilities);
        countryPass.clickHomeButton();

        HomePage homePage = new HomePage(driver, utilities);
        // Fill Home Page data
        homePage.selectAgeAbove60(false);
        homePage.selectAgeBelow10(false);
        homePage.selectContactWithCases(false);
        homePage.selectLivingSituation(propertyfile.getData("livingsituation"));
        homePage.selectSymptomCough(true);
        homePage.selectSymptomHeadache(true);
        homePage.clickBtn();
        Thread.sleep(2000);
    }

    @Test
    public void testAllSymptomsSelected() throws Exception {
        CountryPass countryPass = new CountryPass(driver, utilities);
        countryPass.clickHomeButton();

        HomePage homePage = new HomePage(driver, utilities);
        homePage.selectAgeAbove60(true);
        homePage.selectAgeBelow10(true);
        homePage.selectContactWithCases(true);
        homePage.selectLivingSituation(propertyfile.getData("livingsituation"));
        homePage.selectSymptoms(true, true, true, true, true);
        homePage.clickBtn();
        Thread.sleep(2000);
    }

    @Test
    public void testNoSymptomsSelected() throws Exception {
        CountryPass countryPass = new CountryPass(driver, utilities);
        countryPass.clickHomeButton();

        HomePage homePage = new HomePage(driver, utilities);
        homePage.selectAgeAbove60(false);
        homePage.selectAgeBelow10(false);
        homePage.selectContactWithCases(false);
        homePage.selectLivingSituation(propertyfile.getData("livingsituation"));
        // No symptoms
        homePage.clickBtn();
        Thread.sleep(2000);
    }
}
