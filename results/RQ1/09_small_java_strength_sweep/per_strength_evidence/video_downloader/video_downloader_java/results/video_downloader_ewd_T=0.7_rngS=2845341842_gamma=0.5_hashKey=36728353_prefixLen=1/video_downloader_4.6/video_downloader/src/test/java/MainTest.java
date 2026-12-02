import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.Downloader downloader;

    @BeforeEach
    void setUp() {
        downloader = new Main.Downloader();
    }

    @Test
    void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // If the program reaches here without crashing or throwing an exception, it has succeeded
    }

    @Test
    void testProgressLifecycleToCompleted() {
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com",
                Main.Format.MP4,
                "output_file");
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // Start: PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress: 0 -> 25
        downloader.tick(); // Progress: 25 -> 50
        downloader.tick(); // Progress: 50 -> 75
        downloader.tick(); // Progress: 75 -> 100
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com",
                Main.Format.WEBM,
                "Demo file!!!");
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com",
                Main.Format.WEBM,
                "Demo file!!!");  // Same desired name and format

        Main.Task task1 = downloader.enqueue(request1);
        downloader.enqueue(request2); // Normalizes to "demo_file.webm", then appends "_1" to become "demo_file_1.webm"

        downloader.tick(); // Start: PENDING -> RUNNING at progress 0
        downloader.tick(); // Progress: 0 -> 25
        downloader.cancel(task1); // Cancel the running task with current progress 25%

        downloader.tick(); // Next PENDING task does not immediately advance
        downloader.tick(); // Start: PENDING -> RUNNING at progress 0
        downloader.tick(); // Progress: 0 -> 25
        downloader.tick(); // Progress: 25 -> 50
        downloader.tick(); // Progress: 50 -> 75
        downloader.tick(); // Progress: 75 -> 100
        downloader.tick(); // Completion after reaching 100%

        // First task remains canceled and frozen at 25% progress
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        // First task has the safe and unique output name
        assertEquals("demo_file.webm", task1.getOutputName());

        // Second task completes successfully
        Main.Task secondTask = downloader.tasks.get(1); // Access internal list directly to check second task state
        assertEquals(100, secondTask.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, secondTask.getStatus());

        // Second task has the safe and unique output name
        assertEquals("demo_file_1.webm", secondTask.getOutputName());
    }

    @Test
    void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com")); // Valid HTTP/HTTPS URLs with a non-empty host and any optional path
        assertTrue(Main.isValidUrl("http://example.org")); // Valid HTTP/HTTPS URLs with a non-empty host and any optional path
        assertTrue(Main.isValidUrl("https://example.org/valid/path/file.ext")); // Valid HTTP/HTTPS URLs with a non-empty host and any optional path

        assertFalse(Main.isValidUrl("ftp://example.org")); // Invalid if scheme is not http/https
        assertFalse(Main.isValidUrl("https://")); // Empty host is not allowed, host must be present and non-empty
    }
}