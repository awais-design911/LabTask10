public class Main {
    public static void main(String[] args) {
        SoftwareLab1 lab1 = new SoftwareLab1();
        NetworkingLab2 lab2 = new NetworkingLab2();

        System.out.println("Lab1 spooler hash: " + System.identityHashCode(lab1.getSpooler()));
        System.out.println("Lab2 spooler hash: " + System.identityHashCode(lab2.getSpooler()));
        System.out.println("Same spooler instance? " + (lab1.getSpooler() == lab2.getSpooler()));

        System.out.println("\n--- Submitting jobs ---");
        lab1.submitJobs();      // 2 jobs
        lab2.submitJobs();      // 1 job

        PrintSpooler spooler = PrintSpooler.getInstance();
        System.out.println("\nTotal pending jobs seen by both labs: " + spooler.getPendingJobCount());

        System.out.println("\n--- Processing in FIFO order ---");
        while (spooler.getPendingJobCount() > 0) {
            spooler.processNextJob();
        }
        System.out.println("\nPending jobs after processing: " + spooler.getPendingJobCount());
    }
}
