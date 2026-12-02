import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

## src/main/java/Main.java
public class Main {

  public static void main(String[] args) {
    // No IO or external services; does not leave persistent state
  }

  public static boolean isValidUrl(String url) {
    if (url == null || url.isEmpty()) {
      return false;
    }
    String lowerCaseUrl = url.toLowerCase(Locale.ROOT);
    return (lowerCaseUrl.startsWith("http://") || lowerCaseUrl.startsWith("https://")) &&
        url.length() > 7 && !url.substring(7).startsWith("/");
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
        String baseName = normalizedOutputName.substring(0, normalizedOutputName.length() - request.getFormat().toString().toLowerCase(Locale.ROOT).length() - 1); // Remove extension
        int underscoreIndex = baseName.lastIndexOf("_");
        int number = 1;
        if (underscoreIndex != -1) {
          try {
            number = Integer.parseInt(baseName.substring(underscoreIndex + 1)) + 1;
            baseName = baseName.substring(0, underscoreIndex);
          } catch (NumberFormatException ignored) {
          }
        }
        normalizedOutputName = String.format("%s_%d%s", baseName, number, "." + request.getFormat().toString().toLowerCase(Locale.ROOT));
      }
      Task task = new Task(normalizedOutputName, request.getFormat());
      tasks.add(task);
      return task;
    }

    public void tick() {
      if (activeIndex == -1) {
        for (int i = 0; i < tasks.size(); i++) {
          if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
            tasks.get(i).setStatus(TaskStatus.RUNNING);
            tasks.get(i).setProgress(0);
            activeIndex = i;
            return;
          }
        }
      } else {
        Task activeTask = tasks.get(activeIndex);
        if (activeTask.getStatus() == TaskStatus.CANCELED) {
          activeIndex = -1;
        } else {
          int newProgress = Math.min(activeTask.getProgress() + 25, 100);
          activeTask.setProgress(newProgress);
          if (newProgress == 100) {
            activeTask.setStatus(TaskStatus.COMPLETED);
            activeIndex = -1;
          }
        }
      }
    }

    public boolean cancel(Task task) {
      if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
        task.setStatus(TaskStatus.CANCELED);
        if (task == tasks.get(activeIndex)) {
          activeIndex = -1;
        }
        return true;
      }
      return false;
    }

    private String normalizeOutputName(String name, Format format) {
      String lowerCaseName = name.toLowerCase(Locale.ROOT);
      StringBuilder safeName = new StringBuilder();
      for (char c : lowerCaseName.toCharArray()) {
        if (Character.isDigit(c) || Character.isLetterOrDigit(c) || c == '_' || c == '.' || c == '-') {
          safeName.append(c);
        } else {
          safeName.append('_');
        }
      }
      String baseName = safeName.toString().replaceAll("_+", "_").replaceAll("_$", "");
      return baseName + "." + format.toString().toLowerCase(Locale.ROOT);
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

    public void setStatus(TaskStatus status) {
      this.status = status;
    }

    public int getProgress() {
      return progress;
    }

    public void setProgress(int progress) {
      this.progress = progress;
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