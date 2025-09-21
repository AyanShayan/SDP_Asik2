public class FactoryMethod {
    public static void main(String[] args) {
        ReportFactory pdfFactory = new PdfReportFactory();
        pdfFactory.printReport();

        ReportFactory excelFactory = new ExcelReportFactory();
        excelFactory.printReport();
    }
}