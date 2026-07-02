# Factory Method Pattern Example

## Exercise 2: Implementing the Factory Method Pattern

### Scenario
A document management system needs to create different types of documents
(Word, PDF, Excel) without the client code needing to know the exact class
being instantiated. The Factory Method Pattern handles this.

### Files
- `Document.java` – Common interface implemented by all document types.
- `WordDocument.java`, `PdfDocument.java`, `ExcelDocument.java` – Concrete
  document classes implementing `Document`.
- `DocumentFactory.java` – Abstract factory class with the abstract
  `createDocument()` method (the "factory method").
- `WordDocumentFactory.java`, `PdfDocumentFactory.java`,
  `ExcelDocumentFactory.java` – Concrete factories, each returning its
  own type of document.
- `FactoryMethodTest.java` – Test class that uses each factory to create
  and open a document.

### How it works
1. `DocumentFactory` declares an abstract method `createDocument()` but
   doesn't decide which document type to create.
2. Each concrete factory (`WordDocumentFactory`, etc.) overrides
   `createDocument()` to return its specific document type.
3. The client code only depends on `DocumentFactory` and `Document`,
   not on the concrete classes directly — this is the core idea of the
   Factory Method Pattern.

### How to run
\`\`\`
javac Document.java WordDocument.java PdfDocument.java ExcelDocument.java DocumentFactory.java WordDocumentFactory.java PdfDocumentFactory.java ExcelDocumentFactory.java FactoryMethodTest.java
java FactoryMethodTest
\`\`\`

### Output
See `output.png` for the execution screenshot.