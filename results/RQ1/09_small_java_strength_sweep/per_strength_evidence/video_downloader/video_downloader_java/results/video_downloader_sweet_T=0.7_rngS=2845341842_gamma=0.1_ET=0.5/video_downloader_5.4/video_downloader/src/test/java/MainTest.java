import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    private Main.Downloader downloader;
    private Main.Task task1;
    private Main.Task task2;

    @BeforeEach
    public void setUp() {
        downloader = new Main.Downloader();
        task1 = downloader.enqueue(new Main.DownloadRequest("http://example.com/video1", Main.Format.MP4, "video1_output"));
        task2 = downloader.enqueue(new Main.DownloadRequest("http://example.com/video2", Main.Format.WEBM, "video2_output"));
    }

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[0]);
        // Ensures the main method returns without any exceptions or IO operations
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        assertNotNull(task1);

        // First tick: task1 becomes RUNNING with progress 0
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // Additional ticks to complete the task
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        // task1 becomes COMPLETED with progress 100
        assertEquals(Main.TaskStatus.COMPLETED, task1.getStatus());
        assertEquals(100, task1.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        assertNotNull(task1);
        assertNotNull(task2);

        // task1 starts ticking
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(0, task1.getProgress());

        // task1 becomes progressed but not COMPLETED yet
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // task1 gets canceled after first progress
        assertTrue(downloader.cancel(task1));
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // task1 remains cancelled after further ticks
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // task2 will move and complete as the previously PENDING task (task1) became CANCELED
        assertNotNull(task2);

        // task2 will move and transition through same PENDING and RUNNING phases like task1
        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());
        assertEquals(0, task2.getProgress());

        // Additional ticks to complete the task2
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        // task2 becomes COMPLETED with progress 100
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        // task2 will have safe normalized name following rule defined in spec
        assertEquals("video2_output.webm", task2.getOutputName());

        // task1 remains cancelled after further ticks
        downloader.tick();
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // task with same filename and format must differentiate using '_' counter suffix in name collision scenario
        Main.Task task3 = downloader.enqueue(new Main.DownloadRequest("http://example.com/video3", Main.Format.MP4, "video1_output"));
        assertNotNull(task3);
        assertEquals("video1_output_1.mp4", task3.getOutputName());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///path/without/host"));
        assertFalse(Main.isValidUrl("http://example.com with space"));
    }
}