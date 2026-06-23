package SauceDemoUtilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadDataxlsxFiles {
	public static Object[][] getExcelData() throws IOException{
	FileInputStream fins= new FileInputStream("./testdata/rediff.xlsx");
	 XSSFWorkbook workbook = new XSSFWorkbook(fins);
	 XSSFSheet sheet = workbook.getSheet("Sheet2");
	 int rows = sheet.getLastRowNum();
     int cols = sheet.getRow(0).getLastCellNum();
     Object[][] data = new Object[rows][cols];
     for(int i=1;i<=rows;i++) {

         for(int j=0;j<cols;j++) {

             data[i-1][j] =
                 sheet.getRow(i).getCell(j).toString();
         }
     }
     workbook.close();
     fins.close();

     return data;
 }


}
