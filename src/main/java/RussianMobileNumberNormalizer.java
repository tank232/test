/**
 * Class for normalizing Russian mobile phone numbers.
 */
public class RussianMobileNumberNormalizer {

    /**
     * Normalizes a Russian mobile phone number.
     *
     * @param phoneNumber the phone number to be normalized
     * @return the normalized phone number in the format "+79XXXXXXXXX", or false if the number cannot be normalized
     */
    public static MobileNumber normalizePhoneNumber(String phoneNumber) {
        // Remove all non-digit characters from the input phone number
        String cleanedNumber = phoneNumber.replaceAll("\\D", "");

        // Check if the cleaned number has the correct length (11 digits)
        if (cleanedNumber.length() != 11) {
            return new MobileNumber("", "false: Invalid phone number length", false);
        }

        // Check if the number starts with "8" or "7"
        if (!cleanedNumber.startsWith("8") && !cleanedNumber.startsWith("7")) {
            return new MobileNumber("", "false: Phone number does not start with '8' or '7'", false);
        }

        // Convert the number to the "+79XXXXXXXXX" format
        if (cleanedNumber.startsWith("8")) {
            return new MobileNumber("+7" + cleanedNumber.substring(1), "", true);
        } else {
            return new MobileNumber("+" + cleanedNumber, "", true);
        }
    }

}