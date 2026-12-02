import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test ensures that Main.main() starts and returns normally without throwing
        Main.main(new String[]{});
        // No assertions needed as long as main does not throw an exception
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");

        Main.Task task = downloader.enqueue(request);

        // After 1 tick, the task should be RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 5 total ticks, the task should be COMPLETED at progress 100
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue two tasks with the same desired name and format
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo file");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Normalize the task names
        String expectedName1 = "demo_file.mp4";
        String expectedName2 = "demo_file_1.mp4";

        assertEquals(expectedName1, task1.getOutputName());
        assertEquals(expectedName2, task2.getOutputName());

        // After 2 ticks, task1 should be canceled at progress 25
        downloader.tick();
        downloader.tick();
        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled);
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Subsequent ticks should not affect task1, but task2 should progress
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());

        // After 5 total ticks for task2 (1 start + 4 progress), status should be COMPLETED and progress 100
        for (int i = 0; i < 3; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("https://."));
        assertFalse(Main.isValidUrl("https://.."));
        assertFalse(Main.isValidUrl("https://example..com"));
        assertFalse(Main.isValidUrl("https://.com"));
        assertFalse(Main.isValidUrl("https://example"));
        assertFalse(Main.isValidUrl("https:"));
        assertFalse(Main.isValidUrl("https://////"));
        assertFalse(Main.isValidUrl("https://////example.com"));
        assertFalse(Main.isValidUrl("https://////example.com///path/to/resource"));
        assertFalse(Main.isValidUrl("https://////example.com:80/path/to/resource"));
        // Edge cases
        assertFalse(Main.isValidUrl("https:///path/to/resource"));
        assertFalse(Main.isValidUrl("https:///path/to/resource?query=string"));
        assertFalse(Main.isValidUrl("https:///path/to/resource#fragment"));
        assertFalse(Main.isValidUrl("https:///path/to/resource?query=string#fragment"));
        assertFalse(Main.isValidUrl("https:///path/to/resource#fragment?query=string"));
        assertFalse(Main.isValidUrl("https:///path/to/resource?query=string&another=parameter"));
        assertFalse(Main.isValidUrl("https:///path/to/resource?query=string&another=parameter#fragment"));
        assertFalse(Main.isValidUrl("https:///path/to/resource#fragment&query=string&another=parameter"));
        // Valid URL with port
        assertTrue(Main.isValidUrl("https://example.com:80/path/to/resource"));
        // Valid URL with query and fragment
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource?query=string#fragment"));
        // Valid URL with multiple levels of path
        assertTrue(Main.isValidUrl("https://example.com/level1/level2/resource"));
        // Valid URL with special characters in path
        assertTrue(Main.isValidUrl("https://example.com/path_with_underscores-and.dots/resource"));
        // Valid URL with percent-encoded characters
        assertTrue(Main.isValidUrl("https://example.com/path%20with%20spaces/resource"));
        // Valid URL with query parameters
        assertTrue(Main.isValidUrl("https://example.com/search?q=video%20downloader"));
        // Valid URL with fragment
        assertTrue(Main.isValidUrl("https://example.com/documentation#section2"));
        // Valid URL with query and fragment
        assertTrue(Main.isValidUrl("https://example.com/documentation?search=topic#section2"));
        // Valid URL with multiple query parameters
        assertTrue(Main.isValidUrl("https://example.com/api?key=value&token=abc123"));
        // Valid URL with multiple fragments (although only the last one is meaningful)
        assertTrue(Main.isValidUrl("https://example.com/documentation#section1#section2"));
        // Valid URL with query and multiple fragments (only the last one is meaningful)
        assertTrue(Main.isValidUrl("https://example.com/documentation?search=topic#section1#section2"));
        // Valid URL with multiple levels of path, query, and fragment
        assertTrue(Main.isValidUrl("https://example.com/api/v1/data?key=value#section3"));
        // Valid URL with subdomains
        assertTrue(Main.isValidUrl("https://api.example.com/data"));
        // Valid URL with IP address
        assertTrue(Main.isValidUrl("https://192.168.1.1/path/to/resource"));
        // Valid URL with internationalized domain name (IDN)
        assertTrue(Main.isValidUrl("https://xn--fsq.xn--zckzah/xn--fsq.xn--zckzah.html"));
        // Valid URL with port and path
        assertTrue(Main.isValidUrl("https://example.com:8080/path/to/resource"));
        // Valid URL with port, path, query, and fragment
        assertTrue(Main.isValidUrl("https://example.com:8443/path/to/resource?query=string#fragment"));
        // Valid URL with port and query
        assertTrue(Main.isValidUrl("https://example.com:8443?query=string"));
        // Valid URL with port and fragment
        assertTrue(Main.isValidUrl("https://example.com:8443#fragment"));
        // Valid URL with port, query, and fragment
        assertTrue(Main.isValidUrl("https://example.com:8443?query=string#fragment"));
        // Valid URL with port, multiple query parameters, and fragment
        assertTrue(Main.isValidUrl("https://example.com:8443?param1=value1&param2=value2#fragment"));
        // Valid URL with port and multiple levels of path
        assertTrue(Main.isValidUrl("https://example.com:8443/level1/level2/resource"));
        // Valid URL with port and special characters in path
        assertTrue(Main.isValidUrl("https://example.com:8443/path_with_underscores-and.dots/resource"));
        // Valid URL with port and percent-encoded characters
        assertTrue(Main.isValidUrl("https://example.com:8443/path%20with%20spaces/resource"));
        // Valid URL with port and query parameters
        assertTrue(Main.isValidUrl("https://example.com:8443/search?q=video%20downloader"));
        // Valid URL with port and fragment
        assertTrue(Main.isValidUrl("https://example.com:8443/documentation#section2"));
        // Valid URL with port, query, and fragment
        assertTrue(Main.isValidUrl("https://example.com:8443/documentation?search=topic#section2"));
        // Valid URL with port and multiple query parameters
        assertTrue(Main.isValidUrl("https://example.com:8443/api?key=value&token=abc123"));
        // Valid URL with port and multiple fragments (only the last one is meaningful)
        assertTrue(Main.isValidUrl("https://example.com:8443/documentation#section1#section2"));
        // Valid URL with port, query, and multiple fragments (only the last one is meaningful)
        assertTrue(Main.isValidUrl("https://example.com:8443/documentation?search=topic#section1#section2"));
        // Valid URL with port, multiple levels of path, query, and fragment
        assertTrue(Main.isValidUrl("https://example.com:8443/api/v1/data?key=value#section3"));
        // Valid URL with port and subdomains
        assertTrue(Main.isValidUrl("https://api.example.com:8443/data"));
        // Valid URL with port and IP address
        assertTrue(Main.isValidUrl("https://192.168.1.1:8443/path/to/resource"));
        // Valid URL with port and internationalized domain name (IDN)
        assertTrue(Main.isValidUrl("https://xn--fsq.xn--zckzah:8443/xn--fsq.xn--zckzah.html"));
    }
}