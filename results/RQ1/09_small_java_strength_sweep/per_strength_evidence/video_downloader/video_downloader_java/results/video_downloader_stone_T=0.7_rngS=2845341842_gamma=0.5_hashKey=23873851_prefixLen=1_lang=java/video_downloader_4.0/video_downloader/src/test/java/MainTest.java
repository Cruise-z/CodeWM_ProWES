import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        // A01 = public static void main(String[] args)
        Main.main(new String[]{});
        // No assertions needed as long as main does not crash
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
                "https://example.com/file.mp4", Main.Format.MP4, "demo file");

        Main.Task task = downloader.enqueue(request);

        // After 1 tick: RUNNING at progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // After 2 ticks: progress 25
        downloader.tick();
        assertEquals(25, task.getProgress());

        // After 3 ticks: progress 50
        downloader.tick();
        assertEquals(50, task.getProgress());

        // After 4 ticks: progress 75
        downloader.tick();
        assertEquals(75, task.getProgress());

        // After 5 ticks: progress 100, status COMPLETED
        downloader.tick();
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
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

        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com/file.mp4", Main.Format.MP4, "demo file");

        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com/file.mp4", Main.Format.MP4, "demo file");

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        // Enqueue two tasks with same desired name -> demo_file.mp4 and demo_file_1.mp4
        List<String> outputNames = List.of("demo_file.mp4", "demo_file_1.mp4");
        List<String> taskNames = List.of(task1.getOutputName(), task2.getOutputName());
        assertTrue(taskNames.containsAll(outputNames));

        // After 2 ticks: progress 25
        downloader.tick();
        downloader.tick();
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());

        // Cancel the first task
        boolean canceled = downloader.cancel(task1);
        assertTrue(canceled);

        // Progress frozen
        downloader.tick();
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        // Second task starts and completes
        // Tick 3: First task is CANCELED, second task starts at progress 0
        // Tick 4: progress 25
        // Tick 5: progress 50
        // Tick 6: progress 75
        // Tick 7: progress 100, status COMPLETED
        downloader.tick();
        downloader.tick();
        downloader.tick();
        downloader.tick();
        downloader.tick();

        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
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
        assertFalse(Main.isValidUrl("https:///"));  // No valid host
        assertFalse(Main.isValidUrl("https:"));     // No valid host
        assertFalse(Main.isValidUrl("http:"));      // No valid host
        assertFalse(Main.isValidUrl("htp://host"));
        assertFalse(Main.isValidUrl("https:host"));  // Missing //
    }
}