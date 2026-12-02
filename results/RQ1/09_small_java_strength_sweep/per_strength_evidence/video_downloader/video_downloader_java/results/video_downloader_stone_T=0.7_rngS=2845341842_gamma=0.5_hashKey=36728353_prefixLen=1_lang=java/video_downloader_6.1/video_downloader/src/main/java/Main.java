import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

  public static void main(String[] args) {
    // No IO or external services; does not leave persistent state affecting tests.
  }

  public static boolean isValidUrl(String url) {
    // URL validation: only accept 'http' or 'https' scheme, and non-empty host.
    String regex = "^https?://[^ ]+(\\/[.a-zA-Z0-9@:%._\\\\+~#?&/=]*)?$";
    if (!Pattern.matches(regex, url)) {
      return false;
    }
    String[] parts = url.split("://")[1].split("/");
    return !parts[0].isEmpty(); // Check if the host is non-empty.
  }

  public static class Format {
    public static final Format MP4 = new Format("mp4");
    public static final Format WEBM = new Format("webm");

    private final String name;

    private Format(final String name) {
      this.name = name;
    }

    @Override
    public String toString() {
      return name;
    }
  }

  public static class TaskStatus {
    public static final TaskStatus PENDING = new TaskStatus("PENDING");
    public static final TaskStatus RUNNING = new TaskStatus("RUNNING");
    public static final TaskStatus COMPLETED = new TaskStatus("COMPLETED");
    public static final TaskStatus CANCELLED = new TaskStatus("CANCELED");

    private final String name;

    private TaskStatus(final String name) {
      this.name = name;
    }

    @Override
    public String toString() {
      return name;
    }
  }

  public static class Task {
    private final Format format;
    private TaskStatus status;
    private int progress;
    private final String outputName;

    public Task(Format format, String outputName) {
      this.format = format;
      this.outputName = outputName;
      this.status = TaskStatus.PENDING;
      this.progress = 0;
    }

    public synchronized TaskStatus getStatus() {
      return status;
    }

    public synchronized int getProgress() {
      return progress;
    }

    public synchronized String getOutputName() {
      return outputName;
    }

    public synchronized void startTask() {
      if (this.getStatus() == TaskStatus.PENDING) {
        this.progress = 0;
        this.status = TaskStatus.RUNNING;
      }
    }

    public synchronized void updateProgress() {
      if (this.getStatus() != TaskStatus.CANCELLED && this.getStatus() == TaskStatus.RUNNING) {
        this.progress += 25;
        if (this.progress >= 100) {
          this.progress = 100;
          this.status = TaskStatus.COMPLETED;
        }
      }
    }

    public synchronized boolean cancel() {
      if (this.getStatus() == TaskStatus.RUNNING || this.getStatus() == TaskStatus.PENDING) {
        this.progress = Math.min(25, this.progress);
        this.status = TaskStatus.CANCELLED;
        return true;
      }
      return false;
    }
  }

  public static class DownloadRequest {
    private final String url;
    private final Format format;
    private final String desiredOutputName;

    public DownloadRequest(final String url, final Format format, final String desiredOutputName) {
      this.url = url;
      this.format = format;
      this.desiredOutputName = desiredOutputName;
    }

    public String getUrl() {
      return url;
    }

    public Format getFormat() {
      return format;
    }

    public String getDesiredOutputName() {
      return desiredOutputName;
    }
  }

  public static class Downloader {
    private final List<Task> tasks;
    private int activeIndex;

    public Downloader() {
      this.tasks = new ArrayList<>();
      this.activeIndex = -1;
    }

    public synchronized Task enqueue(final DownloadRequest request) {
      if (!isValidUrl(request.getUrl())) {
        throw new IllegalArgumentException("Invalid URL.");
      }
      String normalizedOutputName = safeNaming(request.getDesiredOutputName()) + "." + request.getFormat();
      if (taskExistsWithOutputName(normalizedOutputName)) {
        int index = 0;
        String baseName = safeNaming(request.getDesiredOutputName()) + "_1.";
        while (taskExistsWithOutputName(baseName + request.getFormat()) && index < Integer.MAX_VALUE) {
          index++;
          baseName = safeNaming(request.getDesiredOutputName()) + "_" + index + ".";
        }
        if (taskExistsWithOutputName(baseName + request.getFormat()) && index == Integer.MAX_VALUE) {
          throw new IllegalStateException("Too many name collisions for output.");
        }
        normalizedOutputName = baseName + request.getFormat();
      }
      final Task task = new Task(request.getFormat(), normalizedOutputName);
      synchronized (this) {
        tasks.add(task);
      }
      return task;
    }

    public synchronized void tick() {
      if (this.activeIndex < 0) {
        for (int i = 0; i < this.tasks.size(); i++) {
          Task pendingTask = this.tasks.get(i);
          if (pendingTask.getStatus() == TaskStatus.PENDING) {
            this.activeIndex = i;
            this.tasks.get(this.activeIndex).startTask();
            break;
          }
        }
      } else {
        Task runningTask = this.tasks.get(this.activeIndex);
        if (this.activeIndex >= 0 && runningTask != null && runningTask.updateProgress()) {
          this.activeIndex = -1;
        }
      }
    }

    public synchronized boolean cancel(final Task task) {
      if (task.cancel() && this.activeIndex >= 0 && this.tasks.get(activeIndex) == task) {
        this.activeIndex = -1;
        return true;
      }
      return false;
    }

    private boolean taskExistsWithOutputName(final String outputName) {
      for (Task task : tasks) {
        if (task.getOutputName().equals(outputName)) {
          return true;
        }
      }
      return false;
    }

    private String safeNaming(String input) {
      input = Normalizer.normalize(input, Normalizer.Form.NFKD);
      return input.toLowerCase(Locale.ROOT).replaceAll("[^a-zA-Z0-9.-]", "_").replace("_._", ".");
    }
  }
}