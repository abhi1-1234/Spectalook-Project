package pages;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

	@FindBy (xpath = "//input[@id='boost-pfs-search-box-0']")
	private WebElement SearchBar;
	
	@FindBy (xpath = "(//button[@class='submit'])[1]")
	private WebElement SearchButton;
	
	@FindBy (xpath = "(//a[@href='/account'])[1]")
	private WebElement LoginIcon;
	
	@FindBy (xpath = "(//a[@href='#swym-wishlist'])[1]")
	private WebElement WishlistIcon;
	
	@FindBy (xpath = "(//a[@title='Cart'])[1]")
	private WebElement AddToCartIcon;
	
	@FindBy (xpath = "(//a[@title='Home'])[1]")
	private WebElement HomeTab;
	
	@FindBy (xpath = "(//a[@title='Eyeglasses'])[1]")
	private WebElement EyeglassesTab;
	
	@FindBy (xpath = "(//a[@title='Sunglasses'])[1]")
	private WebElement SunglassesTab;
	
	@FindBy (xpath = "(//a[@title='Trending-Now'])[1]")
	private WebElement TrendingNowTab;
	
	@FindBy (xpath = "(//a[@title='Contact Lenses'])[1]")
	private WebElement ContactLensesTab;
	
	@FindBy (xpath = "(//a[@title='Home Try-On'])[1]")
	private WebElement HomeTryOnTab;
	
	@FindBy (xpath = "(//a[@title='Men Eyeglasses'])[1]")
	private WebElement MenEyeglassesCategory;
	
	@FindBy (xpath = "(//a[@title='Metal Eyeglasses'])[1]")
	private WebElement MetalglassesSubCategory1;
	
	@FindBy (xpath = "(//a[@title='Women Eyeglasses'])[1]")
	private WebElement WomenEyeglassesCategory;
	
	@FindBy (xpath = "(//a[@title='Bold Glasses'])[1]")
	private WebElement BoldEyeglassesSubCategory;
	
	@FindBy (xpath = "(//a[@title='Teenagers-kids'])[1]")
	private WebElement TeenAgerKidsCategory;
	
	@FindBy (xpath = "(//a[@title='Flexible Frame'])[1]")
	private WebElement FlexibleFrameSubCategory;
	
	@FindBy (xpath = "(//a[@title='Shop by Shape'])[1]")
	private WebElement ShopByShapeCategory;
	
	@FindBy (xpath = "(//a[@title='Aviator Frames'])[1]")
	private WebElement AviatorFramesSubCategory;
	
	@FindBy (xpath = "(//a[@title='Gender'])[1]")
	private WebElement GenderCategory;
	
	@FindBy (xpath = "(//a[@title='Unisex'])[1]")
	private WebElement UnisexSubCategory;
	
	@FindBy (xpath = "(//a[@title='Collection'])[1]")
	private WebElement CollectionCategory;
	
	@FindBy (xpath = "(//a[@title='UV+ Polarized'])[1]")
	private WebElement UVPolarizedSubCategory;
	
	@FindBy (xpath = "(//a[@title='Shape'])[1]")
	private WebElement ShapeCategory;
	
	@FindBy (xpath = "(//a[@title='Club Master'])[1]")
	private WebElement ClubMasterSubCategory;
	
	@FindBy (xpath = "(//a[@title='Ready Computer Eyeglasses'])[1]")
	private WebElement ReadyComputerEyeglassesCategory;
	
	@FindBy (xpath = "(//a[@title='For Women'])[1]")
	private WebElement ForWomenSubCategory;
	
	@FindBy (xpath = "(//a[@title='Shop By Collection'])[1]")
	private WebElement ShopByCollectionCategory;
	
	@FindBy (xpath = "(//a[@title='Urbane Collection'])[1]")
	private WebElement UrbaneCollectionSubCategory;
	
	@FindBy (xpath = "(//a[@title='Combo Offer'])[1]")
	private WebElement ComboOfferCategory;
	
	@FindBy (xpath = "(//a[@title='Combo Eyeglasses'])[1]")
	private WebElement ComboEyeglassesSubCategory;
	
	@FindBy (xpath = "(//a[@title='Shop By Cl Brands'])[1]")
	private WebElement ShopByClBrandsCategory;
	
	@FindBy (xpath = "(//a[@title='Alcon CL'])[1]")
	private WebElement AlconCLSubCategory;
	
	@FindBy (xpath = "(//a[@title='Shop By Modality'])[1]")
	private WebElement ShopByModalityCategory;
	
	@FindBy (xpath = "(//a[@title='Daily Disposable'])[1]")
	private WebElement DailyDisposableSubCategory;
	
	@FindBy (xpath = "(//a[@title='Shop By Cl Type'])[1]")
	private WebElement ShopByClTypeCategory;
	
	@FindBy (xpath = "(//a[@title='Single Vision Toric'])[1]")
	private WebElement SingleVisionToricSubCategory;
	
	@FindBy (xpath = "(//a[@class='js-no-transition']//img[@srcset])[1]")
	private WebElement HomeTryOnTabImage;
	
	@FindBy (xpath = "(//div[@class='gm-heading'])[1]")
	private WebElement HomeTryOnTabMenuHeading;
	
	@FindBy (xpath = "(//div[@class='gm-html-inner']//a)[1]")
	private WebElement HomeTryOnTabInsideHeading;
	
	@FindBy (xpath = "(//a[text()='Book appointment'])[1]")
	private WebElement BookAppointmentbuttonInHomeTryOnTab;
	
	@FindBy (xpath = "(//a[@title='Mehsana'])[1]")
	private WebElement SelectLocationMehsana;
	
	@FindBy (xpath = "//span[contains(text(),'Sorry, nothing found for ')]")
	private WebElement ErrorMessage1InSearchBar;
	
	@FindBy (xpath = "(//li[@aria-label='Products'])[2]")
	private WebElement ProductHeadingInSearchBar;
	
	@FindBy (xpath = "//img[@src='https://cdn.shopify.com/s/files/1/0549/2644/2539/files/01_0053_01_0004_5G0A9587_200x.jpg?v=1688727507']")
	private WebElement ImageOfProductInSearchBar;
	
	@FindBy (xpath = "(//p[@class='boost-pfs-search-suggestion-product-title'])[1]")
	private WebElement NameOfProductInSearchBar;
	
	@FindBy (xpath = "(//p[@class='boost-pfs-search-suggestion-product-sku'])[1]")
	private WebElement SKUofProductInSearchBar;
	
	@FindBy (xpath = "(//p[@class='boost-pfs-search-suggestion-product-vendor'])[1]")
	private WebElement ProductVendorInSearchBar;
	
	@FindBy (xpath = "(//p//span//span)[1]")
	private WebElement PriceOfProductInSearchBar;
	
	@FindBy (xpath = "//p[text()='Full Rim Metal Aviator Men SpectaLook 22402-54']")
	private WebElement ListOfProductsInSearchBar;
	
	WebDriver driver; 
	
	Actions act;
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
		act = new Actions(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
	}
	
	public void ChooseProductInListOfProductsInSearchBar() {
		ListOfProductsInSearchBar.click();
	}
	
	public String ErrorMessageInSearchBar() {
		return ErrorMessage1InSearchBar.getText();
	}
	
	public String GetTextInProductHeadingInSearchBar() {
		return ProductHeadingInSearchBar.getText();
	}
	
	public String GetTextInImageOfProductInSearchBar() {
		return ImageOfProductInSearchBar.getText();
	}
	
	public String GetTextInNameOfProductInSearchBar() {
		return NameOfProductInSearchBar.getText();
	}
	
	public void ClickOnNameOfProductInSearchBar() {
		NameOfProductInSearchBar.click();
	}
	
	public String GetTextInSKUofProductInSearchBar() {
		return SKUofProductInSearchBar.getText();
	}
	
	public String GetTextInProductVendorInSearchBar() {
		return ProductVendorInSearchBar.getText();
	}
	
	public String GetTextInPriceOfProductInSearchBar() {
		return PriceOfProductInSearchBar.getText();
	}
	
	public void RemoveLettersInSearchBar() {
		SearchBar.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.BACK_SPACE));
	}
	
	public void SendKeysInSearchBar(String a) {
		SearchBar.sendKeys(a);
	}
	
	public void ClickOnSearchButton() {
		SearchButton.click();
	}
	
	public void ClickOnloginIcon() {
		LoginIcon.click();
	}
	
	public void ClickOnWishlistIcon() {
		WishlistIcon.click();
	}
	
	public void ClickOnAddToCartIcon() {
		AddToCartIcon.click();
	}
	
	public void ClickOnHomeTab() {
		HomeTab.click();
	}
	
	public void HoverOnEyeglassesTab() {
		act.moveToElement(EyeglassesTab).build().perform();
	}
	
	public void HoverOnSunglassesTab() {
		act.moveToElement(SunglassesTab).build().perform();
	}
	
	public void HoverOnTrendingNowTab() {
		act.moveToElement(TrendingNowTab).build().perform();
	}
	
	public void HoverOnContactLensesTab() {
		act.moveToElement(ContactLensesTab).build().perform();
	}
	
	public void HoverOnHomeTryOnTab() {
		act.moveToElement(HomeTryOnTab).build().perform();
	}
	
	public void ClickOnMenEyeglassesCategory() {
		MenEyeglassesCategory.click();
	}
	
	public void ClickOnMetalglassesSubCategory1() {
		MetalglassesSubCategory1.click();
	}
	
	public void ClickOnWomenEyeglassesCategory() {
		WomenEyeglassesCategory.click();
	}
	
	public void ClickOnBoldEyeglassesSubCategory() {
		BoldEyeglassesSubCategory.click();
	}
	
	public void  ClickOnTeenAgerKidsCategory() {
		TeenAgerKidsCategory.click();
	}
	
	public void ClickOnFlexibleFrameSubCategory() {
		FlexibleFrameSubCategory.click();
	}
	
	public void ClickOnShopByShapeCategory() {
		ShopByShapeCategory.click();
	}
	
	public void ClickOnAviatorFramesSubCategory() {
		AviatorFramesSubCategory.click();
	}
	
	public void ClickOnGenderCategory() {
		GenderCategory.click();
	}
	
	public void ClickOnUnisexSubCategory() {
		UnisexSubCategory.click();
	}
	
	public void ClickOnCollectionCategory() {
		CollectionCategory.click();
	}
	
	public void ClickOnUVPolarizedSubCategory() {
		UVPolarizedSubCategory.click();
	}
	
	public void ClickOnShapeCategory() {
		ShapeCategory.click();
	}
	
	public void ClickOnClubMasterSubCategory() {
		ClubMasterSubCategory.click();
	}
	
	public void ClickOnReadyComputerEyeglassesCategory() {
		ReadyComputerEyeglassesCategory.click();
	}
	
	public void ClikOnForWomenSubCategory() {
		ForWomenSubCategory.click();
	}
	
	public void ClikOnShopByCollectionCategory() {
		ShopByCollectionCategory.click();
	}
	
	public void ClikOnUrbaneCollectionSubCategory() {
		UrbaneCollectionSubCategory.click();
	}
	
	public void ClickOnComboOfferCategory() {
		ComboOfferCategory.click();
	}
	
	public void ClickOnComboEyeglassesSubCategory() {
		ComboEyeglassesSubCategory.click();
	}
	
	public void ClickOnShopByClBrandsCategory() {
		ShopByClBrandsCategory.click();
	}
	
	public void ClikOnAlconCLSubCategory() {
		AlconCLSubCategory.click();
	}
	
	public void ClikOnShopByModalityCategory() {
		ShopByModalityCategory.click();
	} 
	
	public void ClickOnDailyDisposableSubCategory() {
		DailyDisposableSubCategory.click();
	}
	
	public void ClikOnShopByClTypeCategory() {
		ShopByClTypeCategory.click();
	}
	
	public void ClickOnSingleVisionToricSubCategory() {
		SingleVisionToricSubCategory.click();
	}
	
	public String GetTextOfHomeTryOnTabMenuHeading() {
		return HomeTryOnTabMenuHeading.getText();
	}
	
	public String GetTextOfHomeTryOnTabInsideHeading() {
		return HomeTryOnTabInsideHeading.getText();
	}
	
	public void ClickOnBookAppointmentbuttonInHomeTryOnTab() {
		BookAppointmentbuttonInHomeTryOnTab.click();
	}
	
	public void ClickOnMehsanaLocation() {
		SelectLocationMehsana.click();
	}
	
	public String WaterMarkInsearchBar() {
		return SearchBar.getAttribute("placeholder");
	}
	
}


