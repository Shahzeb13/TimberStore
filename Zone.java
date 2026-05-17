// Enum for valid zones
public enum Zone {
    A, B, C, D;
    
    // Method to convert uppercase string to Zone enum
    public static Zone fromString(String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        
        value = value.toUpperCase(); // Convert to uppercase
        
        try {
            return Zone.valueOf(value);
        } catch (IllegalArgumentException e) {
            return null; // Invalid zone
        }
    }
    
  
    public static boolean isValid(String zone) {
        return fromString(zone) != null;
    }
}
