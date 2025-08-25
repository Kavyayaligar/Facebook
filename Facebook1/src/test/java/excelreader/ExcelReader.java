package excelreader;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {
	public static String[] getCredentials(String env, String excelPath) {
        try (FileInputStream fis = new FileInputStream(excelPath);
             Workbook workbook = new XSSFWorkbook(fis)) {
            Sheet sheet = workbook.getSheetAt(0);

            for (Row row : sheet) {
                if (row.getCell(0).getStringCellValue().equalsIgnoreCase(env)) {
                    String username = row.getCell(1).getStringCellValue();
                    String password = row.getCell(2).getStringCellValue();
                    
                 String invalidPassword = row.getCell(3).getStringCellValue();
                    return new String[]{username, password,invalidPassword};
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new String[]{"", "",""};
    }

}
