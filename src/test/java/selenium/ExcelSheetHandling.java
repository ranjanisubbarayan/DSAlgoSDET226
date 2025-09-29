package selenium;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelSheetHandling {
	
	
	
	public static void writeExcelSheet() throws IOException {
		
		XSSFWorkbook workbook = new XSSFWorkbook(); // workbook interface
		XSSFSheet worksheet = workbook.createSheet("Sheet 1"); // worksheet will be created inside the worksheet
		
		int rowNum = 0; // always the row and column num will be set to 0
		
		for (int i=1;i<=10; i++) {
			
			Row row = worksheet.createRow(rowNum++);  // rows will be created inside the worksheet, since the row will be increased rownum++ is used
			int colNum=0;
			
			for(int j=1;j<=10;j++) {
				Cell cell =row.createCell(colNum++); // cells wil be created inside the row
				cell.setCellValue("Row "+ i + " Column "+j);  // cell values has been set. e.g, string or int or etc
			}
		}
		
		String path = System.getProperty("user.dir")+"/src/test/resources/TestData/Demo.xlsx";
		File Excelfile = new File(path); // using the above path file object will be created
		//FileOutputStream Fos = new FileOutputStream(Excelfile); i will be passing the file object to the output stream but this method will thrwo an error, if we click control space the below code will automatically solve the error
		FileOutputStream Fos=null;
		
		try {
			 Fos = new FileOutputStream(Excelfile);
			 workbook.write(Fos);//workbook needs to created to write the output stream
			 workbook.close(); // close the workbook once the above action is completed
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		finally {
			Fos.close();
		}
	}
	
	public static void readExcelSheet() throws IOException { // IO exception is used - if there is an error in path or of the path is wrong then IO exception will come
		
		String path = System.getProperty("user.dir")+"/src/test/resources/TestData/Demo.xlsx";
		File Excelfile = new File(path);
		
		FileInputStream Fis = new FileInputStream(Excelfile); // inputstream is to open an exsisting Excel sheet to read the file
		XSSFWorkbook workbook = new XSSFWorkbook(Fis);//
		XSSFSheet sheet = workbook.getSheet("Sheet 1"); // form the workbook, we are going to get the sheet
		
		Iterator<Row> row = sheet.rowIterator(); //iterator will automatically find the no of rows and columns
		
		while(row.hasNext()) { // while loop is used,so we no need to worry about the row input
			Row currRow = row.next();
			Iterator<Cell> cell = currRow.cellIterator();
			
			while(cell.hasNext()) {
				Cell currCell = cell.next(); // instead of column we are using cell
				
				System.out.print(currCell.getStringCellValue()+" ~ ");
			}
			System.out.println();
			
		}
		
		Row newRow = sheet.createRow(12);  // this will work only if we call the methos readexcel sheet
		Cell newCell = newRow.createCell(13);
		newCell.setCellValue("Vijayabharathi");
		FileOutputStream Fos = new FileOutputStream(Excelfile);
		workbook.write(Fos);
		workbook.close();
		
		
		
	}

	public static void main(String[] args) throws IOException {
		//writeExcelSheet();
		readExcelSheet();
		
		
	}
}
