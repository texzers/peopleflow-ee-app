package com.texezer.PeopleFlow.HelperClass;

import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Component
public class ExcelWriter {
    private final Logger logger = LoggerFactory.getLogger(ExcelWriter.class);
    public void writeToExcel(List<Map<String, String>> data,
                             HttpServletResponse response) throws IOException {

        SXSSFWorkbook workbook = new SXSSFWorkbook(100);
        Sheet sheet = workbook.createSheet("Report");

        Row header = sheet.createRow(0);
        int col = 0;
        for (String key : data.get(0).keySet()) {
            header.createCell(col++).setCellValue(key);
        }

        int rowNum = 1;
        for (Map<String, String> rowData : data) {
            Row row = sheet.createRow(rowNum++);
            col = 0;
            for (Object val : rowData.values()) {
                row.createCell(col++)
                        .setCellValue(val == null ? "" : val.toString());
            }
        }
        logger.info("writing completed");
        response.setContentType(
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader(
                "Content-Disposition", "attachment; filename=report.xlsx");

        workbook.write(response.getOutputStream());
        workbook.dispose();

        logger.info("File initiated to downlod");
    }
}

