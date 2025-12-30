package com.texezer.PeopleFlow.HelperClass;

import com.texezer.PeopleFlow.Entity.Candidate;
import com.texezer.PeopleFlow.Pojo.AddressPojo;
import com.texezer.PeopleFlow.Pojo.CandidatePojo;
import com.texezer.PeopleFlow.Pojo.CompanyPojo;
import com.texezer.PeopleFlow.Pojo.RolePojo;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class ReadFile {

    public List<CandidatePojo> readExcel(InputStream is) {

        List<CandidatePojo> list = new ArrayList<>();

        try (Workbook workbook = new XSSFWorkbook(is)) {

            Sheet sheet = workbook.getSheetAt(0);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);
                if (row == null) continue;

                CandidatePojo candidate = new CandidatePojo();

                candidate.setName(getString(row.getCell(0)));
                candidate.setEmail(getString(row.getCell(1)));
                candidate.setPhone(getString(row.getCell(2)));
                candidate.setGender(getString(row.getCell(3)));


                AddressPojo address = new AddressPojo();
                address.setDoorNumber(getInt(row.getCell(4)));
                address.setStreet(getString(row.getCell(5)));
                address.setArea(getString(row.getCell(6)));
                address.setDistrict(getString(row.getCell(7)));
                address.setPinCode(getInt(row.getCell(8)));

                candidate.setAddressPojo(address);


                List<RolePojo> roles = Arrays.stream(getString(row.getCell(9)).split(","))
                        .map(r -> {
                            RolePojo role = new RolePojo();
                            role.setDestination(r.trim());
                            return role;
                        }).toList();

                candidate.setRole(roles);


                Set<CompanyPojo> companies = Arrays.stream(getString(row.getCell(10)).split(","))
                        .map(c -> {
                            CompanyPojo cp = new CompanyPojo();
                            cp.setCompanyName(c.trim());
                            return cp;
                        }).collect(Collectors.toSet());

                candidate.setCompany(companies);

                list.add(candidate);
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to read Excel", e);
        }

        return list;
    }

    private String getString(Cell cell) {
        return cell == null ? null : cell.toString().trim();
    }

    private Integer getInt(Cell cell) {
        return cell == null ? null : (int) cell.getNumericCellValue();
    }
}
