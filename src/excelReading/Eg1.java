package excelReading;

import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Eg1 {
    public static void main(String[] args) throws IOException {
        //I want to read data from excel-->where is file? location-->name
        FileInputStream myFile = new FileInputStream("D:\\VCITY\\Java Class\\24th Jan 26\\test.xlsx");

        //excel reading
//        String myData = WorkbookFactory.create(myFile).getSheet("Sheet1").getRow(2).getCell(1).getStringCellValue();
//        System.out.println("Data from excel "+myData);

//        double myData = WorkbookFactory.create(myFile).getSheet("Sheet2").getRow(4).getCell(1).getNumericCellValue();
//        System.out.println("Data from excel "+myData);

        boolean myData = WorkbookFactory.create(myFile).getSheet("Sheet2").getRow(1).getCell(2).getBooleanCellValue();
        System.out.println("Data from excel " + myData);




    }
}
