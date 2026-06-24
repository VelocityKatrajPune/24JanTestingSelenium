package excelReading;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class EG3 {
    public static void main(String[] args) throws IOException {
        FileInputStream myFile = new FileInputStream("D:\\VCITY\\Java Class\\24th Jan 26\\test.xlsx");

        Workbook myWorkBook = WorkbookFactory.create(myFile);
        Sheet mySheet = myWorkBook.getSheet("Sheet3");
        //how to read complete row...
        for (int i = 0; i <= 3; i++) {//0,1,2,3
            String myValue = mySheet.getRow(0).getCell(i).getStringCellValue();
            System.out.print(myValue + "  ");
        }


    }
}
