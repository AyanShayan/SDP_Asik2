interface Report {
    void generate();
}

class PdfReport implements Report {
    @Override
    public void generate() {
        System.out.println("Generating a PDF Report...");
    }
}

class ExcelReport implements Report {
    @Override
    public void generate() {
        System.out.println("Generating an Excel Report...");
    }
}


abstract class ReportFactory {
    public abstract Report createReport();

    public void printReport() {
        Report report = createReport();
        report.generate();
    }
}

class PdfReportFactory extends ReportFactory {
    @Override
    public Report createReport() {
        return new PdfReport();
    }
}

class ExcelReportFactory extends ReportFactory {
    @Override
    public Report createReport() {
        return new ExcelReport();
    }
}


