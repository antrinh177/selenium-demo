package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ReadExcelData {
	private static final Logger log = LogManager.getLogger(ReadExcelData.class);
	
	@DataProvider(name="testdata")
	public String[][] getData(Method m) throws EncryptedDocumentException, IOException {
		
		String sheetName = m.getName(); //Get the name of the calling method (ex: verifySuccessfulLogin)
		
		File f = new File(System.getProperty("user.dir") + "/src/test/resources/testdata/testdata.xlsx");
		FileInputStream fis = new FileInputStream (f);
		Workbook wb = WorkbookFactory.create(fis);
		
		log.info("Reading Excel sheet: {}", sheetName);
		Sheet sheet= wb.getSheet(sheetName);
		
		int totalRows = sheet.getLastRowNum();
		log.info("Total rows: {}", totalRows);
		
		Row rowCells = sheet.getRow(0);
		int totalCols = rowCells.getLastCellNum();
		log.info("Total columns: {}", totalCols);
		
		DataFormatter format = new DataFormatter();
		String testData[][] = new String [totalRows][totalCols];
		
		for(int i=1; i<=totalRows; i++) {
			for(int j=0; j<totalCols; j++) {
				testData[i-1][j] = format.formatCellValue(sheet.getRow(i).getCell(j));
				log.debug("Reading Excel row: {}, column: {}", i, j);
			}
		}
		
		log.info("Excel test data loaded successfully");
		return testData;
	}

}
