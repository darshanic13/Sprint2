package srcipts;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.annotations.Test;

import genericLibraries.BaseClass;
import pom.CountryPass;
import pom.HomePage;
import pom.VaccinationPage;

public class GoToHomePage extends BaseClass {

	@Test
	public void testHome() throws InterruptedException, FileNotFoundException, IOException {
		CountryPass countrypass = new CountryPass(driver,utilities );
		countrypass.clickHomeButton();
		
		HomePage homepage = new HomePage(driver, utilities);
		
		VaccinationPage vaccinationpage = new VaccinationPage(driver, utilities);
		
		homepage.selectAgeAbove60(false);
		homepage.selectAgeBelow10(true);
		homepage.selectLivingSituation(propertyfile.getData("livingsituation"));
		homepage.selectContactWithCases(false);
		homepage.selectSymptomCough(true);
		homepage.selectSymptomHeadache(true);
		Thread.sleep(5000);
		homepage.clickBtn();
		
		driver.navigate().back();
		Thread.sleep(5000);
		
		countrypass.enterName(propertyfile.getData("name"));
		countrypass.enterEmail(propertyfile.getData("email"));
		countrypass.enterMobile(propertyfile.getData("mobile1"), propertyfile.getData("mobile2"),propertyfile.getData("mobile3"));
		countrypass.selectCountry(propertyfile.getData("country"));
		countrypass.selectGender(propertyfile.getData("gender"));
		countrypass.enterPassportNumber(propertyfile.getData("passportNumber"));
		countrypass.selectVirusTest(true);
		countrypass.selectReason(propertyfile.getData("reason"));
		countrypass.selectTravelBy(propertyfile.getData("travelBy"));
		countrypass.enterMembersCount(propertyfile.getData("memberCount"));
		countrypass.enterDate(propertyfile.getData("date"));
		countrypass.enterComments(propertyfile.getData("comment"));
		countrypass.clickSubmitButton();
		Thread.sleep(5000);
		
		
		//3rd page
		
		countrypass.clickVaccinationButton();
		Thread.sleep(2000);
		
		
		
		vaccinationpage.enterName(propertyfile.getData("name"));
		vaccinationpage.enterEmail(propertyfile.getData("email"));
		vaccinationpage.enterAge(propertyfile.getData("age"));
		vaccinationpage.enterMobile(propertyfile.getData("mobile1"), propertyfile.getData("mobile2"), propertyfile.getData("mobile3"));
		vaccinationpage.enterAddress(propertyfile.getData("address"));
		vaccinationpage.selectGender(propertyfile.getData("gender"));
		vaccinationpage.enterAadhaar(propertyfile.getData("aadhar"));
		vaccinationpage.selectSugarLevel(true);
		vaccinationpage.selectBloodPressure(true);

		vaccinationpage.clickSubmitButton();
		
		Thread.sleep(2000);

		

	}
}
