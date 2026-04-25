package test_Pack;

import static org.testng.Assert.assertEquals;

import java.io.IOException;
import java.time.Duration;

import org.checkerframework.checker.units.qual.h;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v112.dom.model.BackendNode;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;
import org.testng.asserts.SoftAssert;

import base.Browser;
import dev.failsafe.internal.util.Assert;
import pages.HomePage;
import utilize.Utility;
public class Verifying_HeaderSection_in_Homepage extends Browser{

private WebDriver driver;
private HomePage homePage;
private String testId;


@Parameters("Browser")
@BeforeTest
public void OpenBrowser(String Browsername)
{
	if(Browsername.equals("Chrome"))
	{
		driver = OpenChrome();
		driver.get("https://spectalook.com");
		driver.manage().window().maximize(); 
	}
	if(Browsername.equals("Firefox"))
	{
		driver = Openfirefox();
		driver.get("https://spectalook.com");
		driver.manage().window().maximize();
	}
	if(Browsername.equals("msedge"))
	{
		driver = OpenMicrosoftEdge();
		driver.get("https://spectalook.com");
		driver.manage().window().maximize();
	}
}

	@BeforeClass
	public void CreatePOMObject() {
		
		homePage = new HomePage(driver);
		
	}
	
	@Test(priority = 1)
	public void Verifying_Search_Bar() throws InterruptedException {
		testId = "TC003";
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
	String s = homePage.WaterMarkInsearchBar();
	Assert.isTrue(s.equals("Search"), " 'Search' WaterMark is not present in SearchBar");
	homePage.SendKeysInSearchBar("dfgd");
	homePage.RemoveLettersInSearchBar();
	homePage.SendKeysInSearchBar("bl");
	Thread.sleep(5); 
	
	SoftAssert f = new SoftAssert();
	
	String p = homePage.GetTextInProductHeadingInSearchBar();
	f.assertEquals(p, "Products", "'Product' string is not present");
	
	String b = homePage.GetTextInImageOfProductInSearchBar();
	f.assertEquals(b, "https://cdn.shopify.com/s/files/1/0549/2644/2539/files/01_0053_01_0004_5G0A9587_200x.jpg?v=1688727507", "Image is not present");
	
	String v = homePage.GetTextInNameOfProductInSearchBar();
	f.assertEquals(v, "Full Rim Metal Aviator Men SpectaLook 22402-54", "Name of product is not mention");
	
	String n = homePage.GetTextInSKUofProductInSearchBar();
	f.assertEquals(n, "SKU: 22402-b", "SKU of product is not present");
	
	String m = homePage.GetTextInPriceOfProductInSearchBar();
	f.assertEquals(m, "₹ 999", "Price of product is not mention");
	
	f.assertAll();
	
	homePage.ChooseProductInListOfProductsInSearchBar();
	Thread.sleep(1000);
	//Utility.back(driver);;
    
	
	homePage.SendKeysInSearchBar("Sunglasses for men");
	
	homePage.ClickOnSearchButton();
	
	}
	
	@Test(priority = 2)
	public void Verifying_Eyeglasses_Tab() {
		testId = "TC005" ;
		
		homePage.HoverOnEyeglassesTab();
		homePage.ClickOnMenEyeglassesCategory();
		
		
		homePage.HoverOnEyeglassesTab();
		homePage.ClickOnMetalglassesSubCategory1();
		
		
		homePage.HoverOnEyeglassesTab();
		homePage.ClickOnWomenEyeglassesCategory();
		
		
		homePage.HoverOnEyeglassesTab();
		homePage.ClickOnBoldEyeglassesSubCategory();
		
		
		homePage.HoverOnEyeglassesTab();
		homePage.ClickOnTeenAgerKidsCategory();
		
		
		homePage.HoverOnEyeglassesTab();
		homePage.ClickOnFlexibleFrameSubCategory();
		
		
		homePage.HoverOnEyeglassesTab();
		homePage.ClickOnShopByShapeCategory();
		
		
		homePage.HoverOnEyeglassesTab();
		homePage.ClickOnAviatorFramesSubCategory();
		
		
			
	}
	
