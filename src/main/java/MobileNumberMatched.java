/**
 * Class for check mobiqle number and okved code
 */
public class MobileNumberMatched {
    private final String mobileNumber;

    public MobileNumberMatched(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }


    public boolean matched(
            String code
    )
    {
        String cleanedCode = code.replaceAll("\\D", "");
        if(cleanedCode.isEmpty())
            return false;
        String ShortMobileNumber=mobileNumber.substring(mobileNumber.length()-cleanedCode.length());
        return cleanedCode.equals(ShortMobileNumber);
    }

}
