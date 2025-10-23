package view;

import model.Invoice;
import model.Item;
import model.Formatting;
import model.Notification;

public class Main {
    public static void main(String[] args) {
        
        Invoice invoice = new Invoice("Melissa Graciano");
        invoice.addItem(new Item("Produto A", 2, 50));
        invoice.addItem(new Item("Produto B", 3, 30));
        
        
        
        Formatting formatter = new Formatting();
        Notification notifier = new Notification();
    
        
        System.out.println(formatter.formatInvoice(invoice));

       
        notifier.sendByEmail("melissa123gf@gmail.com", invoice, formatter);
    }
}
