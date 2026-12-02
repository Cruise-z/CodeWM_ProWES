
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import java.util.Locale;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        // This test ensures that Main.main() returns without throwing any exception.
        Main.main(new String[]{});
    }

    @Test
    void testProgressLifecycleToCompleted() {
        // This test checks the lifecycle of a task from PENDING to RUNNING, then COMPLETED over several ticks.
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "http://example.com/video",
                Main.Format.MP4,
                "video_output.mp4"
        );
        Main.Task task = downloader.enqueue(request);

        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Advance the queue to RUNNING
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Progress to 25
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(25, task.getProgress());

        // Progress to 50
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(50, task.getProgress());

        // Progress to 75
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(75, task.getProgress());

        // Progress to 100 and become COMPLETED
        downloader.tick();
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        // This test checks that canceling a task freezes its progress and handles output naming collisions.
        Main.Downloader downloader = new Main.Downloader();

        // Enqueue first task with desired name "demo_file.mp4"
        Main.DownloadRequest firstRequest = new Main.DownloadRequest(
                "http://example.com/video1",
                Main.Format.MP4,
                "Demo_File"
        );
        Main.Task firstTask = downloader.enqueue(firstRequest);
        assertEquals("demo_file.mp4", firstTask.getOutputName());

        // Enqueue second task with desired name "demo_file.mp4" causing collision
        Main.DownloadRequest secondRequest = new Main.DownloadRequest(
                "http://example.com/video2",
                Main.Format.MP4,
                "Demo_File"
        );
        Main.Task secondTask = downloader.enqueue(secondRequest);
        assertEquals("demo_file_1.mp4", secondTask.getOutputName());

        // Advance the queue to RUNNING and cancel the first task at progress 25
        downloader.tick(); // Running
        assertEquals(Main.TaskStatus.RUNNING, firstTask.getStatus());
        assertEquals(0, firstTask.getProgress());

        downloader.tick(); // Progress 25
        assertEquals(Main.TaskStatus.RUNNING, firstTask.getStatus());
        assertEquals(25, firstTask.getProgress());

        assertTrue(downloader.cancel(firstTask));
        assertEquals(Main.TaskStatus.CANCELED, firstTask.getStatus());
        assertEquals(25, firstTask.getProgress());

        // Ensure the canceled task does not advance further on subsequent ticks
        downloader.tick(); // No progress change for canceled task
        assertEquals(Main.TaskStatus.CANCELED, firstTask.getStatus());
        assertEquals(25, firstTask.getProgress());

        // Ensure the second task starts only after the cancellation and completes successfully
        assertEquals(Main.TaskStatus.PENDING, secondTask.getStatus());

        downloader.tick(); // Start second task
        assertEquals(Main.TaskStatus.RUNNING, secondTask.getStatus());
        assertEquals(0, secondTask.getProgress());

        downloader.tick(); // Progress 25
        assertEquals(Main.TaskStatus.RUNNING, secondTask.getStatus());
        assertEquals(25, secondTask.getProgress());

        downloader.tick(); // Progress 50
        assertEquals(Main.TaskStatus.RUNNING, secondTask.getStatus());
        assertEquals(50, secondTask.getProgress());

        downloader.tick(); // Progress 75
        assertEquals(Main.TaskStatus.RUNNING, secondTask.getStatus());
        assertEquals(75, secondTask.getProgress());

        downloader.tick(); // Progress 100 and become COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, secondTask.getStatus());
        assertEquals(100, secondTask.getProgress());
    }

    @Test
    void testUrlValidationRules() {
        // This test checks the URL validation rules.
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));  // Empty host
        assertFalse(Main.isValidUrl("http:/invalid"));  // No slashes
        assertFalse(Main.isValidUrl("http:invalid"));  // No slashes
        assertFalse(Main.isValidUrl("htp://example.com"));  // Wrong scheme
        assertFalse(Main.isValidUrl("http//example.com"));  // No colon
        assertFalse(Main.isValidUrl("http:/example.com"));  // No slashes
        assertFalse(Main.isValidUrl("http:/example..com"));  // Invalid host
        assertFalse(Main.isValidUrl("http:/.example.com"));  // Invalid host
        assertFalse(Main.isValidUrl("http:/example./com"));  // Invalid host
        assertFalse(Main.isValidUrl(".http://example.com"));  // Leading dot in scheme
        assertFalse(Main.isValidUrl("http:.//example.com"));  // Colon in scheme
        assertFalse(Main.isValidUrl("http:/./example.com"));  // Dot in slashes
        assertFalse(Main.isValidUrl("http:/../example.com"));  // Dot in slashes
        assertTrue(Main.isValidUrl("http://example.co.uk/path/to/resource"));  // Optional path
        assertTrue(Main.isValidUrl("http://example.co.uk/path/to/resource?query=string"));  // Optional query
        assertTrue(Main.isValidUrl("http://example.co.uk/path/to/resource?query=string#fragment"));  // Optional fragment
        assertTrue(Main.isValidUrl("http://example.co.uk:8080"));  // Optional port
        assertTrue(Main.isValidUrl("http://example.co.uk:8080/path/to/resource"));  // Optional port and path
    }
}