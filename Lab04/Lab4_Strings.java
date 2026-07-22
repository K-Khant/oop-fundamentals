public class Lab4_Strings {
    public static void main(String[] args) {
        // Data cleaning
        String data = "   LogID: 5821103   ";
        String trimmed = data.trim();
        int colonIndex = trimmed.indexOf(":");
        String extracted = trimmed.substring(colonIndex + 2);
        
        System.out.println("After trim: "+ extracted);

        //Case Conversion
        String upper = trimmed.toUpperCase();
        System.out.println("After convert: " + upper);

        //Formatted Report
        int length = upper.length();
        System.out.println("Length of string: " + length);
        System.out.printf("| ID: %s | Length: %d |\n", upper, length);
    }
}
