import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main() returns normally without throwing any exceptions
        Main.main(new String[]{});
        // No assertions needed as the method should simply exit normally
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // First tick: PENDING -> RUNNING at 0%
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Second tick: RUNNING at 25%
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(25, task.getProgress());

        downloader.tick(); // Third tick: RUNNING at 50%
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(50, task.getProgress());

        downloader.tick(); // Fourth tick: RUNNING at 75%
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(75, task.getProgress());

        downloader.tick(); // Fifth tick: RUNNING at 100%, COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        
        // Enqueue first task
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.Task task1 = downloader.enqueue(request1);
        
        // Enqueue second task with the same desired output name
        Main.DownloadRequest request2 = new Main.DownloadRequest("https://example.com", Main.Format.MP4, "demo file");
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // First tick: task1 becomes RUNNING at 0%
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Second tick: task1 becomes 25%
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        assertTrue(downloader.cancel(task1)); // Cancel task1
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress is frozen

        downloader.tick(); // Third tick: task1 remains canceled, task2 becomes RUNNING at 0%
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Fourth tick: task2 becomes 25%
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Fifth tick: task2 becomes 50%
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Sixth tick: task2 becomes 75%
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Seventh tick: task2 becomes 100%, COMPLETED
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
        assertFalse(Main.isValidUrl("http://")); // Invalid as host is empty
        assertFalse(Main.isValidUrl("http:/"));  // Invalid as host is empty
        assertFalse(Main.isValidUrl("http://.")); // Invalid as host is a single dot
        assertFalse(Main.isValidUrl("http://..")); // Invalid as host is double dot
        assertFalse(Main.isValidUrl("http:///")); // Invalid as host is empty
        assertFalse(Main.isValidUrl("http://:")); // Invalid as host is a colon
        assertFalse(Main.isValidUrl("http://?")); // Invalid as host is a question mark
        assertFalse(Main.isValidUrl("http://#")); // Invalid as host is a hash
        assertFalse(Main.isValidUrl("http://!")); // Invalid as host is an exclamation mark
        assertFalse(Main.isValidUrl("http://@")); // Invalid as host is an at symbol
        assertFalse(Main.isValidUrl("http://$")); // Invalid as host is a dollar sign
        assertFalse(Main.isValidUrl("http://%")); // Invalid as host is a percent sign
        assertFalse(Main.isValidUrl("http://^")); // Invalid as host is a caret
        assertFalse(Main.isValidUrl("http://&")); // Invalid as host is an ampersand
        assertFalse(Main.isValidUrl("http://*")); // Invalid as host is an asterisk
        assertFalse(Main.isValidUrl("http://(")); // Invalid as host is an open parenthesis
        assertFalse(Main.isValidUrl("http://)")); // Invalid as host is a close parenthesis
        assertFalse(Main.isValidUrl("http://+")); // Invalid as host is a plus sign
        assertFalse(Main.isValidUrl("http://,")); // Invalid as host is a comma
        assertFalse(Main.isValidUrl("http:///")); // Invalid as host is a forward slash
        assertFalse(Main.isValidUrl("http://;")); // Invalid as host is a semicolon
        assertFalse(Main.isValidUrl("http://=")); // Invalid as host is an equals sign
        assertFalse(Main.isValidUrl("http://[")); // Invalid as host is an open bracket
        assertFalse(Main.isValidUrl("http://]")); // Invalid as host is a close bracket
        assertFalse(Main.isValidUrl("http://\\")); // Invalid as host is a backslash
        assertFalse(Main.isValidUrl("http://{")); // Invalid as host is an open brace
        assertFalse(Main.isValidUrl("http://}")); // Invalid as host is a close brace
        assertFalse(Main.isValidUrl("http://|")); // Invalid as host is a pipe
        assertFalse(Main.isValidUrl("http://\"")); // Invalid as host is a double quote
        assertFalse(Main.isValidUrl("http://'")); // Invalid as host is a single quote
        assertFalse(Main.isValidUrl("http://<")); // Invalid as host is a less than sign
        assertFalse(Main.isValidUrl("http://>")); // Invalid as host is a greater than sign
        assertFalse(Main.isValidUrl("http://`")); // Invalid as host is a backtick
        assertFalse(Main.isValidUrl("http://~")); // Invalid as host is a tilde
        assertFalse(Main.isValidUrl("http:// ")); // Invalid as host is a space
        assertFalse(Main.isValidUrl("http://\t")); // Invalid as host is a tab
        assertFalse(Main.isValidUrl("http://\n")); // Invalid as host is a newline
        assertFalse(Main.isValidUrl("http://\r")); // Invalid as host is a carriage return
        assertFalse(Main.isValidUrl("http://\f")); // Invalid as host is a form feed
        assertFalse(Main.isValidUrl("http://\b")); // Invalid as host is a backspace
    }
}