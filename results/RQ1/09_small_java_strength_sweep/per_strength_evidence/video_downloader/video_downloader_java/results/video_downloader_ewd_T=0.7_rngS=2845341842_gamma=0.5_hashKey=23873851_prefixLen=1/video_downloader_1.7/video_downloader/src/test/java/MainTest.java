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
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo file");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Normalize the output names according to A09.
        String expectedOutputName1 = "demo_file.mp4";
        String expectedOutputName2 = "demo_file_1.mp4";

        assertEquals(expectedOutputName1, task1.getOutputName());
        assertEquals(expectedOutputName2, task2.getOutputName());

        // Cancel the first task after reaching progress 25 (after 2 ticks).
        downloader.tick();
        downloader.tick();
        assertTrue(downloader.cancel(task1));

        // Subsequent ticks do not increase its progress; status remains CANCELED and progress remains 25.
        downloader.tick();
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // The second task should start running after the first is canceled.
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Complete the second task.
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

        // isValidUrl("https://") == false;
        assertFalse(Main.isValidUrl("https://"));
    }
}