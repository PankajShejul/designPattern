package org.example.behavioural.command.taskqueueprocessor;

public class GenerateInvoiceCommand implements TaskCommand {
    private final String orderId;
    private final InvoiceGenerator invoiceGenerator;
    private final DocumentStore documentStore;

    public GenerateInvoiceCommand(String orderId, InvoiceGenerator invoiceGenerator, DocumentStore documentStore) {
        this.orderId = orderId;
        this.invoiceGenerator = invoiceGenerator;
        this.documentStore = documentStore;
    }


    @Override
    public void execute() {
        byte[] invoicePdf = invoiceGenerator.generate(orderId);
        documentStore.store(orderId + "-invoice.pdf", invoicePdf);
    }

    @Override
    public String getTaskType() {
        return "GENERATE_INVOICE";
    }

    @Override
    public int getMaskRetries() {
        return 3;
    }
}

class InvoiceGenerator {
    byte[] generate(String orderId) {
        return null;
    }
}

class DocumentStore {
    void store(String pdfName, byte[] pdf) {

    }
}
