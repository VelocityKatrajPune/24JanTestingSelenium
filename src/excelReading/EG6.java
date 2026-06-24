package excelReading;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class EG6 {
    public static void main(String[] args) throws IOException {
        FileInputStream myFile = new FileInputStream("D:\\VCITY\\Java Class\\24th Jan 26\\test.xlsx");
        Workbook myWorkBook = WorkbookFactory.create(myFile);
        Cell myCell;
        Sheet mySheet = myWorkBook.getSheet("Sheet4");
        for (int i = 0; i <= 1; i++) {
            //inner for loop-->cell-->0-3
            for (int j = 0; j <= 3; j++) {
                myCell = mySheet.getRow(i).getCell(j);

                CellType myCellType = myCell.getCellType();//NUMERIC, STRING, BOOLEAN, BLANK
                if (myCellType == CellType.STRING) {
                    String myValue = myCell.getStringCellValue();
                    System.out.print(myValue + "  ");
                } else if (myCellType == CellType.NUMERIC) {
                    double myValue = myCell.getNumericCellValue();
                    System.out.print(myValue + "  ");
                } else if (myCellType == CellType.BOOLEAN) {
                    boolean myValue = myCell.getBooleanCellValue();
                    System.out.print(myValue + "  ");
                } else if (myCellType == CellType.BLANK) {
                    System.out.print("#");
                } else {
                    System.out.println("unknown cell type");
                }
            }
            System.out.println();

        }

    }
}
