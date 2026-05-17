import java.util.ArrayList;

class TimberStore{
    Timber head;

    void add(Timber newTimber) {
        if (timberExists(newTimber.timberID)) {
            System.out.println("Error: Timber ID " + newTimber.timberID + " already exists!");
            return;
        }
        
        if (this.head == null) {
            this.head = newTimber;
        } else {
            Timber temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newTimber;
        }
        System.out.println("Record added successfully!");
    }

    void displayZoneRecords(char zone){
        ArrayList<Timber> zoneWiseRecords = new ArrayList<>();
        if(this.head == null){
            System.out.println("List is empty");
            return;
        }

        Timber temp = this.head;
        while(temp != null){
            if(temp.zone.name().charAt(0) == zone){
                zoneWiseRecords.add(temp);
            }
            temp = temp.next;
        }

        if (zoneWiseRecords.isEmpty()) {
            System.out.println("No records found for zone: " + zone);
        } else {
            for (Timber t : zoneWiseRecords) {
                System.out.println("ID: " + t.timberID +
                                   ", Kind: " + t.kind +
                                   ", Quantity: " + t.quantity +
                                   ", Price: " + t.price);
            }
        }
    }



    void displayTimberKindRecord(String kind){
        ArrayList<Timber> kindWiseRecords = new ArrayList<>();
        if(this.head == null){
            System.out.println("List is Empty!");
            return;
        }

        Timber temp = this.head;
        while(temp != null){
            if(temp.kind.equals(kind)){
                kindWiseRecords.add(temp);
            }
            temp = temp.next;
        }

        if (kindWiseRecords.isEmpty()) {
            System.out.println("No records found for kind: " + kind);
        } else {
            for (Timber t : kindWiseRecords) {
                System.out.println("ID: " + t.timberID +
                                   ", Kind: " + t.kind +
                                   ", Quantity: " + t.quantity +
                                   ", Price: " + t.price);
            }
        }
    }



    public void displayLowStockRecords() {

    if (this.head == null) {
        System.out.println("No records available.");
        return;
    }

    Timber temp = head;
    boolean found = false;

    System.out.println("\n--- Low Stock Records (Quantity < 100) ---");

    while (temp != null) {

        if (temp.quantity < 100) {
            found = true;

            System.out.println("Timber ID: " + temp.timberID);
            System.out.println("Zone: " + temp.zone.name());
            System.out.println("Kind: " + temp.kind);
            System.out.println("Quantity: " + temp.quantity);
            System.out.println("Price: " + temp.price);
            System.out.println("--------------------------");
        }

        temp = temp.next;
    }

    if (!found) {
        System.out.println("No low stock records found.");
    }
}



void deleteTimberRecord(int timberID){
    if(this.head == null){
        System.out.println("List is Empty");
        return;
    }

    Timber current = findTimberById(timberID);
   
    if (current == null) {
        System.out.println("Timber Record not Found: " + timberID);
        return;
    }

    Timber prev = null;
    Timber temp = this.head;
    
    while(temp != null){
        if(temp.timberID == timberID){
            break;
        }
        prev = temp;
        temp = temp.next;
    }

    if (current == head) {
        head = head.next;
    }
    else {
        prev.next = current.next;
    }

    System.out.println("Timber Record Successfully Deleted: " + timberID);
}



    void salesUpdate(int timberID, int quantityToSell) {
        if (this.head == null) {
            System.out.println("List is Empty");
            return;
        }

        Timber current = findTimberById(timberID);
       
        if (current == null) {
            System.out.println("Error: Timber ID not found in the system!");
            return;
        }

        if (quantityToSell > current.quantity) {
            System.out.println("\n===== SALES ERROR =====");
            System.out.println("Error: Cannot sell " + quantityToSell + " units!");
            System.out.println("Available Quantity: " + current.quantity);
            System.out.println("Requested Quantity: " + quantityToSell);
            System.out.println("======================\n");
            return;
        }

        current.quantity -= quantityToSell;

       
        System.out.println("\n===== SALES REPORT =====");
        System.out.println("Timber ID: " + current.timberID);
        System.out.println("Kind: " + current.kind);
        System.out.println("Zone: " + current.zone.name());
        System.out.println("Quantity Sold: " + quantityToSell);
        System.out.println("Unit Price: " + current.price);
        System.out.println("Total Sale Amount: " + (quantityToSell * current.price));
        System.out.println("Remaining Quantity: " + current.quantity);
        System.out.println("Status: " + current.status);
        System.out.println("========================\n");
    }


