import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // No assertion needed as main should start and return without throwing
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.Task task = downloader.enqueue(new Main.DownloadRequest(
                "http://example.com/video", Main.Format.MP4, "video"));

        assertFalse(task.isCompleted());
        assertFalse(task.isRunning());

        downloader.tick();
        assertFalse(task.isCompleted());
        assertTrue(task.isRunning());

        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        assertFalse(task.isRunning());
        assertTrue(task.isCompleted());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.Task task1 = downloader.enqueue(new Main.DownloadRequest(
                "http://example.com/video", Main.Format.MP4, "demo_file"));
        Main.Task task2 = downloader.enqueue(new Main.DownloadRequest(
                "http://example.com/video", Main.Format.MP4, "demo_file"));

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick();
        assertFalse(task1.isCompleted());
        assertTrue(task1.isRunning());

        downloader.tick();
        assertFalse(task1.isCompleted());
        assertFalse(task1.isCanceled());

        boolean cancelSuccess = downloader.cancel(task1);
        assertTrue(cancelSuccess);

        assertFalse(downloader.cancel(task1));  // Already canceled

        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        assertFalse(task1.isCompleted());
        assertTrue(task1.isCanceled());

        assertFalse(task1.getProgress() != 25);

        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        assertFalse(task1.isCompleted());
        assertFalse(task1.getProgress() != 25);

        assertFalse(task2.isCompleted());
        assertFalse(task2.isRunning());

        downloader.tick();
        assertFalse(task2.isCompleted());
        assertTrue(task2.isRunning());

        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        assertFalse(task2.isRunning());
        assertTrue(task2.isCompleted());
    }

    @Test
    public void testUrlValidationRules() {
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl(null));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
        assertFalse(Main.isValidUrl("https://."));

        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("https://host"));
        assertTrue(Main.isValidUrl("https://sub.host.com"));
        assertTrue(Main.isValidUrl("https://host/path/to/resource?query=param#fragment"));
        assertTrue(Main.isValidUrl("https://host/"));
        assertTrue(Main.isValidUrl("https://host"));
        assertTrue(Main.isValidUrl("https://host/"));
        assertTrue(Main.isValidUrl("https://host/"));
        assertTrue(Main.isValidUrl("https://host"));
        assertTrue(Main.isValidUrl("https://host/"));
        assertTrue(Main.isValidUrl("https://host"));
        assertTrue(Main.isValidUrl("https://host"));
        assertTrue(Main.isValidUrl("https://host/"));
        assertTrue(Main.isValidUrl("https://host"));
        assertTrue(Main.isValidUrl("https://host/path/to/res@ur$c&/?query=param#frag$|m&ent"));
        assertFalse(Main.isValidUrl("https:/host"));
        assertFalse(Main.isValidUrl("https:host"));
        assertFalse(Main.isValidUrl("/path/to/resource?query=param#fragment"));
        assertFalse(Main.isValidUrl("?query=param#fragment"));
        assertFalse(Main.isValidUrl("#fragment"));
    }
}