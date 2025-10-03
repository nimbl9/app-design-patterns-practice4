import java.util.Scanner;

public class DocumentSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("========================");
        System.out.println("выбери тип документа (report, resume, letter, invoice): ");
        String type = scanner.nextLine().toLowerCase();

        DocumentCreator creator = null;

        switch (type) {
            case "report":
                creator = new ReportCreator();
                break;
            case "resume":
                creator = new ResumeCreator();
                break;
            case "letter":
                creator = new LetterCreator();
                break;
            case "invoice":
                creator = new InvoiceCreator();
                break;
        }

        if (creator != null) {
            Document document = creator.createDocument();
            System.out.println("========================");
            document.open();
            System.out.println("========================");
        } else {
            System.out.println("========================");
            System.out.println("неизвестный тип документа.");
            System.out.println("========================");
        }

        scanner.close();
    }
}