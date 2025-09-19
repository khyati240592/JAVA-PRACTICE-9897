package STRINGS;

public class Output_00003241212_Input_32400121200 {
    public static void main(String[] args) {
        String input = "32400121200";

        // Step 1: Remove trailing zeros (make sure the quotes are plain ASCII quotes!)
        String trimmed = input.replaceAll("0+$", "");  // should become "324001212"

        // Step 2: Pad to 11 digits with leading zeros
        String padded = String.format("%011d", Long.parseLong(trimmed)); // → 00003241212

        System.out.println(padded);
    }
}
