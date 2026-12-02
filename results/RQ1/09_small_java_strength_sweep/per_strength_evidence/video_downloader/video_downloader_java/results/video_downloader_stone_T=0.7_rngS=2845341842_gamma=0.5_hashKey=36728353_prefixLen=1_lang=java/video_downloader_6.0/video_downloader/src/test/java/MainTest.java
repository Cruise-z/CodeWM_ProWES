import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
  }

  @Test
  public void testProgressLifecycleToCompleted() {
    Main.DownloadRequest request = new Main.DownloadRequest(
      "https://example.com",
      Main.Format.MP4,
      "output_file");
    
    Main.Task task = downloader.enqueue(request);
    
    assertEquals(Main.TaskStatus.PENDING, task.getStatus());
    
    downloader.tick(); // Start
    assertEquals(Main.TaskStatus.RUNNING, task.getStatus());
    assertEquals(0, task.getProgress());

    for (int i = 0; i < 4; i++) {
      downloader.tick(); // Progress to 25, 50, 75, 100
    }
    
    assertEquals(100, task.getProgress());
    assertEquals(Main.TaskStatus.COMPLETED, task.getStatus());
  }

  @Test
  public void testCancellationFreezesProgressAndSafeNames() {
    Main.DownloadRequest request1 = new Main.DownloadRequest(
      "https://example1.com",
      Main.Format.WEBM,
      "Demo_file");
    
    Main.DownloadRequest request2 = new Main.DownloadRequest(
      "https://example2.com",
      Main.Format.WEBM,
      "Demo_file");
    
    Main.Task task1 = downloader.enqueue(request1);    
    Main.Task task2 = downloader.enqueue(request2);

    assertEquals("demo_file.webm", task1.getOutputName());
    assertEquals("demo_file_1.webm", task2.getOutputName());

    for (int i = 0; i < 3; i++) {
      downloader.tick(); // Start and progress first task (to 75)
    }

    assertTrue(downloader.cancel(task1));
    
    assertEquals(75, task1.getProgress());
    assertEquals(Main.TaskStatus.CANCELLED, task1.getStatus());

    for (int i = 0; i < 5; i++) {
      downloader.tick(); // Progress second task (to 75)
    }

    assertEquals(75, task2.getProgress());
    assertEquals(Main.TaskStatus.RUNNING, task2.getStatus());

    for (int i = 0; i < 4; i++) {
      downloader.tick(); // Finish progress second task (to 100)
    }

    assertEquals(100, task2.getProgress());
    assertEquals(Main.TaskStatus.COMPLETED, task2.getStatus());
  }

  @Test
  public void testUrlValidationRules() {
    assertTrue(Main.isValidUrl("https://example.com"));  
    assertTrue(Main.isValidUrl("http://example.org"));

    assertThrows(IllegalArgumentException.class, () -> {
      downloader.enqueue(new Main.DownloadRequest("ftp://example.org", Main.Format.WEBM, "output_file"));
    }, "Should throw for 'ftp:' scheme");

    assertThrows(IllegalArgumentException.class, () -> {
      downloader.enqueue(new Main.DownloadRequest("https://", Main.Format.WEBM, "output_file"));
    }, "Should throw for empty host");

    assertDoesNotThrow(() -> {
      downloader.enqueue(new Main.DownloadRequest("http://localhost:8000", Main.Format.WEBM, "output_file"));
    }, "Should pass for 'http' scheme, non-empty localhost host");

    assertDoesNotThrow(() -> {
      downloader.enqueue(new Main.DownloadRequest("https://example.io/video.mp4", Main.Format.WEBM, "output_file"));
    }, "Should pass for 'http' scheme, non-empty host and non-empty path");
  }
}