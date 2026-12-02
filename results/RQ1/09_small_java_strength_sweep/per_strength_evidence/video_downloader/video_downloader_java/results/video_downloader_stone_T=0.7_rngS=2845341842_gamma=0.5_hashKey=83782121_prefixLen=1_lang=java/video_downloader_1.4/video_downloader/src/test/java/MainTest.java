import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "http://example.com/video",
                Main.Format.MP4,
                "demo_file"
        );
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // First tick: PENDING -> RUNNING at 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Second tick: Progress +25
        assertEquals(25, task.getProgress());

        downloader.tick(); // Third tick: Progress +25
        assertEquals(50, task.getProgress());

        downloader.tick(); // Fourth tick: Progress +25
        assertEquals(75, task.getProgress());

        downloader.tick(); // Fifth tick: Progress +25 -> COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "http://example.com/video1",
                Main.Format.MP4,
                "demo_file"
        );
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "http://example.com/video2",
                Main.Format.MP4,
                "demo_file"
        );

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // First tick: PENDING -> RUNNING at 0
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // Second tick: Progress +25
        assertEquals(25, task1.getProgress());

        downloader.cancel(task1); // Cancel the first task
        assertTrue(task1.getStatus() == Main.TaskStatus.CANCELED);
        assertEquals(25, task1.getProgress());

        downloader.tick(); // Third tick: No advancement for canceled task
        assertEquals(25, task1.getProgress());

        downloader.tick(); // Fourth tick: Start the second task
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        downloader.tick(); // Fifth tick: Progress +25
        assertEquals(25, task2.getProgress());

        downloader.tick(); // Sixth tick: Progress +25
        assertEquals(50, task2.getProgress());

        downloader.tick(); // Seventh tick: Progress +25
        assertEquals(75, task2.getProgress());

        downloader.tick(); // Eighth tick: Progress +25 -> COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http:"));
        assertFalse(Main.isValidUrl("http:/"));
        assertFalse(Main.isValidUrl("http:///"));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl("http:// "));
        assertFalse(Main.isValidUrl("http://example.com/path?query=string"));
        assertFalse(Main.isValidUrl("http://example.com/path#fragment"));
        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"));
        assertTrue(Main.isValidUrl("https://example.com/path/to/resource"));
        assertFalse(Main.isValidUrl("htt://example.com"));
        assertFalse(Main.isValidUrl("hhttp://example.com"));
        assertFalse(Main.isValidUrl("http://.com"));
        assertFalse(Main.isValidUrl("http://example..com"));
        assertFalse(Main.isValidUrl("http://-example.com"));
        assertFalse(Main.isValidUrl("http://example-.com"));
        assertFalse(Main.isValidUrl("http://example.com-"));
        assertFalse(Main.isValidUrl("http://example.-com"));
        assertFalse(Main.isValidUrl("http://example.com-.com"));
        assertFalse(Main.isValidUrl("http://example_com"));
        assertFalse(Main.isValidUrl("http://example,com"));
        assertFalse(Main.isValidUrl("http://example;com"));
        assertFalse(Main.isValidUrl("http://example:com"));
        assertFalse(Main.isValidUrl("http://example[com"));
        assertFalse(Main.isValidUrl("http://example]com"));
        assertFalse(Main.isValidUrl("http://example{com"));
        assertFalse(Main.isValidUrl("http://example}com"));
        assertFalse(Main.isValidUrl("http://example|com"));
        assertFalse(Main.isValidUrl("http://example\\com"));
        assertFalse(Main.isValidUrl("http://example\"com"));
        assertFalse(Main.isValidUrl("http://example<com"));
        assertFalse(Main.isValidUrl("http://example>com"));
        assertFalse(Main.isValidUrl("http://example`com"));
        assertFalse(Main.isValidUrl("http://example~com"));
        assertFalse(Main.isValidUrl("http://example!com"));
        assertFalse(Main.isValidUrl("http://example@com"));
        assertFalse(Main.isValidUrl("http://example#com"));
        assertFalse(Main.isValidUrl("http://example$com"));
        assertFalse(Main.isValidUrl("http://example%com"));
        assertFalse(Main.isValidUrl("http://example^com"));
        assertFalse(Main.isValidUrl("http://example&com"));
        assertFalse(Main.isValidUrl("http://example*com"));
        assertFalse(Main.isValidUrl("http://example(com"));
        assertFalse(Main.isValidUrl("http://example)com"));
        assertFalse(Main.isValidUrl("http://example+com"));
        assertFalse(Main.isValidUrl("http://example=com"));
        assertFalse(Main.isValidUrl("http://example?com"));
        assertFalse(Main.isValidUrl("http://example/com"));
        assertFalse(Main.isValidUrl("http://example,com"));
        assertFalse(Main.isValidUrl("http://example;com"));
        assertFalse(Main.isValidUrl("http://example:com"));
        assertFalse(Main.isValidUrl("http://example[com"));
        assertFalse(Main.isValidUrl("http://example]com"));
        assertFalse(Main.isValidUrl("http://example{com"));
        assertFalse(Main.isValidUrl("http://example}com"));
        assertFalse(Main.isValidUrl("http://example|com"));
        assertFalse(Main.isValidUrl("http://example\\com"));
        assertFalse(Main.isValidUrl("http://example\"com"));
        assertFalse(Main.isValidUrl("http://example<com"));
        assertFalse(Main.isValidUrl("http://example>com"));
        assertFalse(Main.isValidUrl("http://example`com"));
        assertFalse(Main.isValidUrl("http://example~com"));
        assertFalse(Main.isValidUrl("http://example!com"));
        assertFalse(Main.isValidUrl("http://example@com"));
        assertFalse(Main.isValidUrl("http://example#com"));
        assertFalse(Main.isValidUrl("http://example$com"));
        assertFalse(Main.isValidUrl("http://example%com"));
        assertFalse(Main.isValidUrl("http://example^com"));
        assertFalse(Main.isValidUrl("http://example&com"));
        assertFalse(Main.isValidUrl("http://example*com"));
        assertFalse(Main.isValidUrl("http://example(com"));
        assertFalse(Main.isValidUrl("http://example)com"));
        assertFalse(Main.isValidUrl("http://example+com"));
        assertFalse(Main.isValidUrl("http://example=com"));
        assertFalse(Main.isValidUrl("http://example?com"));
        assertFalse(Main.isValidUrl("http://example,com"));
        assertFalse(Main.isValidUrl("http://example;com"));
        assertFalse(Main.isValidUrl("http://example:com"));
        assertFalse(Main.isValidUrl("http://example[com"));
        assertFalse(Main.isValidUrl("http://example]com"));
        assertFalse(Main.isValidUrl("http://example{com"));
        assertFalse(Main.isValidUrl("http://example}com"));
        assertFalse(Main.isValidUrl("http://example|com"));
        assertFalse(Main.isValidUrl("http://example\\com"));
        assertFalse(Main.isValidUrl("http://example\"com"));
        assertFalse(Main.isValidUrl("http://example<com"));
        assertFalse(Main.isValidUrl("http://example>com"));
        assertFalse(Main.isValidUrl("http://example`com"));
        assertFalse(Main.isValidUrl("http://example~com"));
        assertFalse(Main.isValidUrl("http://example!com"));
        assertFalse(Main.isValidUrl("http://example@com"));
        assertFalse(Main.isValidUrl("http://example#com"));
        assertFalse(Main.isValidUrl("http://example$com"));
        assertFalse(Main.isValidUrl("http://example%com"));
        assertFalse(Main.isValidUrl("http://example^com"));
        assertFalse(Main.isValidUrl("http://example&com"));
        assertFalse(Main.isValidUrl("http://example*com"));
        assertFalse(Main.isValidUrl("http://example(com"));
        assertFalse(Main.isValidUrl("http://example)com"));
        assertFalse(Main.isValidUrl("http://example+com"));
        assertFalse(Main.isValidUrl("http://example=com"));
        assertFalse(Main.isValidUrl("http://example?com"));
        assertFalse(Main.isValidUrl("http://example,com"));
        assertFalse(Main.isValidUrl("http://example;com"));
        assertFalse(Main.isValidUrl("http://example:com"));
        assertFalse(Main.isValidUrl("http://example[com"));
        assertFalse(Main.isValidUrl("http://example]com"));
        assertFalse(Main.isValidUrl("http://example{com"));
        assertFalse(Main.isValidUrl("http://example}com"));
        assertFalse(Main.isValidUrl("http://example|com"));
        assertFalse(Main.isValidUrl("http://example\\com"));
        assertFalse(Main.isValidUrl("http://example\"com"));
        assertFalse(Main.isValidUrl("http://example<com"));
        assertFalse(Main.isValidUrl("http://example>com"));
        assertFalse(Main.isValidUrl("http://example`com"));
        assertFalse(Main.isValidUrl("http://example~com"));
        assertFalse(Main.isValidUrl("http://example!com"));
        assertFalse(Main.isValidUrl("http://example@com"));
        assertFalse(Main.isValidUrl("http://example#com"));
        assertFalse(Main.isValidUrl("http://example$com"));
        assertFalse(Main.isValidUrl("http://example%com"));
        assertFalse(Main.isValidUrl("http://example^com"));
        assertFalse(Main.isValidUrl("http://example&com"));
        assertFalse(Main.isValidUrl("http://example*com"));
        assertFalse(Main.isValidUrl("http://example(com"));
        assertFalse(Main.isValidUrl("http://example)com"));
        assertFalse(Main.isValidUrl("http://example+com"));
        assertFalse(Main.isValidUrl("http://example=com"));
        assertFalse(Main.isValidUrl("http://example?com"));
    }
}