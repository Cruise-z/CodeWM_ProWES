import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    private Main.DownloadRequest request1;
    private Main.DownloadRequest request2;
    private Main.DownloadRequest requestSameName;

    @BeforeEach
    public void setup() {
        request1 = new Main.DownloadRequest("http://example.com/file1", Main.Format.MP4, "file1.mp4");
        request2 = new Main.DownloadRequest("https://example.com/file2", Main.Format.WEBM, "file2.webm");
        requestSameName = new Main.DownloadRequest("http://example.com/same", Main.Format.WEBM, "demo_file");
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
        // This should return successfully with no IO
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        
        Main.Task task = downloader.enqueue(request1);
        assertEquals(Main.TaskStatus.PENDING, task.getStatus());
        
        downloader.tick(); // First tick: PENDING -> RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick(); // Progress to 25%
        assertEquals(25, task.getProgress());
        
        downloader.tick(); // Progress to 50%
        assertEquals(50, task.getProgress());
        
        downloader.tick(); // Progress to 75%
        assertEquals(75, task.getProgress());
        
        downloader.tick(); // Progress to 100%, task completed
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        
        Main.Task task1 = downloader.enqueue(request1);
        assertEquals(Main.TaskStatus.PENDING, task1.getStatus());
        
        Main.Task taskSameName = downloader.enqueue(requestSameName);
        assertEquals(Main.TaskStatus.PENDING, taskSameName.getStatus());
        
        assertEquals("file1_mp4.mp4", task1.getOutputName());       // Safe name for first request
        assertEquals("demo_file_1_webm.webm", taskSameName.getOutputName());  // Safe name with collision suffix
        
        downloader.tick(); // First tick: PENDING -> RUNNING
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        
        downloader.tick(); // Progress to 25%
        assertEquals(25, task1.getProgress());
        
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());  // Progress is frozen

        downloader.tick(); // Next PENDING becomes RUNNING
        assertEquals(Main.TaskStatus.RUNNING, taskSameName.getStatus());
        
        downloader.tick(); // Progress for taskSameName to 25%
        assertEquals(25, taskSameName.getProgress());
        
        downloader.tick(); // Progress for taskSameName to 50%
        assertEquals(50, taskSameName.getProgress());
        
        downloader.tick(); // Progress for taskSameName to 75%
        assertEquals(75, taskSameName.getProgress());
        
        downloader.tick(); // Progress for taskSameName to 100%, task completed
        assertEquals(Main.TaskStatus.COMPLETED, taskSameName.getStatus());
        assertEquals(100, taskSameName.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://")); // Missing non-empty host
        assertFalse(Main.isValidUrl(""));        // Invalid URL
        assertFalse(Main.isValidUrl(null));      // Null URL
        assertFalse(Main.isValidUrl("htttp://example.com"));
        assertFalse(Main.isValidUrl("httx://example.com"));
        assertFalse(Main.isValidUrl(":invalid"));
        assertFalse(Main.isValidUrl("/path/without/host"));
        assertFalse(Main.isValidUrl(".invalid"));
        assertFalse(Main.isValidUrl(":invalid/path"));
        assertFalse(Main.isValidUrl("?invalid"));
        assertFalse(Main.isValidUrl("#invalid"));
        assertFalse(Main.isValidUrl("!@#$%^&*()"));
    }
}