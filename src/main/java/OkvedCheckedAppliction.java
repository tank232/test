import java.io.IOException;
import java.util.Arrays;
import java.util.Optional;


public class OkvedCheckedAppliction {

    /**
     * Сheck if the phone number matches the code
     *
     * @param args the phone number
     */
    public static void main(String[] args) {
        String phoneNumber = Arrays.toString(args);
        MobileNumber mobileNumber = RussianMobileNumberNormalizer.normalizePhoneNumber(phoneNumber);
        if(!mobileNumber.isNormalize())
        {
            System.out.println(mobileNumber.Error());
            return;
        }
        MobileNumberMatched mobileNumberMatched = new MobileNumberMatched(mobileNumber.number());
        OkvedChecked okvedChecked = new OkvedChecked(mobileNumberMatched);
        LargeJsonDownloader largeJsonDownloader = new LargeJsonDownloader(okvedChecked);
        String url = "https://github.com/bergstar/testcase/blob/master/okved.json";
        try {
            Optional<OkvedEntry> okvedEntry = largeJsonDownloader.downloadJsonInChunks(url);
            if (!okvedEntry.isPresent()) {
                System.out.println("Совпадение  code: " + okvedEntry.get().code() +"  name:"+okvedEntry.get().name());
            } else {
                System.out.println("Совпадений нет");
            }
        } catch (IOException e) {
            System.err.println("Ошибка скачивания файла : " + e.getMessage());
        }
    }


}
