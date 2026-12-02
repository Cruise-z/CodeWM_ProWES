import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

  private Main.Downloader downloader;

  @BeforeEach
  public void setUp() {
    downloader = new Main.Downloader();
  }

  @Test
  public void testMainEntryPoint_noCrash() {
    Main.main(new String[]{});
    // No exception is thrown and no IO occurs, test passes implicitly
  }

  @Test
  public void testProgressLifecycleToCompleted() {
    Main.DownloadRequest request = new Main.DownloadRequest(
        "https://example.com/video.mp4", Main.Format.MP4, "myVideo");
    Main.Task task = downloader.enqueue(request);

    assertEquals(Main.TaskStatus.PENDING, task.getStatus());
    assertEquals(0, task.getProgress());

    downloader.tick(); // Transition PENDING -> RUNNING
    assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
    assertEquals(0, task.getProgress());

    for (int i = 0; i < 4; i++) { // Progress to COMPLETED
      downloader.tick();
    }
    
    assertEquals(25, task.getProgress());
    downloader.tick(); // Progress to 50
    assertEquals(50, task.getProgress());
    downloader.tick(); // Progress to 75
    assertEquals(75, task.getProgress());
    downloader.tick(); // Progress to 100
    assertEquals(100, task.getProgress());
    
    assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
  }

  @Test
  public void testCancellationFreezesProgressAndSafeNames() {
    Main.DownloadRequest request1 = new Main.DownloadRequest(
        "https://example.com/first.mp4", Main.Format.WEBM, "Demo_FIlE.mp4");
    Main.DownloadRequest request2 = new Main.DownloadRequest(
        "https://example.com/second.webm", Main.Format.WEBM, "Demo_FIlE.mp4");

    Main.Task task1 = downloader.enqueue(request1);
    Main.Task task2 = downloader.enqueue(request2);

    assertEquals("demo_file.webm", task1.getOutputName());
    assertEquals("demo_file_1.webm", task2.getOutputName());

    assertEquals(Main.TaskStatus.PENDING, task1.getStatus());
    assertEquals(0, task1.getProgress());

    assertEquals(Main.TaskStatus.PENDING, task2.getStatus());
    assertEquals(0, task2.getProgress());

    downloader.tick(); // Transition PENDING -> RUNNING
    assertEquals(Main.TaskStatus.RUNNING, task1.getStatus());
    assertEquals(0, task1.getProgress());

    downloader.tick(); // Progress to 25%
    assertEquals(25, task1.getProgress());

    assertTrue(downloader.cancel(task1)); // Cancel the running task
    assertEquals(Main.TaskStatus.CANCELED, task1.getStatus());
    assertEquals(25, task1.getProgress()); // Progress remains frozen

    for (int i = 0; i < 5; i++) { // Run ticks to start and finish second task
      downloader.tick(); // First iteration transitions PENDING -> RUNNING
    }

    assertEquals(25, task2.getProgress());
    downloader.tick(); // Progress to 50%
    assertEquals(50, task2.getProgress());
    downloader.tick(); // Progress to 75%
    assertEquals(75, task2.getProgress());
    downloader.tick(); // Progress to 100%
    assertEquals(100, task2.getProgress());
    
    assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
  }

  @Test
  public void testUrlValidationRules() {
    assertTrue(Main.isValidUrl("https://example.com"));
    assertTrue(Main.isValidUrl("http://example.org/video.mp4"));
    assertTrue(Main.isValidUrl("https://a"));

    assertFalse(Main.isValidUrl("ftp://example.com")); // Scheme is not http/https
    assertFalse(Main.isValidUrl("https:///"));         // No host
    assertFalse(Main.isValidUrl("http://"));             // No host
    assertFalse(Main.isValidUrl("https://."));          // Empty host
    assertFalse(Main.isValidUrl("http://.."));          // Empty host
    assertFalse(Main.isValidUrl("http:///video.mp4"));   // No host
    assertFalse(Main.isValidUrl("http:example.com"));      // No slashes after scheme
    assertFalse(Main.isValidUrl("http:example."));         // No slashes after scheme
    assertFalse(Main.isValidUrl("http:example./path"));      // No slashes after scheme
    assertFalse(Main.isValidUrl("http:example/path.mp4"));   // No slashes after scheme
    assertFalse(Main.isValidUrl("http:example?path=video"));

    Exception exception = assertThrows(
        IllegalArgumentException.class, () -> {
          downloader.enqueue(new Main.DownloadRequest(
              "ftp://example.com/", Main.Format.WEBM, "outputName"));
        });

    assertEquals("Invalid URL", exception.getMessage());
  }
}