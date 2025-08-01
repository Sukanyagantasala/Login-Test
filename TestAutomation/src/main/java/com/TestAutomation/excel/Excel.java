package com.TestAutomation.excel;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.*;

public class Excel {
	
	public static String getCellData(int rowNum,int colNum)
	{
		try
		{
			FileInputStream fs=new FileInputStream("C:\\Users\\HELLO\\eclipse-workspace\\TestAutomation\\src\\test\\resources\\LoginData.xlsx");
			Workbook workbook=WorkbookFactory.create(fs);
			Sheet sheet=workbook.getSheetAt(0);
			Row row=sheet.getRow(rowNum);
			Cell cell=row.getCell(colNum);
			return cell.getStringCellValue();
			
			
		}
		
		catch(Exception e)
		{
			System.out.println("Exception occured");
			return null;
		}
		
	}

}
