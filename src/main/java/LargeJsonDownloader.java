import javax.net.ssl.HttpsURLConnection;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Optional;

/**
 * Class for download json
 */
public class LargeJsonDownloader {

    private final OkvedChecked okvedChecked;

    public LargeJsonDownloader(OkvedChecked okvedChecked) {
        this.okvedChecked = okvedChecked;
    }

    /**
     * Downloads a large JSON file over HTTPS by streaming data in chunks.
     *
     * @param fileUrl       HTTPS URL of the JSON file
     */
    public Optional<OkvedEntry> downloadJsonInChunks(String fileUrl)
            throws IOException {
        int chunkSize = 8 * 1024;  // 8 KB buffer
        URL url = new URL(fileUrl);
        HttpsURLConnection connection = (HttpsURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setConnectTimeout(15_000);     // 15-second connection timeout
        connection.setReadTimeout(30_000);        // 30-second read timeout

        // Check for successful response code (HTTP 200)
        int responseCode = connection.getResponseCode();
        if (responseCode != HttpsURLConnection.HTTP_OK) {
            throw new IOException("Failed to download file: HTTP " + responseCode);
        }

        // Stream the response body in chunks
        try (InputStream in = new BufferedInputStream(connection.getInputStream())) {
            byte[] buffer = new byte[chunkSize];
            int bytesRead;
            while ((bytesRead = in.read(buffer, 0, buffer.length)) != -1) {
                String chunk = new String(buffer, 0, bytesRead);
                Optional<OkvedEntry> matchedOkvedEntry = okvedChecked.findMatchedOkvedEntry(chunk);
                if (matchedOkvedEntry.isPresent()) {
                    return matchedOkvedEntry;
                }
            }
        } finally {
            connection.disconnect();
        }
        return Optional.empty();
    }
}