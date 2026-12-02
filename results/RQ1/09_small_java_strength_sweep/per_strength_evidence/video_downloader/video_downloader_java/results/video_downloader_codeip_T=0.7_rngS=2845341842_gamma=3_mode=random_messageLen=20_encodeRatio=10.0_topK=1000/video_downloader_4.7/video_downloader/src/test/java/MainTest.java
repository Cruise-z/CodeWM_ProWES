// src/test/java/MainTest.java

import org.junit.jupiter.api.Test;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainEntryPoint_noCrash() {
        // This test checks that Main.main returns without throwing an exception
        Main.main(new String[]{});
        // Since the main method is intended not to do anything except returning cleanly, we assert nothing else here.
    }

    @Test
    void testProgressLifecycleToCompleted() {
        // Create a downloader and enqueue one request
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request = new Main.DownloadRequest("http://example.com", Main.Format.MP4, "output.mp4");
        Main.Task task = downloader.enqueue(request);

        // Check initial task status is PENDING
        assertEquals(Main.TaskStatus.PENDING, task.getStatus());

        // Advance the queue by a tick
        downloader.tick();

        // Check the task is RUNNING after one tick
        assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
        assertEquals(0, task.getProgress());

        // Advance the queue by four more ticks to reach COMPLETED
        for (int i = 0; i < 4; i++) {
            downloader.tick();
        }

        // Check the task is COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
        assertEquals(100, task.getProgress());

        // Check the task outputName matches
        assertEquals("output.mp4", task.getOutputName().toLowerCase(Locale.ROOT));
    }

    @Test
    void testCancellationFreezesProgressAndSafeNames() {
        // Create a downloader and enqueue two requests with the same desired filename
        Main.Downloader downloader = new Main.Downloader();
        Main.DownloadRequest request1 = new Main.DownloadRequest("http://first-example.com", Main.Format.MP4, "Demo file  !@#.mp4");
        Main.Task task1 = downloader.enqueue(request1);
        Main.DownloadRequest request2 = new Main.DownloadRequest("http://second-example.com", Main.Format.MP4, "Demo file  !@#.mp4");
        Main.Task task2 = downloader.enqueue(request2);

        // Check initial task status is PENDING
        assertEquals(Main.TaskStatus.PENDING, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());

        // Advance the queue by a tick
        downloader.tick();

        // Check the task is RUNNING after one tick
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(0, task1.getProgress());

        // Advance the queue by another tick to reach 25% progress
        downloader.tick();

        // Check the task is still RUNNING and at progress 25
        assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
        assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
        assertEquals(25, task1.getProgress());

        // Attempt to cancel task1
        assertTrue(downloader.cancel(task1));

        // Check the task is canceled
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Advance the queue by several ticks to check that task1 remains CANCELLED and doesn't advance, while task2 gets picked and completes
        for (int i = 0; i < 8; i++) {
            downloader.tick();
        }

        // Check the task is still CANCELLED and at progress 25
        assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
        assertEquals(25, task1.getProgress());

        // Check the second task is now COMPLETED
        assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
        assertEquals(100, task2.getProgress());

        // Check the task outputName matches and is safe with no collisions
        assertEquals("demo_file_1.mp4", task1.getOutputName().toLowerCase(Locale.ROOT)); 
        assertEquals("demo_file_2.mp4", task2.getOutputName().toLowerCase(Locale.ROOT)); 
    }

    @Test
    void testUrlValidationRules() {
        // Check valid URLs
        assertTrue(Main.isValidUrl("https://example.com"));  // Full domain with path
        assertTrue(Main.isValidUrl("http://host"));         // Host-only

        // Check invalid URLs
        assertFalse(Main.isValidUrl("ftp://example.com"));    // Incorrect protocol
        assertFalse(Main.isValidUrl("https://"));             // Missing host
        assertFalse(Main.isValidUrl("http:///invalid"));        // Missing host and invalid slashes
        assertFalse(Main.isValidUrl("http://."));              // Host cannot be just a dot

        // Check edge cases for valid domains
        assertTrue(Main.isValidUrl("http://localhost"));        // Special host 'localhost'
        assertTrue(Main.isValidUrl("https://subdomain.example.co.uk/path/sub"));  // Long domain with subdomains
        assertTrue(Main.isValidUrl("http://xn--bcher-kva.de/"));  // IDN hostname with Umlauts (xn--) encoded
        assertTrue(Main.isValidUrl("https://user:pass@example.com:1234/path?key=val"));  // Username, password and port

        // Check edge cases for valid paths
        assertTrue(Main.isValidUrl("http://host/path/"));        // Trailing slash in path
        assertTrue(Main.isValidUrl("http://host/path/?"));       // Path ends at question mark for query parameters
        assertTrue(Main.isValidUrl("http://host/path/file.ext?query=1&query=2"));  // Path includes query parameters

        // Check invalid host characters (space) and invalid query characters (control character)
        assertFalse(Main.isValidUrl("http://ex amp le . com"));  // Space not permitted in host (not punycode)
        assertFalse(Main.isValidUrl("http://host/path/?q=\u0000val"));  // NUL not permitted anywhere (control character)

        // Check valid ports
        assertTrue(Main.isValidUrl("http://host:1"));  // Minimum valid port number (but not recommended)
        assertTrue(Main.isValidUrl("http://host:65535"));  // Maximum TCP port number

        // Check invalid ports
        assertFalse(Main.isValidUrl("http://host:0"));  // Zero cannot be assigned as a TCP port number (reserved)
        assertFalse(Main.isValidUrl("http://host:65536"));  // Greater than maximum TCP port number

        // Check invalid characters for domain names (dash in first/last label, numbers only, etc.)
        assertTrue(Main.isValidUrl("http://xn--3e0a7bc.de/"));  // Punycode allowed for domain names
        assertTrue(Main.isValidUrl("http://xn------fiqaag1gob4fza.xn----ymcbae7bxczynbya.xn----p1ai/example"));  // Complex international domain name (IDN)

        // Check invalid domain names
        assertFalse(Main.isValidUrl("http://-.example.com"));  // Hyphens cannot be first/last in domain name labels
        assertFalse(Main.isValidUrl("http://-"));  // Hyphens cannot be first/last in domain name labels

        // Check invalid URLs with mixed cases (these should ideally pass as DNS names are case-insensitive)
        assertTrue(Main.isValidUrl("HTTP://EXAMPLE.COM"));
    }
}