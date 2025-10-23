package model;

public class Notification {

    // Método para enviar email, recebe o email, a invoice e o formattter
    public void sendByEmail(String email, Invoice invoice, Formatting formatter) {
        String formattedInvoice = formatter.formatInvoice(invoice);
        System.out.println("Sending invoice to " + email + ":\n" + formattedInvoice);
    }
}
