package omar.testUtils;

import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import org.apache.commons.io.FileUtils;
import omar.pageObjects.android.FormPage;
import omar.utils.AppiumUtils;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;

public class AndroidBaseTest extends AppiumUtils{

	public AndroidDriver driver;
	public AppiumDriverLocalService service;
	public FormPage formPage;
	
	@BeforeClass(alwaysRun=true)
	public void ConfigureAppium() throws IOException, URISyntaxException
	{	
		UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("omarphone");
        options.setApp("D:\\AppiumFramework\\src\\test\\java\\resources\\General-Store.apk");
          
        driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        formPage= new FormPage(driver);
	}
	
	public List<HashMap<String, String>> getJsonData(String jsonFilePath) throws IOException {
		
		// conver json file content to json string
		String jsonContent = FileUtils.readFileToString(new File
				(System.getProperty("user.dir")+"//src//test//java//omar//testData//eCommerce.json"),
				StandardCharsets.UTF_8);

		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent,
				new TypeReference<List<HashMap<String, String>>>() {
				});

		return data;
	}
	
	@AfterClass(alwaysRun=true)
	public void tearDown()
	{
		driver.quit();   
	}
	
}