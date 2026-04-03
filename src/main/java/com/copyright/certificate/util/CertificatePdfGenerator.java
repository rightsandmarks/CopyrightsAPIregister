package com.copyright.certificate.util;

import com.copyright.certificate.Dto.CertificateData;
import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import java.io.ByteArrayOutputStream;

public class CertificatePdfGenerator {

    public static byte[] generate(CertificateData data) {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            PDPageContentStream content = new PDPageContentStream(document, page);

            content.beginText();
            content.setFont(PDType1Font.HELVETICA_BOLD, 18);
            content.newLineAtOffset(150, 750);
            content.showText("Copyright Digital Certificate");
            content.endText();

            int y = 700;
            y = writeLine(content, y, "Certificate ID: " + data.getCertificateId());
            y = writeLine(content, y, "Reference ID: " + data.getReferenceId());
            y = writeLine(content, y, "Title: " + data.getWorkTitle());
            y = writeLine(content, y, "Owner: " + data.getOwnerName());
            y = writeLine(content, y, "Timestamp: " + data.getDepositTimestamp());
            y = writeLine(content, y, "File Hash: " + data.getFileHash());

            content.close();

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            document.save(out);
            return out.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static int writeLine(PDPageContentStream content, int y, String text) throws Exception {
        content.beginText();
        content.setFont(PDType1Font.HELVETICA, 12);
        content.newLineAtOffset(50, y);
        content.showText(text);
        content.endText();
        return y - 20;
    }
}
