package com.forms.to.angular.oracle_form.Guay_Turnosc.pdf;

import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import org.xhtmlrenderer.pdf.ITextRenderer;

import com.forms.to.angular.oracle_form.Guay_Turnosc.entities.GuayTurnos;
import com.lowagie.text.DocumentException;

@Component
public class GuayTurnoPDFGeneration {

    @Autowired
    private TemplateEngine templateEngine;

    public Map<String, String> generate(List<GuayTurnos> guayTurnos) throws IOException, DocumentException {
        Map<String, String> response = new HashMap<>();
        try {
            LocalDate currentDate = LocalDate.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yy");
            String formattedDate = currentDate.format(formatter);

            Context context = new Context();
            context.setVariable("guayTurnos", guayTurnos);
            context.setVariable("formattedDate", formattedDate);
            String processedHtml = templateEngine.process("guay_turnos_template", context);

            String pdfName = "Guay_Turnos_" + System.currentTimeMillis() + ".pdf";
            String pdfDirectory = "src/main/resources/pdf_files/guayturnos/";
            String pdfFilePath = pdfDirectory + pdfName;
            // String pdfFilePath =pdfName;

            ITextRenderer renderer = new ITextRenderer();
            renderer.setDocumentFromString(processedHtml);
            renderer.layout();

            try (FileOutputStream fos = new FileOutputStream(pdfFilePath)) {
                renderer.createPDF(fos);
            }

            Thread.sleep(3000);

            // String pdfLink = "https://angularforms.mo.vc/" + pdfFilePath;
            String pdfLink = "https://oracle.mo.vc/api/guayturnos/guayturno_pdfview?filename=" + pdfName;

            response.put("pdf_link", pdfLink);
            response.put("pdf_name", pdfFilePath);

            return response;
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
            response.put("pdf_link", null);
            response.put("pdf_name", null);
            return response;
        }
    }

}