	@Test(priority = 3)
	public void Verifying_Sunglasses_Tab() {
		
		testId = "TC006";
		
		homePage.HoverOnSunglassesTab();
		homePage.ClickOnGenderCategory();
		
		
		homePage.HoverOnSunglassesTab();
		homePage.ClickOnUnisexSubCategory();
		
		
		homePage.HoverOnSunglassesTab();
		homePage.ClickOnCollectionCategory();
		
		
		homePage.HoverOnSunglassesTab();
		homePage.ClickOnUVPolarizedSubCategory();
		
		
		homePage.HoverOnSunglassesTab();
		homePage.ClickOnShapeCategory();
		
		
		homePage.HoverOnSunglassesTab();
		homePage.ClickOnClubMasterSubCategory();
		
		
	
	}
	
	@Test(priority = 4)
	public void Verifying_TrendingNow_Tab() {
		
		testId = "TC007" ;
		
		homePage.HoverOnTrendingNowTab();
		homePage.ClickOnReadyComputerEyeglassesCategory();
		
		
		homePage.HoverOnTrendingNowTab();
		homePage.ClikOnForWomenSubCategory();
		
		
		homePage.HoverOnTrendingNowTab();
		homePage.ClikOnShopByCollectionCategory();
		
		
		homePage.HoverOnTrendingNowTab();
		homePage.ClikOnUrbaneCollectionSubCategory();
		
		
		homePage.HoverOnTrendingNowTab();
		homePage.ClickOnComboOfferCategory();
		
		
		homePage.HoverOnTrendingNowTab();
		homePage.ClickOnComboEyeglassesSubCategory();
	}
	
	@Test(priority = 5)
	public void Verifying_ContactLenses_Tab() {
		testId = "TC008" ;
		
		homePage.HoverOnContactLensesTab();
		homePage.ClickOnShopByClBrandsCategory();
		
		
		homePage.HoverOnContactLensesTab();
		homePage.ClikOnAlconCLSubCategory();
		
		
		homePage.HoverOnContactLensesTab();
		homePage.ClikOnShopByModalityCategory();
		
		
		homePage.HoverOnContactLensesTab();
		homePage.ClickOnDailyDisposableSubCategory();
		
		
		homePage.HoverOnContactLensesTab();
		homePage.ClikOnShopByClTypeCategory();
		
		
		homePage.HoverOnContactLensesTab();
		homePage.ClickOnSingleVisionToricSubCategory();		
	}
	
	@Test(priority = 6)
	public void Verifying_HomeTryOn_Tab() {
		
		testId = "TC009" ;
		
		SoftAssert g = new SoftAssert();
		
		homePage.HoverOnHomeTryOnTab();
		
		String d = homePage.GetTextOfHomeTryOnTabMenuHeading();
		g.assertEquals(d, "Choose your favourite eyewear at home", "Heading in submenu of Home try-on tab is not present");
		
		String l = homePage.GetTextOfHomeTryOnTabInsideHeading();
		g.assertEquals(l, "Book appointment", "In submenu of Home try-on tab Text inside Heading is not present");
	
		g.assertAll();
		
		homePage.ClickOnBookAppointmentbuttonInHomeTryOnTab();
		
		
		homePage.HoverOnHomeTryOnTab();
		homePage.ClickOnMehsanaLocation();
		
		
	}
	
	@AfterMethod
	public void TakeScreenshot_Of_Failed_Test_Methods(ITestResult result) throws IOException {
		
		if(ITestResult.FAILURE == result.getStatus()) {
			Utility.TakeScreenshot(driver, testId);
		}
	}
	
	@AfterClass
	public void Clear_Objects() {
		
		homePage = null;
	}
	
	@AfterTest
	public void Close_Browser() {
		driver.close();
		driver = null;
		System.gc();
	}
	
	
}
