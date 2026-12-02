import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test checks that the main entry point does not throw any exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com",
                Main.Format.MP4,
                "demo_file"
        );

        Main.Task task = downloader.enqueue(request);

        // After 1 tick, the task should be RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 4 more ticks, the task should be COMPLETED at progress 100
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();

        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com",
                Main.Format.MP4,
                "demo_file"
        );

        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com",
                Main.Format.MP4,
                "demo_file"
        );

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // First task should have output name 'demo_file.mp4'
        assertEquals("demo_file.mp4", task1.getOutputName());

        // Second task should have output name 'demo_file_1.mp4' due to collision
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Advance the first task by 2 ticks to reach progress 25
        downloader.tick(); // Running at 0
        downloader.tick(); // Running at 25

        // Cancel the first task
        assertTrue(downloader.cancel(task1));

        // Subsequent ticks should not change the progress of the canceled task
        downloader.tick(); // Should not change
        downloader.tick(); // Should not change

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // The second task should start running only after the cancellation
        downloader.tick(); // Start second task (now RUNNING at 0)
        downloader.tick(); // Running at 25
        downloader.tick(); // Running at 50
        downloader.tick(); // Running at 75
        downloader.tick(); // Completed at 100

        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());
        downloader.tick();
        assertEquals(50, task2.getProgress());
        downloader.tick();
        assertEquals(75, task2.getProgress());
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///")); // Invalid, host is empty
    }
}