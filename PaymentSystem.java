import java.util.ArrayList;
import java.util.UUID;

interface Payment {
    String payAmount();
}

class UPIPayment implements Payment {
    @Override
    public String payAmount() {
        System.out.println("Processing payment via UPI...");
        String transactionId = "TXN-UPI-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        System.out.println("UPI Payment Successful. ID: " + transactionId);
        return transactionId;
    }
}

class CardPayment implements Payment {
    @Override
    public String payAmount() {
        System.out.println("Processing payment via Credit/Debit Card...");
        String transactionId = "TXN-CARD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        System.out.println("Card Payment Successful. ID: " + transactionId);
        return transactionId;
    }
}

public class PaymentSystem {
    public static void main(String[] args) {
        
        ArrayList<String> transactionList = new ArrayList<>();

        Payment upiPayment = new UPIPayment();
        Payment cardPayment = new CardPayment();

        System.out.println("--- Initiating Transactions ---");
        
        transactionList.add(upiPayment.payAmount());
        System.out.println();
        transactionList.add(cardPayment.payAmount());

        System.out.println("\n--- Stored Transaction IDs in ArrayList ---");
        for (String id : transactionList) {
            System.out.println(id);
        }
    }
}