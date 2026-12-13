package Utils;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelReader {

    @SuppressWarnings("rawtypes")
    public static List getSheetData(String filePath, String sheetName) {
        var allRows = new ArrayList();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            Row headerRow = sheet.getRow(0);
            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row currentRow = sheet.getRow(i);
                if (currentRow == null) continue;

                var rowData = new LinkedHashMap<String, String>();
                for (int j = 0; j < headerRow.getLastCellNum(); j++) {
                    String columnName = formatter.formatCellValue(headerRow.getCell(j));
                    String cellValue = formatter.formatCellValue(currentRow.getCell(j));
                    rowData.put(columnName, cellValue);
                }
                allRows.add(rowData);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error reading Excel sheet: " + sheetName, e);
        }
        return allRows;
    }
}