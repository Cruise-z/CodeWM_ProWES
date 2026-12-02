import java.util.ArrayList;
import java.util.List;
import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Pattern;

## src/main/java/Main.java
public class Main {

  public static void main(String[] args) {
      // Main entry point, intentionally left blank for the test
  }

  public static boolean isValidUrl(String url) {
      String regex = "^https?://[^ ]+";
      return Pattern.matches(regex, url);
  }

  public static class Format {
      public static final Format MP4 = new Format("mp4");
      public static final Format WEBM = new Format("webm");

      private final String name;

      private Format(String name) {
          this.name = name;
      }

      public String getName() {
          return name;
      }
  }

  public static class TaskStatus {
      public static final TaskStatus PENDING = new TaskStatus("PENDING");
      public static final TaskStatus RUNNING = new TaskStatus("RUNNING");
      public static final TaskStatus COMPLETED = new TaskStatus("COMPLETED");
      public static final TaskStatus CANCELLED = new TaskStatus("CANCELED");

      private final String name;

      private TaskStatus(String name) {
          this.name = name;
      }

      public String getName() {
          return name;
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
      private final Format format;
      private final String outputName;
      private volatile int progress;
      private volatile TaskStatus status;

      public Task(Format format, String outputName) {
          this.format = format;
          this.outputName = outputName;
          this.progress = 0;
          this.status = TaskStatus.PENDING;
      }

      public int getProgress() {
          return progress;
      }

      public String getOutputName() {
          return outputName;
      }

      public TaskStatus getStatus() {
          return status;
      }

      public void setProgress(int progress) {
          this.progress = Math.min(100, Math.max(0, progress));
      }

      public void setStatus(TaskStatus status) {
          this.status = status;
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

          String normalizedOutputName = safeNormalize(request.getDesiredOutputName()) + "." + request.getFormat().getName();

          int index = 0;
          while (true) {
              String nameToUse = index == 0 ? normalizedOutputName : addSuffixToName(normalizedOutputName, index);

              if (findTaskByOutputName(nameToUse) == null) {
                  Task task = new Task(request.getFormat(), nameToUse);
                  tasks.add(task);
                  return task;
              }

              index++;
          }
      }

      public void tick() {
          if (activeIndex != -1) {
              Task current = tasks.get(activeIndex);

              if (current.getStatus() == TaskStatus.CANCELLED) {
                  // Do not change state of CANCELLED task
                  return;
              } else if (current.getStatus() == TaskStatus.RUNNING) {
                  updateProgress(current);
              }
              return;
          }

          for (int i = 0; i < tasks.size(); i++) {
              Task pendingTask = tasks.get(i);

              if (pendingTask.getStatus() == TaskStatus.PENDING) {
                  activeIndex = i;
                  pendingTask.setStatus(TaskStatus.RUNNING);
                  return;
              }
          }
      }

      public boolean cancel(Task task) {
          if (task.getStatus() == TaskStatus.CANCELLED || task.getStatus() == TaskStatus.COMPLETED) {
              return false;
          }

          task.setProgress(task.getStatus() == TaskStatus.RUNNING ? task.getProgress() : 0);
          task.setStatus(TaskStatus.CANCELLED);
          if (task == getActiveTask()) {
              activeIndex = -1;
          }
          
          return true;
      }

      private Task findTaskByOutputName(String name) {
          for (Task task : tasks) {
              if (task.getOutputName().equals(name)) {
                  return task;
              }
          }
          return null;
      }

      private Task getActiveTask() {
          if (activeIndex == -1) {
              return null;
          }
          
          return tasks.get(activeIndex);
      }

      private void updateProgress(Task runningTask) {
          runningTask.setProgress(runningTask.getProgress() + 25);
          
          if (runningTask.getProgress() == 100) {
              runningTask.setStatus(TaskStatus.COMPLETED);
              activeIndex = -1;
          }
      }

      private String addSuffixToName(String name, int index) {
          String base = name.substring(0, name.lastIndexOf('.')); 
          String ext = name.substring(name.lastIndexOf('.') + 1); 

          return base + "_" + index + "." + ext;
      }

      private String safeNormalize(String name) {
          String normalized = Normalizer.normalize(name, Normalizer.Form.NFKD)
                                        .toLowerCase(Locale.ROOT)
                                        .replace(' ', '_')
                                        .replaceAll("[^a-z0-9._-]", "_");

          return normalized;
      }
  }
}