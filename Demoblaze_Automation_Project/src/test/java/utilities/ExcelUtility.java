package utilities;

import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.*;

public class ExcelUtility {

public String getData(String path,String sheetName,int row,int cell)
throws Exception{

FileInputStream fis=new FileInputStream(path);

XSSFWorkbook wb=new XSSFWorkbook(fis);

XSSFSheet sh=wb.getSheet(sheetName);

String data=sh.getRow(row).getCell(cell).toString();

wb.close();

return data;

}

}