class Timber {
    int timberID;
    Zone zone;
    
    String kind;
    float weight;
    String status;
    float height;
    int quantity;
    int price;
    String cutDate;

    Timber next; 

    public Timber(int timberID, Zone zone, String kind, float weight,
                  String status, float height, int quantity, int price, String cutDate) {
        this.timberID = timberID;
        this.zone = zone;
        this.kind = kind;
        this.weight = weight;
        this.status = status;
        this.height = height;
        this.quantity = quantity;
        this.price = price;
        this.cutDate = cutDate;
        this.next = null;
    }

    public static boolean isValidZone(String zoneInput) {
        return Zone.isValid(zoneInput);
    }

    
    public static boolean isValidKind(String kind) {
        if (kind == null || kind.trim().isEmpty()) {
            return false; 
        }
        
      
        return kind.matches("[a-zA-Z\\s]+");
    }

    
    public static boolean isValidWeight(float weight) {
        return weight > 0; 
    }


    public static boolean isValidHeight(float height) {
        return height > 0; 
    }

    
    public static boolean isValidQuantity(int quantity) {
        return quantity >= 0; 
    }

   
    public static boolean isValidPrice(int price) {
        return price >= 0; 
    }

   
    public static Zone parseZone(String zoneInput) {
        return Zone.fromString(zoneInput);
    }

    public char getZoneAsChar() {
        return this.zone.name().charAt(0);
    }
}