    void generateInventoryReport() {
        if (this.head == null) {
            System.out.println("No inventory records to display.");
            return;
        }

        ArrayList<Timber> allRecords = new ArrayList<>();
        Timber temp = this.head;

       
        while (temp != null) {
            allRecords.add(temp);
            temp = temp.next;
        }

        System.out.println("\n" + "=".repeat(120));
        System.out.println("                           TIMBER STORE INVENTORY REPORT");
        System.out.println("=".repeat(120));

     
        System.out.printf("%-8s %-8s %-15s %-10s %-12s %-10s %-12s %-10s %-8s\n", 
            "ID", "Zone", "Kind", "Quantity", "Unit Price", "Inventory", "Status", "Weight", "Height");
        System.out.println("-".repeat(120));

        int totalQuantity = 0;
        long totalInventoryValue = 0;
        int recordCount = 0;

        for (Timber t : allRecords) {
            int inventoryValue = t.quantity * t.price;
            System.out.printf("%-8d %-8c %-15s %-10d %-12d %-10d %-12s %-10.1f %-8.1f\n",
                t.timberID, t.zone.name().charAt(0), t.kind, t.quantity, t.price, inventoryValue, 
                t.status, t.weight, t.height);
            
            totalQuantity += t.quantity;
            totalInventoryValue += inventoryValue;
            recordCount++;
        }

        System.out.println("-".repeat(120));

        
        double averageQuantity = (double) totalQuantity / recordCount;
        double averagePrice = (double) totalInventoryValue / totalQuantity;

       
        System.out.println("\n" + "=".repeat(120));
        System.out.println("                              INVENTORY SUMMARY");
        System.out.println("=".repeat(120));
        System.out.printf("Total Number of Records      : %d\n", recordCount);
        System.out.printf("Total Quantity in Stock      : %d units\n", totalQuantity);
        System.out.printf("Total Inventory Value        : Rs. %,d\n", totalInventoryValue);
        System.out.printf("Average Quantity per Item    : %.2f units\n", averageQuantity);
        System.out.printf("Average Unit Price           : Rs. %.2f\n", averagePrice);
        System.out.println("=".repeat(120));

        
        System.out.println("\nZONE-WISE SUMMARY:");
        System.out.println("-".repeat(60));
        ArrayList<Zone> zones = new ArrayList<>();
        for (Timber t : allRecords) {
            if (!zones.contains(t.zone)) {
                zones.add(t.zone);
            }
        }

        for (Zone zone : zones) {
            int zoneQuantity = 0;
            long zoneValue = 0;
            int zoneCount = 0;

            for (Timber t : allRecords) {
                if (t.zone == zone) {
                    zoneQuantity += t.quantity;
                    zoneValue += (t.quantity * t.price);
                    zoneCount++;
                }
            }

            System.out.printf("Zone %c : Records=%d, Quantity=%d units, Inventory Value=Rs. %,d\n",
                zone.name().charAt(0), zoneCount, zoneQuantity, zoneValue);
        }

        
        System.out.println("\nKIND-WISE SUMMARY:");
        System.out.println("-".repeat(60));
        ArrayList<String> kinds = new ArrayList<>();
        for (Timber t : allRecords) {
            if (!kinds.contains(t.kind)) {
                kinds.add(t.kind);
            }
        }

        for (String kind : kinds) {
            int kindQuantity = 0;
            long kindValue = 0;
            int kindCount = 0;

            for (Timber t : allRecords) {
                if (t.kind.equals(kind)) {
                    kindQuantity += t.quantity;
                    kindValue += (t.quantity * t.price);
                    kindCount++;
                }
            }

            System.out.printf("%-15s : Records=%d, Quantity=%d units, Inventory Value=Rs. %,d\n",
                kind, kindCount, kindQuantity, kindValue);
        }

        System.out.println("=".repeat(120) + "\n");
    }
    
    Timber findTimberById(int timberID) {
        Timber temp = this.head;
        while (temp != null) {
            if (temp.timberID == timberID) {
                return temp;
            }
            temp = temp.next;
        }
        return null;
    }

    
    boolean timberExists(int timberID) {
        return findTimberById(timberID) != null;
    }
    
    
    
    
    
    
    }



