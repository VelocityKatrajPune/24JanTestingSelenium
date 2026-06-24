package excelReading;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class EG2 {
    public static void main(String[] args) throws IOException {
        //I want to read data from excel-->where is file? location-->name
        FileInputStream myFile = new FileInputStream("D:\\VCITY\\Java Class\\24th Jan 26\\test.xlsx");

        Workbook myWorkBook = WorkbookFactory.create(myFile);
        Sheet mySheet = myWorkBook.getSheet("Sheet1");
        Row myRow = mySheet.getRow(0);
        Cell myCell = myRow.getCell(0);

        CellType dataType = myCell.getCellType();// STRING BOOLEAN, NUMERIC
        System.out.println("Cell type is " + dataType);
//        String myData = myCell.getStringCellValue();
//        System.out.println(myData);


    }
}
