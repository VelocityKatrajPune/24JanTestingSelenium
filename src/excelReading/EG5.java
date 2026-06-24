package excelReading;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class EG5 {
    public static void main(String[] args) throws IOException {
        FileInputStream myFile = new FileInputStream("D:\\VCITY\\Java Class\\24th Jan 26\\test.xlsx");
        Workbook myWorkBook = WorkbookFactory.create(myFile);
        Sheet mySheet = myWorkBook.getSheet("Sheet3");
        //read whole data
        //row-->0-1  cell-->0-3
        //for row-->outer for loop
        for (int i = 0; i <= 1; i++) {
            //inner for loop-->cell
            for (int j = 0; j <= 3; j++) {
                String myData = mySheet.getRow(i).getCell(j).getStringCellValue();
                System.out.print(myData + "  ");
            }
            System.out.println();
        }

    }
}
