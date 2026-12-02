import java.util.ArrayList;
import java.util.List;
import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

  public static void main(String[] args) {
    // Main entry point, intentionally empty as per requirement
  }

  public static boolean isValidUrl(String url) {
    if (url == null || url.isEmpty()) {
      return false;
    }
    String regex = "^https?://[^ ]+$"; // Matches http or https with a non-empty host
    Pattern pattern = Pattern.compile(regex);
    return pattern.matcher(url).matches();
  }

  public static class Downloader {
    private List<Task> tasks;
    private int activeIndex;

    public Downloader() {
      tasks = new ArrayList<>();
      activeIndex = -1;
    }

    public Task enqueue(DownloadRequest request) {
      if (!isValidUrl(request.getUrl())) {
        throw new IllegalArgumentException("Invalid URL");
      }
      String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
      while (true) {
        boolean nameCollision = false;
        for (Task task : tasks) {
          if (task.getOutputName().equals(normalizedOutputName)) {
            nameCollision = true;
            break;
          }
        }
        if (!nameCollision) {
          break;
        }
        String baseName = normalizedOutputName.substring(0, normalizedOutputName.lastIndexOf('.'));
        String ext = normalizedOutputName.substring(normalizedOutputName.lastIndexOf('.') + 1);
        int index = 1;
        while (true) {
          String newName = baseName + "_" + index + "." + ext;
          nameCollision = false;
          for (Task task : tasks) {
            if (task.getOutputName().equals(newName)) {
              nameCollision = true;
              break;
            }
          }
          if (!nameCollision) {
            normalizedOutputName = newName;
            break;
          }
          index++;
        }
      }
      Task newTask = new Task(normalizedOutputName, request.getFormat());
      tasks.add(newTask);
      return newTask;
    }

    public void tick() {
      if (activeIndex == -1) {
        for (int i = 0; i < tasks.size(); i++) {
          if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
            tasks.get(i).status = TaskStatus.RUNNING;
            tasks.get(i).progress = 0;
            activeIndex = i;
            return;
          }
        }
      } else {
        Task activeTask = tasks.get(activeIndex);
        if (activeTask.getStatus() == TaskStatus.RUNNING) {
          if (activeTask.progress < 100) {
            if (activeTask.progress == 0) {
              activeTask.progress = 25;
            } else if (activeTask.progress == 25) {
              activeTask.progress = 50;
            } else if (activeTask.progress == 50) {
              activeTask.progress = 75;
            } else if (activeTask.progress == 75) {
              activeTask.progress = 100;
              activeTask.status = TaskStatus.COMPLETED;
              activeIndex = -1;
            }
          }
        }
      }
    }

    public boolean cancel(Task task) {
      if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
        task.status = TaskStatus.CANCELED;
        if (task == tasks.get(activeIndex)) {
          activeIndex = -1;
        }
        return true;
      }
      return false;
    }

    private String normalizeOutputName(String name, Format format) {
      String normalized = Normalizer.normalize(name, Normalizer.Form.NFKD).toLowerCase(Locale.ROOT);
      normalized = normalized.replaceAll("[^a-z0-9._-]", "_");
      String ext = "." + format.name().toLowerCase(Locale.ROOT);
      if (normalized.endsWith(ext)) {
        return normalized;
      } else {
        return normalized + ext;
      }
    }
  }

  public static class DownloadRequest {
    private String url;
    private Format format;
    private String desiredOutputName;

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
    private String outputName;
    private Format format;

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