package org.example.util;

import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import org.example.entity.StudentData;
import org.example.entity.StudentReport;

import java.io.FileOutputStream;

public class GenerateStudentReport {
    public static String generateStudentReportPdf(StudentReport St1, StudentData St2) {
        String filePath = "Student_Report_" + St1.getStudentId() + ".pdf";

        try {
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(filePath));
            document.open();

            Font titleFont = new Font(Font.HELVETICA, 16, Font.BOLD);
            Font normalFont = new Font(Font.HELVETICA, 12);

            document.add(new Paragraph("STUDENT REPORT", titleFont));
            document.add(new Paragraph("----------------------------------"));

            document.add(new Paragraph("Name      : " + St2.getFirstname() + " " + St2.getLastname(), normalFont));
            document.add(new Paragraph("Email     : " + St2.getEmail(), normalFont));
            document.add(new Paragraph("Standard  : " + St1.getStandard(), normalFont));
            document.add(new Paragraph("Group     : " + St1.getGroupname(), normalFont));
            document.add(new Paragraph(" "));

            document.add(new Paragraph("MARKS", titleFont));
            document.add(new Paragraph("Tamil     : " + St1.getTamil()));
            document.add(new Paragraph("English   : " + St1.getEnglish()));

            switch (St1.getGroupname()) {

                case "Maths Biology":
                    document.add(new Paragraph("Maths     : " + St1.getMaths()));
                    document.add(new Paragraph("Biology   : " + St1.getBiology()));
                    document.add(new Paragraph("Physics   : " + St1.getPhysics()));
                    document.add(new Paragraph("Chemistry : " + St1.getChemistry()));
                    break;

                case "Computer Science":
                    document.add(new Paragraph("Maths     : " + St1.getMaths()));
                    document.add(new Paragraph("Physics   : " + St1.getPhysics()));
                    document.add(new Paragraph("Chemistry : " + St1.getChemistry()));
                    break;

                case "Pure Science":
                    document.add(new Paragraph("Botany    : " + St1.getBotany()));
                    document.add(new Paragraph("Zoology   : " + St1.getZoology()));
                    document.add(new Paragraph("Physics   : " + St1.getPhysics()));
                    document.add(new Paragraph("Chemistry : " + St1.getChemistry()));
                    break;

                case "Commerce":
                    document.add(new Paragraph("Accountancy      : " + St1.getMaths()));
                    document.add(new Paragraph("Business Studies : " + St1.getBusinessStudies()));
                    document.add(new Paragraph("Economics        : " + St1.getEconomics()));
                    break;
            }

            document.close();
            return filePath;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}
