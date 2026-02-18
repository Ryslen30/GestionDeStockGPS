package com.stage.GestionGPS.Services;

import com.lowagie.text.*;
import com.lowagie.text.Font;
import com.lowagie.text.pdf.*;
import com.stage.GestionGPS.Entities.Affectation;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;

@Service
public class PdfService {

    private static final Font TITLE = new Font(Font.HELVETICA, 16, Font.BOLD);
    private static final Font SUBTITLE = new Font(Font.HELVETICA, 11, Font.BOLD);
    private static final Font NORMAL = new Font(Font.HELVETICA, 10, Font.NORMAL);

    public byte[] generateAffectationPdf(Affectation a) {
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {

            Document document = new Document(PageSize.A4, 36, 36, 30, 36);
            PdfWriter.getInstance(document, baos);
            document.open();

            SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");

            // ===== Header =====
            Paragraph header = new Paragraph("BON D’AFFECTATION", TITLE);
            header.setAlignment(Element.ALIGN_CENTER);
            document.add(header);

            Paragraph ref = new Paragraph("Référence : " + safe(a.getId()), NORMAL);
            ref.setAlignment(Element.ALIGN_CENTER);
            document.add(ref);

            document.add(new Paragraph(" "));

            // ===== Info table (cadre) =====
            PdfPTable table = new PdfPTable(2);
            table.setWidthPercentage(100);
            table.setWidths(new float[]{30f, 70f});

            addRow(table, "Date d’affectation", a.getDateAffectation() != null ? df.format(a.getDateAffectation()) : "—");
            addRow(table, "Date de retour", a.getDateRetour() != null ? df.format(a.getDateRetour()) : "—");
            addRow(table, "Direction", a.getDirection() != null
                    ? safe(a.getDirection().getCode()) + " - " + safe(a.getDirection().getLibelle())
                    : "—");
            addRow(table, "Matériel (Num Série)", a.getMateriel() != null ? safe(a.getMateriel().getNumSerie()) : "—");
            addRow(table, "Responsable", a.getResponsable() != null ? safe(a.getResponsable().getCodeBureau()) : "—");
            addRow(table, "Statut", a.getStatus() != null ? a.getStatus().name() : "—");

            document.add(table);

            document.add(new Paragraph(" "));
            document.add(new Paragraph("Observations :", SUBTITLE));
            document.add(boxEmptyLines(3)); // zone vide pour écrire à la main

            document.add(new Paragraph(" "));

            // ===== Signatures (2 colonnes) =====
            PdfPTable sign = new PdfPTable(2);
            sign.setWidthPercentage(100);
            sign.setWidths(new float[]{50f, 50f});

            sign.addCell(signatureCell("Signature Responsable"));
            sign.addCell(signatureCell("Signature Réception / Direction"));

            document.add(sign);

            document.add(new Paragraph(" "));
            Paragraph footer = new Paragraph("Document généré par l’application de gestion de stock GPS.", new Font(Font.HELVETICA, 9, Font.ITALIC));
            footer.setAlignment(Element.ALIGN_CENTER);
            document.add(footer);

            document.close();
            return baos.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Erreur génération PDF", e);
        }
    }

    private void addRow(PdfPTable table, String label, String value) {
        PdfPCell c1 = new PdfPCell(new Phrase(label, SUBTITLE));
        c1.setPadding(8);
        c1.setBackgroundColor(new Color(240, 240, 240));
        c1.setBorderWidth(1);

        PdfPCell c2 = new PdfPCell(new Phrase(value, NORMAL));
        c2.setPadding(8);
        c2.setBorderWidth(1);

        table.addCell(c1);
        table.addCell(c2);
    }

    private PdfPTable boxEmptyLines(int lines) {
        PdfPTable box = new PdfPTable(1);
        box.setWidthPercentage(100);

        PdfPCell cell = new PdfPCell();
        cell.setFixedHeight(18f * lines);
        cell.setBorderWidth(1);
        cell.setPadding(8);
        box.addCell(cell);

        return box;
    }

    private PdfPCell signatureCell(String title) {
        PdfPCell cell = new PdfPCell();
        cell.setBorderWidth(1);
        cell.setPadding(10);
        cell.setFixedHeight(120);

        Paragraph p = new Paragraph(title + " :", SUBTITLE);
        cell.addElement(p);
        cell.addElement(new Paragraph(" "));
        cell.addElement(new Paragraph("Nom : ____________________", NORMAL));
        cell.addElement(new Paragraph("Signature : _______________", NORMAL));
        cell.addElement(new Paragraph("Date : ____ / ____ / ______", NORMAL));

        return cell;
    }

    private String safe(String s) {
        return (s == null || s.trim().isEmpty()) ? "—" : s;
    }
}
