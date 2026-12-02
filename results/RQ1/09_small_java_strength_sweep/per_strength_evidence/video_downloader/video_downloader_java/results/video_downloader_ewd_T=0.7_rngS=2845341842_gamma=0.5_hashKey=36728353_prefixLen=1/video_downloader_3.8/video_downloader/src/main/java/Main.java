import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

  public static void main(String[] args) {}

  public static boolean isValidUrl(String url) {
    if (url == null || url.isEmpty()) {
      return false;
    }
    String regex = "^https?://[^ ]+$";
    Pattern pattern = Pattern.compile(regex);
    return pattern.matcher(url).matches();
  }

  public static class Downloader {

    private final List<Task> tasks;
    private int activeIndex;

    public Downloader() {
      this.tasks = new ArrayList<>();
      this.activeIndex = -1;
    }

    public Task enqueue(DownloadRequest request) {
      if (!isValidUrl(request.getUrl())) {
        throw new IllegalArgumentException("Invalid URL");
      }

      String outputName = generateUniqueOutputName(request.getDesiredOutputName(), request.getFormat());
      Task task = new Task(outputName, request.getFormat());
      tasks.add(task);
      return task;
    }

    private String generateUniqueOutputName(String desiredOutputName, Format format) {
      desiredOutputName = Normalizer.normalize(desiredOutputName, Normalizer.Form.NFD)
                                   .toLowerCase(Locale.ROOT)
                                   .replaceAll("[^a-z0-9._-]", "_");

      String baseOutputName = desiredOutputName.replaceAll("\\.[^.]*$", "");
      String ext = "." + format.toString().toLowerCase(Locale.ROOT);
      desiredOutputName = baseOutputName + ext;

      for (int suffix = 0; ; suffix++) {
        boolean isDuplicate = tasks.stream()
                                    .anyMatch(task -> task.getOutputName().equals(desiredOutputName));
        if (!isDuplicate) {
          break;
        }
        desiredOutputName = baseOutputName + (suffix > 0 ? ("_" + suffix) : "") + ext;
      }

      return desiredOutputName;
    }

    public void tick() {
      if (activeIndex < 0 || tasks.get(activeIndex).getStatus() != TaskStatus.RUNNING) {
        int pendingIndex = tasks.indexOf(tasks.stream()
                                              .filter(task -> task.getStatus() == TaskStatus.PENDING)
                                              .findFirst()
                                              .orElse(null));
        if (pendingIndex >= 0) {
          activeIndex = pendingIndex;
          tasks.get(activeIndex).status = TaskStatus.RUNNING;
          tasks.get(activeIndex).progress = 0;
        } else {
          activeIndex = -1;
        }
      }

      if (activeIndex >= 0 && tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
        Task activeTask = tasks.get(activeIndex);
        if (activeTask.progress == 0) {
          activeTask.progress += 25;
        } else if (activeTask.progress == 25) {
          activeTask.progress += 25;
        } else if (activeTask.progress == 50) {
          activeTask.progress += 25;
        } else if (activeTask.progress == 75) {
          activeTask.progress += 25;
          activeTask.status = TaskStatus.COMPLETED;
          activeIndex = -1;
        }
      }
    }

    public boolean cancel(Task task) {
      if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
        task.status = TaskStatus.CANCELED;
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

    private Task(String outputName, Format format) {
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
  }

  public enum Format {
    MP4, WEBM
  }

  public enum TaskStatus {
    PENDING, RUNNING, COMPLETED, CANCELED
  }
}