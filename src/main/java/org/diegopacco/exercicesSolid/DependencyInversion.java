package org.diegopacco.exercicesSolid;

interface ReporteGenerator {
    void crear();
}

class PDFGenerator implements ReporteGenerator {
    public void crear() {
        System.out.println("Generando PDF");
    }
}

class ExcelGenerator implements ReporteGenerator {
    public void crear() {
        System.out.println("Generando Excel");
    }
}
class WordGenerator implements ReporteGenerator {
    public void crear() {
        System.out.println("Generando Word");
    }
}

class ReporteService {

    private final ReporteGenerator generator;

    public ReporteService(ReporteGenerator generator) {
        this.generator = generator;
    }

    public void generar() {
        generator.crear();
    }
}
public class DependencyInversion {
    public static void main(String[] args) {
        ReporteService pdfService = new ReporteService(new PDFGenerator());
        ReporteService excelService = new ReporteService(new ExcelGenerator());

        pdfService.generar();
        excelService.generar();
    }
}
