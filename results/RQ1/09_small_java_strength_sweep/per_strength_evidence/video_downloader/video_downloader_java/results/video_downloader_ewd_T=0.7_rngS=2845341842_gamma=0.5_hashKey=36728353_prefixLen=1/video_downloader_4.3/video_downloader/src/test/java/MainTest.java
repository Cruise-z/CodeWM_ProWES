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
        // If the program reaches here without crashing or throwing an exception, it passes.
    }

    @Test
    void testProgressLifecycleToCompleted() {
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com",
                Main.Format.MP4,
                "myVideo"
        );

        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // PENDING -> RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // RUNNING -> 25
        downloader.tick(); // RUNNING -> 50
        downloader.tick(); // RUNNING -> 75
        downloader.tick(); // RUNNING -> 100
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com",
                Main.Format.MP4,
                "Demo file 1!!"
        );

        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com",
                Main.Format.MP4,
                "Demo file 1!!"
        );

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick(); // PENDING -> RUNNING
        downloader.tick(); // RUNNING -> 25
        downloader.cancel(task1); // CANCEL task1 at 25%

        downloader.tick(); // task2 should start
        downloader.tick(); // RUNNING -> 25
        downloader.tick(); // RUNNING -> 50
        downloader.tick(); // RUNNING -> 75
        downloader.tick(); // RUNNING -> 100
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());
        assertEquals("demo_file_1.mp4", task2.getOutputName());
        assertEquals(100, task2.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
    }

    @Test
    void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///"));
        assertFalse(Main.isValidUrl("http:///"));
        assertFalse(Main.isValidUrl("http:example.com")); // No slashes after scheme
    }

    private void assertTrue(boolean condition) {
        if (!condition) {
            throw new AssertionError("Assertion failed: expected true");
        }
    }

    private void assertFalse(boolean condition) {
        if (condition) {
            throw new AssertionError("Assertion failed: expected false");
        }
    }

    private <T extends Exception> void assertThrows(Class<T> expectedType, Runnable runnable) {
        try {
            runnable.run();
        } catch (Exception e) {
            if (!expectedType.isInstance(e)) {
                throw new AssertionError("Unexpected exception type", e);
            }
            return;
        }
        throw new AssertionError("No exception thrown", null);
    }
}