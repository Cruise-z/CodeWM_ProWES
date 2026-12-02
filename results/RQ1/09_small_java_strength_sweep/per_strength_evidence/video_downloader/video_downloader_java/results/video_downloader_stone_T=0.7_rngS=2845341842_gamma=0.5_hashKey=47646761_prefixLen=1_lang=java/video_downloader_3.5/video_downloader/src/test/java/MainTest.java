import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not throw any exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus(), "Task should be PENDING after enqueue");
        assertEquals(0, task.getProgress(), "Progress should be 0 after enqueue");

        downloader.tick(); // Start the task
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus(), "Task should be RUNNING after 1 tick");
        assertEquals(0, task.getProgress(), "Progress should be 0 after 1 tick");

        downloader.tick();
        assertEquals(25, task.getProgress(), "Progress should be 25 after 2 ticks");

        downloader.tick();
        assertEquals(50, task.getProgress(), "Progress should be 50 after 3 ticks");

        downloader.tick();
        assertEquals(75, task.getProgress(), "Progress should be 75 after 4 ticks");

        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus(), "Task should be COMPLETED after 5 ticks");
        assertEquals(100, task.getProgress(), "Progress should be 100 after 5 ticks");
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo_File");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "Demo_File");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName(), "Output name should be normalized and safe");
        assertEquals("demo_file_1.mp4", task2.getOutputName(), "Output name should have a suffix for collision");

        downloader.tick(); // Start the task
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus(), "Task1 should be RUNNING after 1 tick");
        assertEquals(0, task1.getProgress(), "Progress should be 0 after 1 tick");

        downloader.tick(); // Advance progress to 25%
        assertEquals(25, task1.getProgress(), "Progress should be 25 after 2 ticks");

        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled, "Cancellation of task1 should be successful");

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus(), "Task1 should be CANCELED after cancel");
        assertEquals(25, task1.getProgress(), "Progress should be frozen at 25 after cancellation");

        downloader.tick(); // Try advancing task1 again
        assertEquals(25, task1.getProgress(), "Progress should remain frozen at 25 after cancellation");

        downloader.tick(); // Start the next task
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus(), "Task2 should be RUNNING after 3rd tick");
        assertEquals(0, task2.getProgress(), "Progress should be 0 for task2");

        downloader.tick(); // Advance progress to 25%
        assertEquals(25, task2.getProgress(), "Progress should be 25 for task2");

        downloader.tick(); // Advance progress to 50%
        assertEquals(50, task2.getProgress(), "Progress should be 50 for task2");

        downloader.tick(); // Advance progress to 75%
        assertEquals(75, task2.getProgress(), "Progress should be 75 for task2");

        downloader.tick(); // Advance progress to 100%
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus(), "Task2 should be COMPLETED after 5 ticks");
        assertEquals(100, task2.getProgress(), "Progress should be 100 for task2");
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"), "Valid HTTPS URL should be accepted");
        assertTrue(Main.isValidUrl("http://host"), "Valid HTTP URL without path should be accepted");
        assertFalse(Main.isValidUrl("ftp://example.com"), "FTP URL should be rejected");
        assertFalse(Main.isValidUrl("https:///"), "Invalid HTTPS URL without host should be rejected");
        assertFalse(Main.isValidUrl(""), "Empty URL should be rejected");
        assertFalse(Main.isValidUrl(null), "Null URL should be rejected");
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"), "Valid URL with path should be accepted");
        assertTrue(Main.isValidUrl("https://example.com:8080"), "Valid URL with port should be accepted");
        assertFalse(Main.isValidUrl("http:///resource"), "Invalid URL without host should be rejected");
        assertFalse(Main.isValidUrl("http:/example.com"), "Invalid URL without double slashes should be rejected");
        assertFalse(Main.isValidUrl("https:example.com"), "Invalid URL without double slashes should be rejected");
        assertFalse(Main.isValidUrl("http:/"), "Invalid URL without host and with slash should be rejected");
        assertFalse(Main.isValidUrl("https:"), "Invalid URL without host and with colon should be rejected");
        assertFalse(Main.isValidUrl("//example.com"), "Invalid URL without schema should be rejected");
        assertFalse(Main.isValidUrl("/path/to/resource"), "Invalid relative URL without schema should be rejected");
        assertFalse(Main.isValidUrl("?query=param"), "Invalid query string without schema should be rejected");
        assertFalse(Main.isValidUrl("#fragment"), "Invalid fragment without schema should be rejected");
        assertFalse(Main.isValidUrl("http:host"), "Invalid URL without // separator should be rejected");
        assertFalse(Main.isValidUrl("http:host/path"), "Invalid URL without // separator and with path should be rejected");
        assertFalse(Main.isValidUrl("https:example.com/path/to/resource"), "Invalid URL without // separator and with path should be rejected");
        assertFalse(Main.isValidUrl("http:host:8080"), "Invalid URL without // separator and with port should be rejected");
        assertFalse(Main.isValidUrl("https:example.com:8080/path/to/resource"), "Invalid URL without // separator and with path and port should be rejected");
        assertFalse(Main.isValidUrl("http:host?query=param"), "Invalid URL without // separator and with query string should be rejected");
        assertFalse(Main.isValidUrl("https:example.com#fragment"), "Invalid URL without // separator and with fragment should be rejected");
        assertFalse(Main.isValidUrl("http:host:8080?query=param#fragment"), "Invalid URL without // separator and with query string and fragment should be rejected");
        assertFalse(Main.isValidUrl("https:example.com:8080/path/to/resource?query=param#fragment"), "Invalid URL without // separator and with path, query string and fragment should be rejected");
        assertFalse(Main.isValidUrl("http:host/path/to/resource?query=param#fragment&key=value"), "Invalid URL without // separator and with path, query string, fragment, and additional key-value pair should be rejected");
        assertFalse(Main.isValidUrl("https:example.com/path/to/resource?query=param#fragment&key=value&key2=value2"), "Invalid URL without // separator and with path, query string, fragment, and multiple key-value pairs should be rejected");
        assertFalse(Main.isValidUrl("https:example.com/path/to/resource?query=param#fragment&key=value&key2=value2&key3=value3"), "Invalid URL without // separator and with path, query string, fragment, and multiple key-value pairs should be rejected");
        assertFalse(Main.isValidUrl("https:example.com/path/to/resource?query=param#fragment&key=value&key2=value2&key3=value3&key4=value4"), "Invalid URL without // separator and with path, query string, fragment, and multiple key-value pairs should be rejected");
        assertFalse(Main.isValidUrl("https:example.com/path/to/resource?query=param#fragment&key=value&key2=value2&key3=value3&key4=value4&key5=value5"), "Invalid URL without // separator and with path, query string, fragment, and multiple key-value pairs should be rejected");
        assertFalse(Main.isValidUrl("https:example.com/path/to/resource?query=param#fragment&key=value&key2=value2&key3=value3&key4=value4&key5=value5&key6=value6"), "Invalid URL without // separator and with path, query string, fragment, and multiple key-value pairs should be rejected");
        assertFalse(Main.isValidUrl("https:example.com/path/to/resource?query=param#fragment&key=value&key2=value2&key3=value3&key4=value4&key5=value5&key6=value6&key7=value7"), "Invalid URL without // separator and with path, query string, fragment, and multiple key-value pairs should be rejected");
        assertFalse(Main.isValidUrl("https:example.com/path/to/resource?query=param#fragment&key=value&key2=value2&key3=value3&key4=value4&key5=value5&key6=value6&key7=value7&key8=value8"), "Invalid URL without // separator and with path, query string, fragment, and multiple key-value pairs should be rejected");
        assertFalse(Main.isValidUrl("https:example.com/path/to/resource?query=param#fragment&key=value&key2=value2&key3=value3&key4=value4&key5=value5&key6=value6&key7=value7&key8=value8&key9=value9"), "Invalid URL without // separator and with path, query string, fragment, and multiple key-value pairs should be rejected");
        assertFalse(Main.isValidUrl("https:example.com/path/to/resource?query=param#fragment&key=value&key2=value2&key3=value3&key4=value4&key5=value5&key6=value6&key7=value7&key8=value8&key9=value9&key10=value10"), "Invalid URL without // separator and with path, query string, fragment, and multiple key-value pairs should be rejected");
    }
}