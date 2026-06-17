package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    public static ExtentReports getReport() {

        ExtentSparkReporter reporter =
                new ExtentSparkReporter("reports/MyReport.html");

        reporter.config().setReportName("Automation Report");

        ExtentReports extent = new ExtentReports();
        extent.attachReporter(reporter);

        return extent;
    }
}