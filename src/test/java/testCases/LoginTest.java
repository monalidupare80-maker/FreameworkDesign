package testCases;

import com.aventstack.extentreports.*;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import testBase.BaseClass;
import utilities.DataProviders;
import utilities.ExtentReportManager;

public class LoginTest extends BaseClass {

    ExtentReports extent =
            ExtentReportManager.getReport();

    @Test(dataProvider="LoginData",
          dataProviderClass=DataProviders.class)

    public void verifyLogin(String uname,String pwd) {

        ExtentTest test =
                extent.createTest("Login Test");

        LoginPage lp = new LoginPage(driver);

        lp.enterUsername(uname);
        lp.enterPassword(pwd);
        lp.clickLogin();

        test.pass("Login Executed Successfully");

        extent.flush();
    }
}