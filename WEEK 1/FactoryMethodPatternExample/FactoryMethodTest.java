public class FactoryMethodTest {

    public static void main(String[] args) {

        System.out.println("---- Factory Method Pattern Test ----");

        // Create a Word document using its factory
        DocumentFactory wordFactory = new WordDocumentFactory();
        wordFactory.openDocument();

        // Create a PDF document using its factory
        DocumentFactory pdfFactory = new PdfDocumentFactory();
        pdfFactory.openDocument();

        // Create an Excel document using its factory
        DocumentFactory excelFactory = new ExcelDocumentFactory();
        excelFactory.openDocument();

        System.out.println("\nAll documents created and opened using their respective factories.");
    }
}