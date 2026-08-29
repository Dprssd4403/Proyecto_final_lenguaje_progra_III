package com.example.proyectoFinal.codehub.controller;

import com.example.proyectoFinal.codehub.service.PdfService;
import com.lowagie.text.DocumentException;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import java.io.IOException;

@Controller
public class ReportController {

    private final PdfService pdfService;

    public ReportController(PdfService pdfService) {
        this.pdfService = pdfService;
    }

    @GetMapping("/reportes/pdf")
    public void descargarPdf(HttpServletResponse response) throws DocumentException, IOException {
        pdfService.generarReporteProyectos(response);
    }
}