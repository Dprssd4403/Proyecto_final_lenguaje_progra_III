package com.example.proyectoFinal.codehub.service;

import com.example.proyectoFinal.codehub.model.Project;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.util.List;

@Service
public class PdfService {

    private final ProjectService projectService;

    public PdfService(ProjectService projectService) {
        this.projectService = projectService;
    }

    public void generarReporteProyectos(HttpServletResponse response) throws DocumentException, IOException {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=reporte_proyectos_codehub.pdf");

        Document document = new Document(PageSize.A4);
        PdfWriter.getInstance(document, response.getOutputStream());

        document.open();

        Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
        Paragraph title = new Paragraph("Reporte Empresarial - CodeHub", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);

        document.add(new Paragraph("\nListado oficial de proyectos gestionados en la plataforma:\n\n"));

        List<Project> projects = projectService.obtenerTodosLosProyectos();

        PdfPTable table = new PdfPTable(4);
        table.setWidthPercentage(100);
        table.addCell("ID");
        table.addCell("Nombre Proyecto");
        table.addCell("Descripción");
        table.addCell("Presupuesto");

        for (Project p : projects) {
            table.addCell(String.valueOf(p.getId()));
            table.addCell(p.getNombreProyecto() != null ? p.getNombreProyecto() : "N/A");
            table.addCell(p.getDescripcion() != null ? p.getDescripcion() : "N/A");
            table.addCell(p.getPresupuesto() != null ? "$" + p.getPresupuesto() : "$0.0");
        }

        document.add(table);
        document.close();
    }
}