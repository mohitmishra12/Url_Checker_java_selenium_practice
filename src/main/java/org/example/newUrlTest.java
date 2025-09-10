package org.example;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public class newUrlTest {

    // List of URLs to check
    private static final String[] URLS = {
            "https://registration.lycamobile.com.au/en/activate-sim",
            "https://prepay.lycamobile.pt/en/registration/?noheaderfooter=1",
            "https://www.lycamobile.us/en/registration/",
            "https://www.lycamobile.be/en/customer-registration/",
            "https://prepay.lycamobile.dk/en/registration/?noheaderfooter=1",
            "https://prepay.lycamobile.de/en/registration/",
            "https://prepay.lycamobile.fr/en/registration/",
            "https://prepay.lycamobile.ie/en/registration/?noheaderfooter=1",
            "https://reg.lycamobile.it/ITA/Registration",
            "https://www.lyca-mobile.no/en/registration/",
            "https://prepay.lycamobile.nl/en/registration/?noheaderfooter=1",
            "https://prepay.lycamobile.se/en/user-registration/?noheaderfooter=1",
            "https://www.lycamobile.ch/en/registration/",
            "https://prepay.lycamobile.co.uk/en/registration/",
            "https://prepay.lycamobile.at/en/registration/?noheaderfooter=1"

    };

    public static void main(String[] args) {
        String excelFile = "URL_Status_Report.xlsx";

        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("URL Status");

            // Header row
            Row header = sheet.createRow(0);
            header.createCell(0).setCellValue("URL");
            header.createCell(1).setCellValue("Status Code");
            header.createCell(2).setCellValue("Result");

            // Cell styles
            CellStyle greenStyle = workbook.createCellStyle();
            greenStyle.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
            greenStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            CellStyle redStyle = workbook.createCellStyle();
            redStyle.setFillForegroundColor(IndexedColors.RED.getIndex());
            redStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            CellStyle yellowStyle = workbook.createCellStyle();
            yellowStyle.setFillForegroundColor(IndexedColors.LIGHT_YELLOW.getIndex());
            yellowStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            int rowNum = 1;

            for (String urlStr : URLS) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(urlStr);

                try {
                    URL url = new URL(urlStr);
                    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                    connection.setRequestMethod("GET");
                    connection.setConnectTimeout(5000);
                    connection.connect();

                    int statusCode = connection.getResponseCode();
                    row.createCell(1).setCellValue(statusCode);

                    Cell resultCell = row.createCell(2);
                    if (statusCode == 200) {
                        resultCell.setCellValue("Success ✅");
                        resultCell.setCellStyle(greenStyle);
                    } else {
                        resultCell.setCellValue("Fail ❌");
                        resultCell.setCellStyle(yellowStyle);
                    }

                } catch (Exception e) {
                    row.createCell(1).setCellValue("N/A");
                    Cell resultCell = row.createCell(2);
                    resultCell.setCellValue("Down 🔴");
                    resultCell.setCellStyle(redStyle);
                }
            }

            // Auto resize columns
            for (int i = 0; i < 3; i++) {
                sheet.autoSizeColumn(i);
            }

            // Write to Excel file
            try (FileOutputStream fos = new FileOutputStream(excelFile)) {
                workbook.write(fos);
            }

            System.out.println("✅ Excel Report Generated: " + excelFile);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

