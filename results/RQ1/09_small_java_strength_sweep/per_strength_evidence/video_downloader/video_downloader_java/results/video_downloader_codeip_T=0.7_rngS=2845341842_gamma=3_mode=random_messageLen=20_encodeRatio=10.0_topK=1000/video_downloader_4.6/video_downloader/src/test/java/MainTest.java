
import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        // This test checks that Main.main returns normally without throwing
        Main.main(new String[]{});
        // Since the main method is defined as doing nothing, we check that no exception is thrown.
        // This is implicit since the test passing confirms the method completes normally.
    }

    @Test
    void testProgressLifecycleToCompleted() {
        // This test checks a task progresses through its life cycle correctly from PENDING to COMPLETED
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "test_video");
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Simulate the start of a task after the initial tick
        downloader.tick();

        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Progress task through 4 ticks to reach COMPLETED
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that task cancellation freezes the progress at the moment of cancellation and tests for unique file name generation
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://example1.com", Main.Format.MP4, "Demo file!");
        Main.Task task1 = downloader.enqueue(request1);
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://example2.com", Main.Format.MP4, "Demo file!");
        Main.Task task2 = downloader.enqueue(request2);

        // Task 1 starts
        downloader.tick();

        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Progress task to 25% to check cancellation freeze behavior
        downloader.tick();

        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Cancel Task 1
        assertTrue(downloader.cancel(task1));

        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress()); // Progress should remain at the cancellation point

        // Task 2 should start after Task 1 is canceled
        downloader.tick();

        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Progress Task 2 through 4 ticks to reach COMPLETED
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        // Check output file name collision handled correctly
        assertEquals("demo_file_0.mp4", task1.getOutputName());
        assertEquals("demo_file_0_1.mp4", task2.getOutputName());
    }

    @Test
    void testUrlValidationRules() {
        // This test checks URL validation according to the rules: only http and https URLs with non-empty hosts are accepted
        assertTrue(Main.isValidUrl("https://example.com"));  // Host-only valid URL
        assertTrue(Main.isValidUrl("http://host/path/file"));  // Full URL including path
        assertTrue(Main.isValidUrl("https://host.domain/path/file"));  // Full URL including path

        assertFalse(Main.isValidUrl("ftp://example.com"));  // Protocol other than http or https
        assertFalse(Main.isValidUrl("https://"));  // Missing host in host-only URL
        assertFalse(Main.isValidUrl(null));  // Null value provided

        // Check edge cases for minimum allowed host length and valid characters
        assertTrue(Main.isValidUrl("http://x"));  // Minimal length host
        assertTrue(Main.isValidUrl("https://sub.host.com"));  // Host including subdomains
        assertTrue(Main.isValidUrl("http://x.y"));  // Host including minimal subdomains
        assertTrue(Main.isValidUrl("http://host.co.uk"));  // Host including country-code TLD
    }
}