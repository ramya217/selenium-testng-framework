package com.utils;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFRow;
import java.io.FileOutputStream;

public class CreateTestData {
    public static void main(String[] args) throws Exception {
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("LoginData");

        String[][] data = {
            {"username", "password", "expected"},
            {"standard_user", "secret_sauce", "pass"},
            {"locked_out_user", "secret_sauce", "fail"},
            {"wrong_user", "wrong_pass", "fail"},
            {"standard_user", "wrong_pass", "fail"},
            {"", "", "fail"},
            {"problem_user", "secret_sauce", "pass"}
        };

        for (int i = 0; i < data.length; i++) {
            XSSFRow row = sheet.createRow(i);
            for (int j = 0; j < data[i].length; j++) {
                row.createCell(j).setCellValue(data[i][j]);
            }
        }

        FileOutputStream fos = new FileOutputStream(
            "src/test/resources/testdata/LoginData.xlsx");
        workbook.write(fos);
        workbook.close();
        System.out.println("Excel file created successfully!");
    }
}
