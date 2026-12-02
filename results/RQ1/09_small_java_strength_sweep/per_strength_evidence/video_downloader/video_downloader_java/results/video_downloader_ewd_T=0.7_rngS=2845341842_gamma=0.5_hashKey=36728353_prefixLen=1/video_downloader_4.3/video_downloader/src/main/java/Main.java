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
    String[] parts = url.split("://");
    if (parts.length != 2) {
      return false;
    }
    String hostAndOptionalPath = parts[1];
    String host = hostAndOptionalPath.split("/")[0].toLowerCase(Locale.ROOT);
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

      String normalizedOutputName = safeNormalize(request.getDesiredOutputName(), request.getFormat());
      while (true) {
        boolean nameCollision = tasks.stream().anyMatch(task -> task.getOutputName().equals(normalizedOutputName));
        if (!nameCollision) {
          break;
        }
        int lastIndexOfDot = normalizedOutputName.lastIndexOf('.');
        String baseName = normalizedOutputName.substring(0, lastIndexOfDot);
        String extension = normalizedOutputName.substring(lastIndexOfDot + 1);
        String suffix = "_" + tasks.stream()
            .map(Task::getOutputName)
            .map(name -> {
              int index = name.indexOf('_');
              if (index == -1) return null;
              String num = name.substring(index + 1).replace('.' + extension, "");
              try {
                return Integer.parseInt(num, 10);
              } catch (NumberFormatException ignored) {}
              return null;
            })
            .filter(num -> num != null)
            .mapToInt(n -> n)
            .max()
            .orElse(0) + 1;
        normalizedOutputName = baseName + "_" + suffix + "." + extension;
      }

      Task task = new Task(normalizedOutputName, request.getFormat());
      tasks.add(task);
      return task;
    }

    public void tick() {
      if (activeIndex >= 0 && !isTaskRunning()) {
        tasks.remove(activeIndex);
        activeIndex = -1;
      }

      if (!hasActiveTask() && hasNextPending()) {
        tasks.get(nextPendingIndex()).setStatus(TaskStatus.RUNNING);
        tasks.get(nextPendingIndex()).setProgress(0);
        activeIndex = nextPendingIndex();
      }

      if (!hasActiveTask()) {
        return;
      }

      Task activeTask = tasks.get(activeIndex);

      if (!activeTask.isCanceled()) {
        if (activeTask.getProgress() <= 75) {
          activeTask.setProgress(activeTask.getProgress() + 25);
        } else {
          activeTask.setStatus(TaskStatus.COMPLETED);
          activeTask.setProgress(100);
          activeIndex = -1;
        }
      }

    }

    private boolean hasNextPending() {
      return nextPendingIndex() != -1;
    }

    private int nextPendingIndex() {
      for (int i = 0; i < tasks.size(); i++) {
        if (tasks.get(i).getStatus().equals(TaskStatus.PENDING)) {
          return i;
        }
      }
      return -1;
    }

    private boolean hasActiveTask() {
      return activeIndex > -1;
    }

    private boolean isTaskRunning() {
      return tasks.stream().anyMatch(task -> task.getStatus() == TaskStatus.RUNNING);
    }

    private boolean isTaskComplete() {
      return tasks.stream().anyMatch(task -> task.getStatus() == TaskStatus.COMPLETED);
    }

    private boolean isTaskCanceled() {
      return tasks.stream().anyMatch(task -> task.getStatus() == TaskStatus.CANCELED);
    }

    public boolean cancel(Task task) {
      for (Task t : tasks) {
        if (t == task && !task.isCanceled()) {
          task.setProgress(task.getStatus() == TaskStatus.RUNNING ? task.getProgress() : 0);
          task.setStatus(TaskStatus.CANCELED);
          if (task == activeTask()) {
            tasks.remove(activeIndex);
            activeIndex = -1;
            tick();
          }
          return true;
        }
      }
      return false;
    }

    private Task activeTask() {
      return (hasActiveTask()) ? tasks.get(activeIndex) : null;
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

    public String getUrl() { return url; }

    public Format getFormat() { return format; }

    public String getDesiredOutputName() { return desiredOutputName; }

  }

  public static class Task {
    private TaskStatus status;
    private int progress;
    private final String outputName;
    private final Format format;

    Task(String outputName, Format format) {
      status = TaskStatus.PENDING;
      progress = 0;
      this.outputName = outputName;
      this.format = format;
    }

    TaskStatus getStatus() { return status; }

    void setStatus(TaskStatus status) { this.status = status; }

    int getProgress() { return progress; }

    void setProgress(int progress) { this.progress = Math.min(100, Math.max(0, progress)); }

    String getOutputName() { return outputName; }

    boolean isRunning() { return status == TaskStatus.RUNNING; }

    boolean isComplete() { return status == TaskStatus.COMPLETED; }

    boolean isCanceled() { return status == TaskStatus.CANCELED; }

  }

  public static enum Format {
    MP4, WEBM
  }

  public static enum TaskStatus {
    PENDING, RUNNING, COMPLETED, CANCELED
  }

  private static String safeNormalize(String input, Format format) {
    String normalizedInput = input.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
    String baseName = normalizedInput.replaceAll("\\.[^.]*$", "");
    String suffix = "." + format.name().toLowerCase(Locale.ROOT);
    if (!normalizedInput.equals(baseName)) {
      suffix = "_" + suffix;
    } else {
      baseName = normalizedInput;
    }
    return baseName + suffix;
  }
}