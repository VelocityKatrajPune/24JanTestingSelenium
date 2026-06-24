package excelReading;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class EG7 {
    public static void main(String[] args) throws IOException {
        FileInputStream myFile = new FileInputStream("D:\\VCITY\\Java Class\\24th Jan 26\\test.xlsx");
        Workbook myWorkBook = WorkbookFactory.create(myFile);
        Cell myCell;
        Sheet mySheet = myWorkBook.getSheet("Sheet4");

        //outer for loop-->row-->0-1
        for (int i = 0; i <= 1; i++) {
            //inner for loop-->cell-->0-3
            for (int j = 0; j <= 3; j++) {
                myCell = mySheet.getRow(i).getCell(j);
                //check if cell is null? //BLANK cell identify
                if (myCell == null) {
                    System.out.print("* ");
                    continue;
                }
                //STRING BOOLEAN NUMERIC
                CellType myCellType = myCell.getCellType();

                if (myCellType == CellType.NUMERIC) {
                    System.out.print(myCell.getNumericCellValue() + " ");
                } else if (myCellType == CellType.STRING) {
                    System.out.print(myCell.getStringCellValue() + " ");
                } else if (myCellType == CellType.BOOLEAN) {
                    System.out.print(myCell.getBooleanCellValue() + " ");
                } else {
                    System.out.print("Unknown cell type ");
                }
            }
            System.out.println();
        }
        myWorkBook.close();
        myFile.close();
    }
}
