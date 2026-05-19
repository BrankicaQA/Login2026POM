package Base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.testng.annotations.BeforeClass;

public class BaseTest {
    @BeforeClass
    public void setup()
    {WebDriverManager.chromedriver().setup();

    }
}
