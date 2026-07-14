package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviderClass {

    @DataProvider(name = "LoginData")
    public Object[][] getLoginData() throws IOException {

        return ExcelUtils.getExcelData(
                "src/test/resources/TestData/LoginData.xlsx",
                "Sheet1");
    }
}

