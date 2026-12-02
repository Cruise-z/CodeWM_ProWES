import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

## src/main/java/Main.java
public class Main {

  public static void main(String[] args) {}

  public static boolean isValidUrl(String url) {
    if (!url.matches("https?://[^ ]+")) {
      return false;
    }
    String[] parts = url.split("://")[1].split("/");
    String host = parts[0];
    return !host.isEmpty();
  }

  public static class Downloader {

    private List<Task> tasks;
    private int activeIndex;

    public Downloader() {
      this.tasks = new ArrayList<>();
      this.activeIndex = -1;
    }

    public Task enqueue(DownloadRequest request) {
      if (!isValidUrl(request.getUrl())) {
        throw new IllegalArgumentException("Invalid URL");
      }

      String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
      while (taskExistsWithOutputName(normalizedOutputName)) {
        int underscoreIndex = normalizedOutputName.lastIndexOf("_") + 1;
        int number = 0;
        if (underscoreIndex > 0 && underscoreIndex < normalizedOutputName.length() - request.getFormat().toString().toLowerCase().length() - 1) {
          try {
            number = Integer.parseInt(normalizedOutputName.substring(underscoreIndex, normalizedOutputName.length() - request.getFormat().toString().toLowerCase().length() - 1)) + 1;
          } catch (NumberFormatException ignored) {}
        }
        String baseName = normalizedOutputName.substring(0, Math.min(underscoreIndex - 1, normalizedOutputName.length() - request.getFormat().toString().toLowerCase().length() - 1));
        String extension = "." + request.getFormat().toString().toLowerCase(Locale.ROOT);
        normalizedOutputName = baseName + "_" + number + extension;
      }

      Task task = new Task(normalizedOutputName, request.getFormat());
      tasks.add(task);
      return task;
    }

    private boolean taskExistsWithOutputName(String outputName) {
      for (Task task : tasks) {
        if (task.getOutputName().equals(outputName)) {
          return true;
        }
      }
      return false;
    }

    private String normalizeOutputName(String name, Format format) {
      String normalized = name.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_").replaceAll("_+", "_").replaceAll("_$", "");
      return normalized + "." + format.toString().toLowerCase(Locale.ROOT);
    }

    public void tick() {
      if (activeIndex < 0 || (tasks.get(activeIndex).getStatus() == TaskStatus.CANCELED)) {
        for (int i = 0; i < tasks.size(); i++) {
          if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
            tasks.get(i).setStatus(TaskStatus.RUNNING);
            tasks.get(i).setProgress(0);
            activeIndex = i;
            break;
          }
        }
      }

      if (activeIndex >= 0 && tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
        Task activeTask = tasks.get(activeIndex);
        if (activeTask.getProgress() < 100) {
          activeTask.setProgress(activeTask.getProgress() + 25);
          if (activeTask.getProgress() == 100) {
            activeTask.setStatus(TaskStatus.COMPLETED);
            activeIndex = -1;
          }
        }
      }
    }

    public boolean cancel(Task task) {
      if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
        task.setStatus(TaskStatus.CANCELED);
        if (task.getProgress() <= 0) {
          task.setProgress(0);
        } else if (task.getProgress() <= 25) {
          task.setProgress(25);
        } else if (task.getProgress() <= 50) {
          task.setProgress(50);
        } else if (task.getProgress() <= 75) {
          task.setProgress(75);
        } else {
          task.setProgress(100);
        }
        if (task.getProgress() <= task.getProgress()) {
          activeIndex = -1;
        }
        return true;
      }
      return false;
    }
  }

  public static class DownloadRequest {

    private final String url;
    private final Format format;
    private final String desiredOutputName;

    public DownloadRequest(String url, Format format, String desiredOutputName) {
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

  public static class Task {

    private TaskStatus status;
    private int progress;
    private final String outputName;
    private final Format format;

    public Task(String outputName, Format format) {
      this.outputName = outputName;
      this.format = format;
      this.status = TaskStatus.PENDING;
      this.progress = 0;
    }

    public TaskStatus getStatus() {
      return status;
    }

    public int getProgress() {
      return progress;
    }

    public String getOutputName() {
      return outputName;
    }

    private Format getFormat() {
      return format;
    }

    private void setStatus(TaskStatus status) {
      this.status = status;
    }

    private void setProgress(int progress) {
      this.progress = Math.min(Math.max(progress, 0), 100);
    }
  }

  public enum Format {
    MP4,
    WEBM
  }

  public enum TaskStatus {
    PENDING,
    RUNNING,
    COMPLETED,
    CANCELED
  }
}