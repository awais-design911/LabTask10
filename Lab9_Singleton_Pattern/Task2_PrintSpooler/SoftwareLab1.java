public class SoftwareLab1 {
    private final PrintSpooler spooler = PrintSpooler.getInstance();

    public PrintSpooler getSpooler() { return spooler; }

    public void submitJobs() {
        spooler.addPrintJob("SoftwareLab1", "Lab Manual - Software Construction.pdf");
        spooler.addPrintJob("SoftwareLab1", "Assignment 02 - Refactoring.docx");
    }
}
