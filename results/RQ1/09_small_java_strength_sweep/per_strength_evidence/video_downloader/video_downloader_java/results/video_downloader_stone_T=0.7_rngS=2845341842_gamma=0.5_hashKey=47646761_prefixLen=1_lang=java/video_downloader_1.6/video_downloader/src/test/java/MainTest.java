import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that Main.main does not throw any exceptions
        Main.main(new String[0]);
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "http://example.com/video",
                Main.Format.MP4,
                "video"
        );
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Start the task
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // First progress tick
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(25, task.getProgress());

        downloader.tick(); // Second progress tick
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(50, task.getProgress());

        downloader.tick(); // Third progress tick
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(75, task.getProgress());

        downloader.tick(); // Fourth progress tick
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "http://example.com/video1",
                Main.Format.MP4,
                "demo file.mp4"
        );
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "http://example.com/video2",
                Main.Format.MP4,
                "demo file.mp4"
        );

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // Start task1
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        downloader.tick(); // First progress tick for task1
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.cancel(task1); // Cancel task1
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Subsequent ticks do not affect canceled task1
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Task2 should start now
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        downloader.tick(); // Start task2
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http://"));
    }
}