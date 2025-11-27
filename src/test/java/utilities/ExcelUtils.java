package utilities;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils 
{
	public static Object[][] getData(String excelPath, String sheetName) throws Exception
    {
        FileInputStream file = new FileInputStream(excelPath);
        XSSFWorkbook workbook = new XSSFWorkbook(file);
        Sheet sheet = workbook.getSheet(sheetName);

        int rowCount = sheet.getPhysicalNumberOfRows();
        int colCount = sheet.getRow(0).getPhysicalNumberOfCells();

        Object[][] data = new Object[rowCount - 1][colCount];

        for (int i = 1; i < rowCount; i++)      // skip header
        {
            Row row = sheet.getRow(i);

            for (int j = 0; j < colCount; j++)
            {
                Cell cell = row.getCell(j);

                // 👉 Force the cell to String always
                cell.setCellType(CellType.STRING);

                // 👉 Remove blank spaces
                data[i - 1][j] = cell.getStringCellValue().trim();
            }
        }

        workbook.close();
        file.close();
        return data;
    }
}
