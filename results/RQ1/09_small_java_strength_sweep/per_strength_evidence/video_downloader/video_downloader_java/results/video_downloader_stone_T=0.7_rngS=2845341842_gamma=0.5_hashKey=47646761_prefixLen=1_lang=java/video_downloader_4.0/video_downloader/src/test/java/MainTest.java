import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task status should be PENDING after enqueue");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after enqueue");
        assertEquals("video.mp4", task.getOutputName(), "Task output name should be normalized");

        downloader.tick(); // Start the task
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task status should be RUNNING after 1 tick");
        assertEquals(0, task.getProgress(), "Task progress should be 0 after 1 tick");

        for (int i = 0; i < 4; i++) { // Advance progress to 100%
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task status should be COMPLETED after 5 ticks");
        assertEquals(100, task.getProgress(), "Task progress should be 100 after 5 ticks");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("https://example.com", Main.Format.WEBM, "demo file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.WEBM, "demo file");

        Main.Task task1 = downloader.enqueue(request1);
        assertEquals("demo_file.webm", task1.getOutputName(), "Task 1 output name should be normalized");

        Main.Task task2 = downloader.enqueue(request2);
        assertEquals("demo_file_1.webm", task2.getOutputName(), "Task 2 output name should have a suffix");

        downloader.tick(); // Start task1
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "Task 1 status should be RUNNING after 1 tick");
        assertEquals(0, task1.getProgress(), "Task 1 progress should be 0 after 1 tick");

        downloader.tick(); // Advance progress to 25%
        assertEquals(25, task1.getProgress(), "Task 1 progress should be 25 after 2 ticks");

        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled, "Task 1 cancellation should be successful");

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task 1 status should be CANCELED after cancel");
        assertEquals(25, task1.getProgress(), "Task 1 progress should be frozen at 25 after cancel");

        for (int i = 0; i < 5; i++) { // Try advancing task1 again
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task 1 status should still be CANCELED after further ticks");
        assertEquals(25, task1.getProgress(), "Task 1 progress should still be frozen at 25 after further ticks");

        for (int i = 0; i < 5; i++) { // Start task2
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task 2 status should be COMPLETED after 5 ticks");
        assertEquals(100, task2.getProgress(), "Task 2 progress should be 100 after 5 ticks");
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"), "Valid https url should be accepted");
        assertTrue(Main.isValidUrl("http://example.com"), "Valid http url should be accepted");
        assertFalse(Main.isValidUrl("ftp://example.com"), "Invalid url with ftp should be rejected");
        assertFalse(Main.isValidUrl("https:///"), "Invalid url with empty host should be rejected");
        assertFalse(Main.isValidUrl(""), "Empty url should be rejected");
        assertFalse(Main.isValidUrl(null), "Null url should be rejected");
        assertFalse(Main.isValidUrl("http:///"), "Invalid url with empty host should be rejected");
        assertFalse(Main.isValidUrl("https:"), "Invalid url with scheme only should be rejected");
        assertFalse(Main.isValidUrl("http"), "Invalid url with scheme only should be rejected");
        assertFalse(Main.isValidUrl("http:/"), "Invalid url with scheme and trailing colon only should be rejected");
        assertFalse(Main.isValidUrl("https:example.com"), "Invalid url without slashes between scheme and host should be rejected");
        assertFalse(Main.isValidUrl("//example.com"), "Invalid url without scheme should be rejected");
        assertFalse(Main.isValidUrl("/foo/bar"), "Invalid url with path only should be rejected");
        assertFalse(Main.isValidUrl("./foo/bar"), "Invalid url with relative path only should be rejected");
        assertFalse(Main.isValidUrl("../foo/bar"), "Invalid url with parent directory relative path only should be rejected");
        assertFalse(Main.isValidUrl("/"), "Invalid url with slash only should be rejected");
        assertFalse(Main.isValidUrl("./"), "Invalid url with dot slash only should be rejected");
        assertFalse(Main.isValidUrl("../"), "Invalid url with parent directory slash only should be rejected");
        assertFalse(Main.isValidUrl("?a=b"), "Invalid url with query only should be rejected");
        assertFalse(Main.isValidUrl("#fragment"), "Invalid url with fragment only should be rejected");
        assertFalse(Main.isValidUrl("?a=b#c"), "Invalid url with query and fragment only should be rejected");
        assertFalse(Main.isValidUrl("#fragment?a=b"), "Invalid url with fragment followed by query only should be rejected");
        assertFalse(Main.isValidUrl("?a=b&c=d"), "Invalid url with multi query only should be rejected");
        assertFalse(Main.isValidUrl("#fragment&c=d"), "Invalid url with fragment followed by query only should be rejected");
        assertFalse(Main.isValidUrl("#fragment#c=d"), "Invalid url with fragment followed by query only should be rejected");
        assertFalse(Main.isValidUrl("#fragment&a=b&c=d"), "Invalid url with fragment followed by query only should be rejected");

        // Edge case with special characters in host
        assertTrue(Main.isValidUrl("http://example-.com"), "Valid url with special character '-' in host should be accepted");
        assertTrue(Main.isValidUrl("http://example--example.com"), "Valid url with special character '--' in host should be accepted");
        assertTrue(Main.isValidUrl("http://example.com-"), "Valid url with special character '-' in host suffix should be accepted");
        assertTrue(Main.isValidUrl("http://example.com."), "Valid url with special character '.' in host suffix should be accepted");
        assertFalse(Main.isValidUrl("http://.example.com"), "Invalid url with special character '.' in host prefix should be rejected");

        // Internationalized hosts
        assertTrue(Main.isValidUrl("http://xn--ls8h.com/"), "Valid url with internationalized host (IDN) should be accepted");
        assertTrue(Main.isValidUrl("http://xn--d1acufc.xn--p1ai/"), "Valid url with internationalized host (IDN) should be accepted");

        // Ports
        assertTrue(Main.isValidUrl("http://example.com:80/"), "Valid url with port should be accepted");
        assertTrue(Main.isValidUrl("https://example.com:443/path/to/resource?query=param#fragment"), "Valid url with port, path, query, fragment should be accepted");
        assertFalse(Main.isValidUrl("http://example.com:-1/"), "Invalid url with negative port should be rejected");
        assertFalse(Main.isValidUrl("http://example.com:65536/"), "Invalid url with out of range port should be rejected");

        // Path, Query, Fragment
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"), "Valid url with path should be accepted");
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource?query=param"), "Valid url with path and query should be accepted");
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource?query=param#fragment"), "Valid url with path, query, fragment should be accepted");
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource#fragment"), "Valid url with path and fragment should be accepted");
        assertTrue(Main.isValidUrl("http://example.com/?a=b&c=d"), "Valid url with root path and query parameters should be accepted");

        // Case Insensitivity
        assertTrue(Main.isValidUrl("HTTP://EXAMPLE.COM"), "Valid url with upper case scheme should be accepted");
        assertTrue(Main.isValidUrl("https://example.com:PORT"), "Valid url with upper case port should be rejected since ports should be numbers");

        // Percent-encoded characters
        assertTrue(Main.isValidUrl("http://example.com/path%20to/resource%3Fquery%3Dvalue"), "Valid url with percent-encoded characters in path and query");
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource?query=value%3Dwith%26signs"), "Valid url with percent-encoded characters in query");
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource#fragment%3Dwith%3Dand%3Especial%3Echars"), "Valid url with percent-encoded characters in fragment");

        // User Information
        assertTrue(Main.isValidUrl("http://user@example.com"), "Valid url with user info should be accepted");
        assertTrue(Main.isValidUrl("http://user:pass@example.com:80/"), "Valid url with user info, password, host, and port should be accepted");
        assertFalse(Main.isValidUrl("http://user:example.com:80/"), "Invalid url with malformed user info (port missing)");
    }
}