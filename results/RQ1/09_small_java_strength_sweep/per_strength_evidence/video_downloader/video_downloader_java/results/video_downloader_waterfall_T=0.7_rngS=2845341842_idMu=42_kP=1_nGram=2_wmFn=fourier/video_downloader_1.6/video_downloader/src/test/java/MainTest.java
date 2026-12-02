import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // This test ensures that Main.main() runs without throwing exceptions and returns normally.
        Main.main(new String[]{});
        // No assertions needed as the main method should simply return without doing anything.
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // This test verifies the lifecycle of a task from PENDING to COMPLETED.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        // First tick should start the task
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Subsequent ticks should increase progress
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // This test verifies that cancellation freezes the progress and handles safe naming collisions.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "demo_file");
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Enqueue two tasks with the same desired name
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        // Start the first task
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Advance progress to 25%
        downloader.tick();
        assertEquals(25, task1.getProgress());

        // Cancel the first task
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Further ticks should not change the canceled task's progress
        downloader.tick();
        assertEquals(25, task1.getProgress());

        // Start the second task
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Advance progress to 100% for the second task
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // This test verifies the URL validation rules.
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http://"));
        assertFalse(Main.isValidUrl("http://."));
        assertFalse(Main.isValidUrl("http://.."));
        assertFalse(Main.isValidUrl("http://../"));
        assertFalse(Main.isValidUrl("http://?"));
        assertFalse(Main.isValidUrl("http://#"));
        assertFalse(Main.isValidUrl("http://[]"));
        assertFalse(Main.isValidUrl("http://{}"));
        assertFalse(Main.isValidUrl("http://\\"));
        assertFalse(Main.isValidUrl("http:// "));
        assertFalse(Main.isValidUrl("http://%"));
        assertFalse(Main.isValidUrl("http://!"));
        assertFalse(Main.isValidUrl("http://@"));
        assertFalse(Main.isValidUrl("http://&"));
        assertFalse(Main.isValidUrl("http://="));
        assertFalse(Main.isValidUrl("http://+"));
        assertFalse(Main.isValidUrl("http://$"));
        assertFalse(Main.isValidUrl("http://,"));
        assertFalse(Main.isValidUrl("http:///"));
        assertFalse(Main.isValidUrl("http://:"));
        assertFalse(Main.isValidUrl("http://;"));
        assertFalse(Main.isValidUrl("http://?"));
        assertFalse(Main.isValidUrl("http://@"));
        assertFalse(Main.isValidUrl("http://["));
        assertFalse(Main.isValidUrl("http://]"));
        assertFalse(Main.isValidUrl("http://^"));
        assertFalse(Main.isValidUrl("http://`"));
        assertFalse(Main.isValidUrl("http://{"));
        assertFalse(Main.isValidUrl("http://}"));
        assertFalse(Main.isValidUrl("http://|"));
        assertFalse(Main.isValidUrl("http://~"));
    }
}