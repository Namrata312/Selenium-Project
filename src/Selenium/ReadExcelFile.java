package Selenium;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
File file=new File("C:\\selenium\\SeleniumPractical.xlsx");
		
		//read the excel file
		FileInputStream io = new FileInputStream(file);
		
		// fetch the workbook
		XSSFWorkbook wb=new XSSFWorkbook(io);
		
		// fetch the sheet
		XSSFSheet sheet=wb.getSheet("Practical1");
		//XSSFSheet sheet=wb.getSheetAt(0);
		
		//Row 0 cell 0
		XSSFRow row0=sheet.getRow(0);
		XSSFCell cell00=row0.getCell(0);
		String id=cell00.getStringCellValue();
//		System.out.println(id);
		
		//Row 0 cell 1
	
		XSSFCell cell01=row0.getCell(1);	
		String name=cell01.getStringCellValue();
//		System.out.println(name);
		
		//row 0 cell 2
		
		XSSFCell cell02=row0.getCell(2);
		String City=cell02.getStringCellValue();
//		System.out.println(City);
		
		System.out.println(id + "||" + name + "||" + City );
		
		//row 1 cell 0
		XSSFRow row1=sheet.getRow(1);
		XSSFCell cell10=row1.getCell(0);
        double id1=cell10.getNumericCellValue();
//        System.out.println(id1);
        
		//row 1 cell 1
        XSSFCell cell11=row1.getCell(1);
       String name1=cell11.getStringCellValue();
//        System.out.println(name1);
		
        //row 1 Cell 2
        XSSFCell cell12=row1.getCell(2);
        String City1=cell12.getStringCellValue();
//        System.out.println(City1);
	   
		System.out.println(id1 + "||" + name1 + "||" + City1 );

//row 2 cell 0
		XSSFRow row2=sheet.getRow(2);
		XSSFCell cell20=row2.getCell(0);
		double id2=cell20.getNumericCellValue();
		
		//row 2 cell 1
		XSSFCell cell21=row2.getCell(1);
		String name2=cell21.getStringCellValue();
		
		//row 2 cell 2
		XSSFCell cell22=row2.getCell(2);
		String city2=cell22.getStringCellValue();
		
		System.out.println(id2 + "||" + name2 + "||" + city2 );
		
		
		
		int rowcount = sheet.getLastRowNum();
		System.out.println(rowcount);

		//rows
		for(int i=0;i<rowcount;i++)
		{
		    XSSFRow row = sheet.getRow(i);
		    int cellcount = row.getLastCellNum();
		    System.out.println();
		    for(int j=0;j<cellcount;j++)
		    {
		        XSSFCell cell = row.getCell(j);
		        if(cell.getCellType()==CellType.STRING)
		        {
		            System.out.print(row.getCell(j).getStringCellValue()+"||");
		        }
		        else if(cell.getCellType()==CellType.NUMERIC)
		        {
		            System.out.print(row.getCell(j).getNumericCellValue()+"||");
		        }
		    }
		}
	}
}



	
