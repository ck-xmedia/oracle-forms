package com.forms.to.angular.oracle_form.guay_tpayuda.pdf;

import java.io.IOException;

import com.lowagie.text.DocumentException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import org.xhtmlrenderer.pdf.ITextRenderer;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import com.forms.to.angular.oracle_form.guay_manbeco.entities.GuaySubtipo;
import com.forms.to.angular.oracle_form.guay_motivos.entities.GuayMotivos;

@Component
public class GuayTpAyudaSubtipoPDFGeneration {

    @Autowired
    private TemplateEngine templateEngine;

    public Map<String, String> generate(List<Map<String, Object>> guaytpayuda, List<GuaySubtipo> guaysubtipo)
            throws IOException, DocumentException {
        Map<String, String> response = new HashMap<>();
        try {
            LocalDate currentDate = LocalDate.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yy");
            String formattedDate = currentDate.format(formatter);

            Context context = new Context();
            context.setVariable("guaytpayuda", guaytpayuda);
            context.setVariable("guaysubtipo", guaysubtipo);
            context.setVariable("formattedDate", formattedDate);
            String processedHtml = templateEngine.process("guay_tpayuda_subtipo", context);

            String pdfName = "Guay_Tpayuda_Subtipo" + System.currentTimeMillis() + ".pdf";
            String pdfDirectory = "src/main/resources/pdf_files/guaytpayuda/";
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
            String pdfLink = "https:///oracle.mo.vc/api/guaytpayuda/guaytpayuda_pdfview?filename=" + pdfName;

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
