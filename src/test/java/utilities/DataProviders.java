package utilities;

import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name="LoginData")
    public Object[][] getData() {

        return new Object[][] {

            {"Admin","admin123"},
            {"Test","test123"}
        };
    }
}