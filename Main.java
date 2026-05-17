import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TimberStore store = new TimberStore();

        while (true) {
            System.out.println("\n========== TIMBER STORE MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add a New Timber Record");
            System.out.println("2. Display Records for a Given Zone");
            System.out.println("3. Display Records for a Given Kind");
            System.out.println("4. Display Low Stock Records");
            System.out.println("5. Delete Timber Record");
            System.out.println("6. Sales Update");
            System.out.println("7. Generate Inventory Report");
            System.out.println("8. Exit");
            System.out.println("====================================================");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter Timber ID: ");
                int timberID = sc.nextInt();
                sc.nextLine();
                
          
                Zone zone = null;
                boolean validZone = false;
                while (!validZone) {
                    System.out.print("Enter Zone (A, B, C, D): ");
                    String zoneInput = sc.nextLine().trim().toUpperCase();
                    
                    if (!Timber.isValidZone(zoneInput)) {
                        System.out.println("❌ Invalid Zone! Only A, B, C, D are allowed. Try again.");
                    } else {
                        zone = Timber.parseZone(zoneInput);
                        validZone = true;
                    }
                }
                
              
                String kind = null;
                boolean validKind = false;
                while (!validKind) {
                    System.out.print("Enter Kind (String only): ");
                    kind = sc.nextLine().trim();
                    
                    if (!Timber.isValidKind(kind)) {
                        System.out.println("❌ Invalid Kind! Kind cannot be empty And It Must be only String. Try again.");
                    } else {
                        validKind = true;
                    }
                }
                
                
                float weight = 0;
                boolean validWeight = false;
                while (!validWeight) {
                    System.out.print("Enter Weight (Float/Int, Kilogram): ");
                    if (sc.hasNextFloat()) {
                        weight = sc.nextFloat();
                        sc.nextLine();
                        
                        if (!Timber.isValidWeight(weight)) {
                            System.out.println("❌ Invalid Weight! Weight must be positive. Try again.");
                        } else {
                            validWeight = true;
                        }
                    } else {
                        System.out.println("❌ Invalid Input! Weight must be a number (float or int). Try again.");
                        sc.nextLine(); // Clear invalid input
                    }
                }
                
            
                System.out.print("Enter Status (In Stock / Out of Stock): ");
                String status = sc.nextLine();
                
            
                float height = 0;
                boolean validHeight = false;
                while (!validHeight) {
                    System.out.print("Enter Height (Float/Int, in Meters): ");
                    if (sc.hasNextFloat()) {
                        height = sc.nextFloat();
                        sc.nextLine();
                        
                        if (!Timber.isValidHeight(height)) {
                            System.out.println("❌ Invalid Height! Height must be positive. Try again.");
                        } else {
                            validHeight = true;
                        }
                    } else {
                        System.out.println("❌ Invalid Input! Height must be a number (float or int). Try again.");
                        sc.nextLine(); // Clear invalid input
                    }
                }
                
             
                int quantity = 0;
                boolean validQuantity = false;
                while (!validQuantity) {
                    System.out.print("Enter Quantity (Integer only): ");
                    if (sc.hasNextInt()) {
                        quantity = sc.nextInt();
                        sc.nextLine();
                        
                        if (!Timber.isValidQuantity(quantity)) {
                            System.out.println("❌ Invalid Quantity! Quantity must be non-negative. Try again.");
                        } else {
                            validQuantity = true;
                        }
                    } else {
                        System.out.println("❌ Invalid Input! Quantity must be an integer only. Try again.");
                        sc.nextLine(); // Clear invalid input
                    }
                }
                
                // ===== VALIDATE PRICE =====
                int price = 0;
                boolean validPrice = false;
                while (!validPrice) {
                    System.out.print("Enter Price (Integer only, PKR): ");
                    if (sc.hasNextInt()) {
                        price = sc.nextInt();
                        sc.nextLine();
                        
                        if (!Timber.isValidPrice(price)) {
                            System.out.println("❌ Invalid Price! Price must be non-negative. Try again.");
                        } else {
                            validPrice = true;
                        }
                    } else {
                        System.out.println("❌ Invalid Input! Price must be an integer only. Try again.");
                        sc.nextLine(); // Clear invalid input
                    }
                }
                
                // ===== VALIDATE CUT DATE =====
                System.out.print("Enter Cut Date (YYYY format or any date): ");
                String cutDate = sc.nextLine();
                
                // Create and add timber with validated data
                Timber t = new Timber(timberID, zone, kind, weight, status, height, quantity, price, cutDate);
                store.add(t);

            } else if (choice == 2) {
                System.out.print("Enter Zone (A, B, C, D): ");
                String zoneInput = sc.nextLine().trim().toUpperCase();
                
                if (!Timber.isValidZone(zoneInput)) {
                    System.out.println("❌ Invalid Zone! Only A, B, C, D are allowed.");
                } else {
                    char zone = Timber.parseZone(zoneInput).name().charAt(0);
                    System.out.println();
                    store.displayZoneRecords(zone);
                }
                
            } else if (choice == 3) {
                System.out.print("Enter Kind: ");
                String kind = sc.nextLine();
                System.out.println();
                store.displayTimberKindRecord(kind);
                
            } else if (choice == 4) {
                System.out.println();
                store.displayLowStockRecords();
                System.out.println();
                
            } else if (choice == 5) {
                System.out.print("Enter Timber ID to delete: ");
                int timberID = sc.nextInt();
                store.deleteTimberRecord(timberID);
                System.out.println();
                
            } else if (choice == 6) {
                System.out.print("Enter Timber ID to be sold: ");
                int timberID = sc.nextInt();
                
                System.out.print("Enter Quantity to be sold: ");
                int quantity = sc.nextInt();
                
                store.salesUpdate(timberID, quantity);
                
            } else if (choice == 7) {
                store.generateInventoryReport();
                
            } else if (choice == 8) {
                System.out.println("Thank you for using Timber Store Management System!");
                break;
            } else {
                System.out.println("Invalid choice! Please try again.\n");
            }
        }
    }
}