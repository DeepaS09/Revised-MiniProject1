package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
	
	public static Object[][] getExcelData(String filePath, String sheetName) throws IOException {

	        FileInputStream fis = new FileInputStream(filePath);
	        Workbook workbook = new XSSFWorkbook(fis);
	        Sheet sheet = workbook.getSheet(sheetName);

	        int rowCount = sheet.getLastRowNum();
	        int colCount = sheet.getRow(0).getLastCellNum();

	        Object[][] data = new Object[rowCount][colCount];

	        for (int i = 1; i <= rowCount; i++) {

	            for (int j = 0; j < colCount; j++) {

	                data[i - 1][j] =
	                        sheet.getRow(i).getCell(j).toString();
	            }
	        }

	        workbook.close();
	        fis.close();

	        return data;
	    }
	}

