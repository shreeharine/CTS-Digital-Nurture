public abstract class DocumentFactory {

    // The factory method - subclasses decide which Document to create
    public abstract Document createDocument();

    // A common method that uses the factory method
    public void openDocument() {
        Document doc = createDocument();
        doc.open();
    }
}