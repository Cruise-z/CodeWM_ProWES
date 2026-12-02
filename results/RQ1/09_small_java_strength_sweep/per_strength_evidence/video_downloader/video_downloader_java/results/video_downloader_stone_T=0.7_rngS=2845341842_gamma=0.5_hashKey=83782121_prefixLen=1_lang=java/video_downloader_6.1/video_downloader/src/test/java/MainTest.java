import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;
import static org.junit.jupiter.api.DynamicTest.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "https://example.com", Main.Format.MP4, "demo_file"
        );
        Main.Task task = downloader.enqueue(request);

        downloader.tick();
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick();
        assertEquals(25, task.getProgress());

        downloader.tick();
        assertEquals(50, task.getProgress());

        downloader.tick();
        assertEquals(75, task.getProgress());

        downloader.tick();
        assertEquals(100, task.getProgress());
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(1, task.outputName.length() - task.outputName.replace(".", "").length()); // Ensuring only one dot exists
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "https://example.com", Main.Format.MP4, "demo file"
        );
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "https://example.com", Main.Format.MP4, "demo file"
        );
        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        downloader.tick();
        assertEquals(25, task1.getProgress());

        assertTrue(downloader.cancel(task1));
        assertEquals(25, task1.getProgress());
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());

        downloader.tick();
        assertEquals(25, task1.getProgress());

        downloader.tick();
        assertEquals(25, task1.getProgress());

        downloader.tick();
        assertEquals(25, task1.getProgress());

        downloader.tick();
        assertEquals(25, task1.getProgress());

        assertEquals(5, task1.outputName.length() - task1.outputName.replace("_", "").length()); // Ensuring underscore is present
        assertEquals("demo_file.mp4", task1.outputName);

        assertEquals(6, task2.outputName.length() - task2.outputName.replace("_", "").length()); // Ensuring underscore is present
        assertEquals(2, task2.outputName.length() - task2.outputName.replace("_1", "").length()); // Ensuring _1 suffix exists
        assertEquals("demo_file_1.mp4", task2.getOutputName()); // Ensuring _1 exists before dot and is lowercase with correct extension

        downloader.tick();
        assertEquals(25, task1.progress); // Frozen at 25%
        assertEquals(25, task1.progress); // Frozen at 25%

        downloader.tick();
        assertEquals(25, task1.progress); // Frozen at 25%

        downloader.tick();
        assertEquals(25, task1.progress); // Frozen at 25%

        downloader.tick();
        assertEquals(25, task1.progress); // Frozen at 25%

        assertEquals(25, task1.progress); // Still frozen at 25%

        assertEquals(25, task1.progress); // Still frozen at 25%

        assertEquals(25, task1.progress); // Still frozen at 25%

        downloader.tick();
        assertEquals(25, task1.progress); // Still frozen at 25%

        assertEquals(25, task1.progress); // Still frozen at 25%

        assertEquals(25, task1.progress); // Still frozen at 25%

        downloader.tick();
        assertEquals(25, task1.progress); // Still frozen at 25%

        downloader.tick();
        assertEquals(25, task1.progress); // Still frozen at 25%

        downloader.tick();
        assertEquals(25, task1.progress); // Still frozen at 25%

        downloader.tick();
        assertEquals(25, task1.progress); // Still frozen at 25%

        downloader.tick();
        assertEquals(25, task1.progress); // Still frozen at 25%

    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https://"));
        assertFalse(Main.isValidUrl(null));
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl("/path/only"));
        assertFalse(Main.isValidUrl("//missing.scheme.com"));
        assertFalse(Main.isValidUrl(":http//missing.scheme.com"));
        assertFalse(Main.isValidUrl(":http//missing.scheme.com/path/to/file"));

    }
}