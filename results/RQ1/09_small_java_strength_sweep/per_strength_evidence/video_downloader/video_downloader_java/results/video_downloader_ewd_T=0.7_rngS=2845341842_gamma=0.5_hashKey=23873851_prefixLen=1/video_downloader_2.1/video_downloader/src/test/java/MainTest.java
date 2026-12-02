import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // Main.main returns without throwing; process exits normally with no persistent global state.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo");
        Main.Task task = downloader.enqueue(request);

        // After 1 tick on a fresh queue, the single task is RUNNING at progress 0.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 5 total ticks (1 start + 4 progress), status is COMPLETED and progress is 100.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue two tasks with the same desired name and format.
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file.mp4");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file.mp4");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Normalize names according to A09.
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Tick twice to move the first task to progress 25.
        downloader.tick();
        downloader.tick();
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());

        // Cancel the first task.
        boolean cancellationResult = downloader.cancel(task1);
        assertTrue(cancellationResult);
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress frozen.

        // Subsequent ticks do not increase its progress.
        downloader.tick();
        downloader.tick();
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        // Second task starts and completes.
        // After 1 tick, second task becomes RUNNING at progress 0.
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // After 5 total ticks (1 start + 4 progress), status is COMPLETED and progress is 100.
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // isValidUrl("https://example.com") == true;
        assertTrue(Main.isValidUrl("https://example.com"));

        // isValidUrl("http://host") == true;
        assertTrue(Main.isValidUrl("http://host"));

        // isValidUrl("ftp://example.com") == false;
        assertFalse(Main.isValidUrl("ftp://example.com"));

        // isValidUrl("https:///") == false;
        assertFalse(Main.isValidUrl("https:///"));

        // isValidUrl("http://") == false;
        assertFalse(Main.isValidUrl("http://"));

        // isValidUrl("https://example.com/path") == true;
        assertTrue(Main.isValidUrl("https://example.com/path"));
    }
}