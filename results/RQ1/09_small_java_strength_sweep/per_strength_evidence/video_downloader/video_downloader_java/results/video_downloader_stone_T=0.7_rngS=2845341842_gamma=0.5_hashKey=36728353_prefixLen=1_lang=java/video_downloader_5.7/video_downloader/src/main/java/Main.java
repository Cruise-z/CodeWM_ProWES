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
    // Scheme is 'http' or 'https' and host is non-empty; path is optional.
    String regex = "^https?://[^\\s/]+(/.+)*$";
    Pattern pattern = Pattern.compile(regex);
    return pattern.matcher(url).matches();
  }

  public static class Format {
    public static final Format MP4 = new Format("MP4");
    public static final Format WEBM = new Format("WEBM");

    private final String format;

    private Format(String format) {
      this.format = format;
    }

    public String getName() {
      return format;
    }

    @Override
    public String toString() {
      return format;
    }
  }

  public static class TaskStatus {
    public static final TaskStatus PENDING = new TaskStatus("PENDING");
    public static final TaskStatus RUNNING = new TaskStatus("RUNNING");
    public static final TaskStatus COMPLETED = new TaskStatus("COMPLETED");
    public static final TaskStatus CANCELED = new TaskStatus("CANCELED");

    private final String status;

    private TaskStatus(String status) {
      this.status = status;
    }

    public String getStatus() {
      return status;
    }

    @Override
    public String toString() {
      return status;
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
    private final String outputName;
    private final Format format;
    private volatile TaskStatus status;
    private volatile int progress;

    public Task(String outputName, Format format) {
      this.outputName = outputName;
      this.format = format;
      this.status = TaskStatus.PENDING;
      this.progress = 0;
    }

    public String getStatus() {
      return status.getStatus();
    }

    public int getProgress() {
      return progress;
    }

    public String getOutputName() {
      return outputName;
    }

    public void setTaskStatus(TaskStatus newStatus) {
      this.status = newStatus;
    }

    public void setTaskProgress(int newProgress) {
      this.progress = newProgress;
    }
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
        throw new IllegalArgumentException("Invalid URL.");
      }

      String normalizedOutputName = safeNaming(request.getDesiredOutputName(), request.getFormat());
      for (int suffix = 0; ; ++suffix) {
        String finalOutputName = suffix == 0
                                 ? normalizedOutputName
                                 : addSuffixToFilename(normalizedOutputName, suffix);

        if (findIndexOfTaskByOutputName(finalOutputName) == -1) {
          Task task = new Task(finalOutputName, request.getFormat());
          tasks.add(task);
          return task;
        }
      }
    }

    public void tick() {
      if (activeIndex == -1) {
        for (int i = 0; i < tasks.size(); ++i) {
          if (tasks.get(i).getStatus().equals(TaskStatus.PENDING.toString())) {
            tasks.get(i).setTaskStatus(TaskStatus.RUNNING);
            tasks.get(i).setTaskProgress(0);
            activeIndex = i;
            break;
          }
        }
      } else {
        Task activeTask = tasks.get(activeIndex);

        if (!activeTask.getStatus().equals(TaskStatus.CANCELED.toString())) {
          int newProgress = Math.min(activeTask.getProgress() + 25, 100);
          activeTask.setTaskProgress(newProgress);

          if (newProgress == 100) {
            activeTask.setTaskStatus(TaskStatus.COMPLETED);
            activeIndex = -1;
          }
        }
      }
    }

    public boolean cancel(Task task) {
      if (task.getStatus().equals(TaskStatus.CANCELED.toString())
          || task.getStatus().equals(TaskStatus.COMPLETED.toString())) {
        return false;
      }

      task.setTaskStatus(TaskStatus.CANCELED);
      if (task.getProgress() > 0) {
        task.setProgress(task.getProgress()); // Ensure immutable progress on cancel
      }

      if (task.getProgress() > 0 && this.activeIndex != -1 && this.tasks.get(activeIndex) == task) {
        activeIndex = -1;
      }

      return true;
    }

    private String addSuffixToFilename(String filename, int number) {
      int dotPos = filename.lastIndexOf(".");
      String base;
      String ext;

      if (dotPos >= 0) {
        base = filename.substring(0, dotPos);
        ext = "." + filename.substring(dotPos + 1).toLowerCase(Locale.ROOT);
      } else {
        base = filename;
        ext = "." + format.getName().toLowerCase(Locale.ROOT);
      }

      return base + "_" + number + ext;
    }

    private String safeNaming(String name, Format format) {
      String normalized = Normalizer
          .normalize(Normalizer.Form.NFKD, name)
          .toLowerCase(Locale.ROOT)
          .replaceAll("[^a-z0-9._-]", "_");

      String ext = "." + format.getName().toLowerCase(Locale.ROOT);
      if (normalized.endsWith(ext)) {
        return normalized;
      } else {
        return normalized + ext;
      }
    }

    private int findIndexOfTaskByOutputName(String name) {
      for (int i = 0; i < this.tasks.size(); ++i) {
        if (this.tasks.get(i).getOutputName().equals(name))
          return i;
      }
      return -1;
    }
  }
}