import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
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
    // Main.main should return without crashing or leaving persistent global state.
  }

  @Test
  public void testProgressLifecycleToCompleted() {
    Main.DownloadRequest request = new Main.DownloadRequest(
      "https://example.com",
      Main.Format.MP4,
      "output_file");
    
    Main.Task task = downloader.enqueue(request);

    assertEquals("pending", task.getStatus());
    assertEquals(0, task.getProgress());

    downloader.tick(); // Transition PENDING -> RUNNING at progress 0
    assertEquals("running", task.getStatus());
    assertEquals(0, task.getProgress());

    for (int i = 0; i < 4; i++) {
      downloader.tick(); // Increase progress 25, 50, 75, 100
    }
    
    assertEquals("completed", task.getStatus());
    assertEquals(100, task.getProgress());
  }

  @Test
  public void testCancellationFreezesProgressAndSafeNames() {
    Main.DownloadRequest request1 = new Main.DownloadRequest(
      "https://example1.com",
      Main.Format.WEBM,
      "Demo file");

    Main.DownloadRequest request2 = new Main.DownloadRequest(
      "https://example2.com",
      Main.Format.WEBM,
      "Demo file");

    Main.Task task1 = downloader.enqueue(request1);    
    Main.Task task2 = downloader.enqueue(request2);

    assertEquals("pending", task1.getStatus());
    assertEquals("pending", task2.getStatus());

    assertEquals("demo_file.webm", task1.getOutputName());
    assertEquals("demo_file_1.webm", task2.getOutputName());

    downloader.tick(); // Transition first PENDING -> RUNNING at progress 0
    assertEquals("running", task1.getStatus());
    
    for (int i = 0; i < 3; i++) {
      downloader.tick(); // Increase progress 25, 50, 75
    }

    assertTrue(downloader.cancel(task1)); 
    assertEquals("canceled", task1.getStatus());
    assertEquals(75, task1.getProgress()); 

    for (int i = 0; i < 5; i++) {
      downloader.tick(); // Start and finish the second task
    }

    assertEquals("running", task2.getStatus());
    assertEquals(75, task2.getProgress());
    
    for (int i = 0; i < 3; i++) {
      downloader.tick(); // Finish the second task
    }

    assertEquals("completed", task2.getStatus());
    assertEquals(100, task2.getProgress());
  }

  @Test
  public void testUrlValidationRules() {
    assertTrue(Main.isValidUrl("https://example.com")); 
    assertTrue(Main.isValidUrl("http://example.org")); 
    assertTrue(Main.isValidUrl("https://example.com/some_path"));
    
    assertFalse(Main.isValidUrl("ftp://example.org")); 
    assertFalse(Main.isValidUrl("https://")); 
  }
}