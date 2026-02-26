import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Utility class for load OkvedEntreis
 */
public class OkvedChecked {
    private final MobileNumberMatched mobileNumberMatched;

    public OkvedChecked(MobileNumberMatched mobileNumberMatched) {
        this.mobileNumberMatched=mobileNumberMatched;
    }

    public Optional<OkvedEntry> findMatchedOkvedEntry(String chunk)
        {
            Pattern pattern = Pattern.compile("\"code\":\"(.*?)\",\",\"\"name\":\"(.*?)\"");
            Matcher matcher = pattern.matcher(chunk.replace(" ","").replace("\\",""));
            while (matcher.find()) {
               if( mobileNumberMatched.matched(matcher.group(1))) {
                   return Optional.of(new OkvedEntry(matcher.group(1), matcher.group(2)));
               }
            }
           return Optional.empty();
        }

}
