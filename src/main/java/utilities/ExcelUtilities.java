package utilities;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;

public class ExcelUtilities {

    public static void updateExcel() throws Exception {

        String filePath = "C:\\\\Users\\\\Abhishek\\\\Desktop\\\\E.xls" ;
        File file = new File(filePath);

        if (!file.exists()) {
            try {
                if (file.createNewFile()) {
                    System.out.println("New file created: " + file.getName());
                } else {
                    System.out.println("File could not be created (e.g., permissions issue).");
                }
            } catch (IOException e) {
                System.err.println("An error occurred during file creation: " + e.getMessage());
            }
        } else {
            System.out.println("File already exists.");//new
        }
        FileInputStream fis=new FileInputStream(filePath);
        XSSFWorkbook WorkBook = new XSSFWorkbook(fis);
        FileOutputStream fso = new FileOutputStream(new File(filePath));
        XSSFSheet xsfSh=WorkBook.createSheet("my_new");

        WorkBook.write(fso);
        fso.close();

        }
    }

