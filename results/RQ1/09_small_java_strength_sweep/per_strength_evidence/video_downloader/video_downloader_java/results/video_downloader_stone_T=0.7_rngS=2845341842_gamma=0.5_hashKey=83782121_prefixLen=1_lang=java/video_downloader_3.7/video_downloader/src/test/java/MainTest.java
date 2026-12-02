import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainEntryPoint_noCrash() {
        Main.main(new String[]{});
    }

    @Test
    public void testProgressLifecycleToCompleted() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest(
                "http://example.com/video",
                Main.Format.MP4,
                "demo_file.mp4"
        );
        Main.Task task = downloader.enqueue(request);

        downloader.tick(); // First tick: PENDING -> RUNNING at progress 0
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        downloader.tick();
        downloader.tick();
        downloader.tick();
        downloader.tick(); // Fifth tick: PROGRESS 100 -> COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());
    }

    @Test
    public void testCancellationFreezesProgressAndSafeNames() {
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest(
                "http://example.com/video",
                Main.Format.MP4,
                "demo file.mp4"
        );
        Main.DownloadRequest request2 = new Main.DownloadRequest(
                "http://example.com/video",
                Main.Format.MP4,
                "demo file.mp4"
        );

        Main.Task task1 = downloader.enqueue(request1);
        Main.Task task2 = downloader.enqueue(request2);

        assertEquals("demo_file.mp4", task1.getOutputName());
        assertEquals("demo_file_1.mp4", task2.getOutputName());

        downloader.tick(); // First task becomes RUNNING
        downloader.tick(); // First task progress to 25%
        assertTrue(downloader.cancel(task1)); // Cancel the first task
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        downloader.tick(); // No advancement on CANCELLED task
        assertEquals(25, task1.getProgress());

        downloader.tick(); // Second task becomes RUNNING
        downloader.tick();
        downloader.tick();
        downloader.tick();
        downloader.tick(); // Second task progresses to 100% and COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());
    }

    @Test
    public void testUrlValidationRules() {
        assertTrue(Main.isValidUrl("https://example.com"));
        assertTrue(Main.isValidUrl("http://host"));
        assertFalse(Main.isValidUrl("ftp://example.com"));
        assertFalse(Main.isValidUrl("https:///path"));
        assertFalse(Main.isValidUrl("https://"));
        assertFalse(Main.isValidUrl(null));
        assertFalse(Main.isValidUrl(""));
        assertFalse(Main.isValidUrl(" "));
        assertFalse(Main.isValidUrl("invalid_protocol://example.com"));
        assertFalse(Main.isValidUrl("http:example.com"));
        assertFalse(Main.isValidUrl("http:///example.com"));
        assertFalse(Main.isValidUrl("//example.com"));
        assertFalse(Main.isValidUrl("/example.com"));
        assertFalse(Main.isValidUrl("example.com"));
        assertFalse(Main.isValidUrl("com"));
        assertFalse(Main.isValidUrl(".com"));
        assertFalse(Main.isValidUrl(":example.com"));
        assertFalse(Main.isValidUrl(":"));
        assertFalse(Main.isValidUrl("."));
        assertFalse(Main.isValidUrl("/"));
        assertFalse(Main.isValidUrl("\\"));
        assertFalse(Main.isValidUrl(":\\"));
        assertFalse(Main.isValidUrl(":\\\\"));
        assertFalse(Main.isValidUrl(":\\\\path"));
        assertFalse(Main.isValidUrl(":\\\\path\\"));
        assertFalse(Main.isValidUrl(":\\\\path\\file"));
        assertFalse(Main.isValidUrl(":\\\\path\\file\\"));
        assertFalse(Main.isValidUrl(":\\\\path\\file\\ext"));
        assertFalse(Main.isValidUrl(":\\\\path\\file\\ext\\"));

        assertTrue(Main.isValidUrl("http://example.com/path/to/resource"));
        assertTrue(Main.isValidUrl("https://example.co.uk/resource?query=param&key=value"));
        assertTrue(Main.isValidUrl("http://192.168.0.1"));
        assertTrue(Main.isValidUrl("https://localhost:8080/path/to/file.txt"));
        assertTrue(Main.isValidUrl("http://[2001:db8::1]/resource"));
        assertTrue(Main.isValidUrl("https://[2001:db8::1]:8080/path/to/file.txt"));
        assertTrue(Main.isValidUrl("http://user:password@example.com/path/to/file.txt"));
        assertTrue(Main.isValidUrl("https://user:password@subdomain.example.co.uk/resource?query=param&key=value"));

        assertFalse(Main.isValidUrl("http://.example.com"));
        assertFalse(Main.isValidUrl("http://example..com"));
        assertFalse(Main.isValidUrl("http://example.com."));
        assertFalse(Main.isValidUrl("http:///example.com"));
        assertFalse(Main.isValidUrl("http:example.com"));
        assertFalse(Main.isValidUrl("http:/example.com"));
        assertFalse(Main.isValidUrl("http:example"));
        assertFalse(Main.isValidUrl("http://example_com"));
        assertFalse(Main.isValidUrl("http://example-com"));
        assertFalse(Main.isValidUrl("http://example--com"));
        assertFalse(Main.isValidUrl("http://-example-com"));
        assertFalse(Main.isValidUrl("http://example-com-"));
        assertFalse(Main.isValidUrl("http://example.-com"));
        assertFalse(Main.isValidUrl("http://example.com-."));
        assertFalse(Main.isValidUrl("http://example.-.com"));
        assertFalse(Main.isValidUrl("http://example.-"));
        assertFalse(Main.isValidUrl("http://.example.-"));
        assertFalse(Main.isValidUrl("http://example.-."));
        assertFalse(Main.isValidUrl("http://example.-."));
        assertFalse(Main.isValidUrl("http://example.-.com"));
        assertFalse(Main.isValidUrl("http://example.-.co.uk"));
        assertFalse(Main.isValidUrl("http://example.-.co-uk"));
        assertFalse(Main.isValidUrl("http://example.-.uk"));
        assertFalse(Main.isValidUrl("http://example.-.uk/"));
        assertFalse(Main.isValidUrl("http://example.-.uk/path/to/file.txt"));
        assertFalse(Main.isValidUrl("http://example.-.uk/resource?query=param&key=value"));

        assertTrue(Main.isValidUrl("http://xn--fsq.com")); // Punycode for υτάξιες.εγγραφείς.νέτ
        assertTrue(Main.isValidUrl("http://xn--fsq.co.uk")); // Punycode for υτάξιες.εγγραφείς.νέ.τ
        assertTrue(Main.isValidUrl("http://xn--fsq.co-uk")); // Punycode for υτάξιες.εγγραφείς.νέ-τ
        assertTrue(Main.isValidUrl("http://xn--fsq.uk")); // Punycode for υτάξιες.εγγραφείς.νέ
        assertTrue(Main.isValidUrl("http://xn--fsq.uk/")); // Punycode for υτάξιες.εγγραφείς.νέ/
        assertTrue(Main.isValidUrl("http://xn--fsq.uk/path/to/file.txt")); // Punycode for υτάξιες.εγγραφείς.νέ/παθ/το/φαϊλ.τκτ
        assertTrue(Main.isValidUrl("http://xn--fsq.uk/resource?query=param&key=value")); // Punycode for υτάξιες.εγγραφείς.νέ/ρισοरκε?κويرι=παραμ&κέϋ=βαιλέ

        assertFalse(Main.isValidUrl("http://xn--fsq-.co.uk")); // Punycode for υτάξιες.-εγγραφείς.νέ.τ
        assertFalse(Main.isValidUrl("http://xn--fsq.co-.uk")); // Punycode for υτάξιες.εγγραφείς.-νέ.τ
        assertFalse(Main.isValidUrl("http://xn--fsq.co-uk.")); // Punycode for υτάξιες.εγγραφείς.νέ-τ.
        assertFalse(Main.isValidUrl("http://xn--fsq.co-uk-/")); // Punycode for υτάξιες.εγγραφείς.νέ-τ-/
        assertFalse(Main.isValidUrl("http://xn--fsq.co-uk-")); // Punycode for υτάξιες.εγγραφείς.νέ-τ-
        assertFalse(Main.isValidUrl("http://xn--fsq.co-uk-.")); // Punycode for υτάξιες.εγγραφείς.νέ-τ-.
        assertFalse(Main.isValidUrl("http://xn--fsq.co-uk-./path")); // Punycode for υτάξιες.εγγραφείς.νέ-τ-./παθ
        assertFalse(Main.isValidUrl("http://xn--fsq.co-uk-.path")); // Punycode for υτάξιες.εγγραφείς.νέ-τ-.παθ
        assertFalse(Main.isValidUrl("http://xn--fsq.co-uk-/path")); // Punycode for υτάξιες.εγγραφείς.νέ-τ-/παθ
        assertFalse(Main.isValidUrl("http://xn--fsq.co-uk-/resource")); // Punycode for υτάξιες.εγγραφείς.νέ-τ-/ρισορκε
        assertFalse(Main.isValidUrl("http://xn--fsq.co-uk-/resource?query=param&key=value")); // Punycode for υτάξιες.εγγραφείς.νέ-τ-/ρισορκε?κويرι=παραμ&κέϋ=βαιλέ
    }
}