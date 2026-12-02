import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // A01 = public static void main(String[] args)
        Main.main(new String[]{});
        // No exception thrown, test passes
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        // A02 = public Downloader()
        // A06 = public DownloadRequest(String url, Main.Format format, String desiredOutputName)
        // A03 = public Main.Task enqueue(Main.DownloadRequest request)
        // A04 = public void tick()
        // A07 = public Main.TaskStatus getStatus()
        // A08 = public int getProgress()

        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com/video.mp4",
                Main.Format.MP4,
                "video"
        );
        Main.Task task = downloader.enqueue(request);

        // After 1 tick, task should be RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 5 total ticks, task should be COMPLETED at progress 100
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        // A02 = public Downloader()
        // A06 = public DownloadRequest(String url, Main.Format format, String desiredOutputName)
        // A03 = public Main.Task enqueue(Main.DownloadRequest request)
        // A04 = public void tick()
        // A05 = public boolean cancel(Main.Task task)
        // A09 = public String getOutputName()
        // A07 = public Main.TaskStatus getStatus()
        // A08 = public int getProgress()

        Main.Downloader downloader = new Main.Downloader();

        // Enqueue two tasks with the same desired name
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com/file.mp4",
                Main.Format.MP4,
                "demo file.mp4"
        );
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com/anotherfile.webm",
                Main.Format.WEBM,
                "demo file.mp4"
        );
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Verify safe output names
        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.webm", task2.getOutputName());

        // Tick twice to advance task1 to progress 25
        downloader.tick();
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancel task1
        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled);

        // Verify task1 is CANCELED and progress is frozen
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Tick three times, task2 should become RUNNING at progress 0, then progress to 25, 50, 75, 100
        for (int i = 0; i < 3; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(25, task2.getProgress());
        
        for (int i = 0; i < 3; i++) {
            downloader.tick();
        }
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        // A10 = public static boolean isValidUrl(String url)

        // Valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertTrue(Main.isValidUrl("https://host/path/to/resource"));

        // Invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));  // Invalid host
        assertFalse(Main.isValidUrl("http:/"));     // Invalid host
        assertFalse(Main.isValidUrl("htp://host"));  // Invalid scheme
        assertFalse(Main.isValidUrl("https:"));      // Invalid host
    }
}