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
                "https://example.com/video",
                Main.Format.MP4,
                "demo_file"
        );
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // First tick: PENDING -> RUNNING at 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // 25%
        assertEquals(25, task.getProgress());

        downloader.tick(); // 50%
        assertEquals(50, task.getProgress());

        downloader.tick(); // 75%
        assertEquals(75, task.getProgress());

        downloader.tick(); // 100%
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com/video",
                Main.Format.MP4,
                "demo_file"
        );
        Main.Task task1 = downloader.enqueue(request1);

        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example2.com/video",
                Main.Format.MP4,
                "demo_file"
        );
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // First task becomes RUNNING
        downloader.tick(); // First task reaches 25%
        assertTrue(downloader.cancel(task1)); // Cancel the first task
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // No advancement on CANCELLED task
        assertEquals(25, task1.getProgress());

        downloader.tick(); // Second task becomes RUNNING
        downloader.tick();
        downloader.tick();
        downloader.tick();
        downloader.tick();
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());

        assertEquals("demo_file.mp4", task1.getOutputName()); // Normalized name
        assertEquals("demo_file_1.mp4", task2.getOutputName()); // Suffix added due to collision
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
        assertFalse(Main.isValidUrl(null));
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl("http:///path")); // No host
        assertFalse(Main.isValidUrl("http:example.com"));  // No slashes after schema
    }
}