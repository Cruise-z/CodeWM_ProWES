import java.util.ArrayList;
import java.util.List;
import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

  public static void main(String[] args) {
      // No IO or external services; does not leave persistent state affecting tests.
  }

  public static boolean isValidUrl(String url) {
      // URL validation: only 'http' or 'https' scheme, non-empty host, optional path.
      Pattern pattern = Pattern.compile("^(?:http|https):\/\/([^\\/\\s$]+)$", Pattern.CASE_INSENSITIVE);
      return pattern.matcher(url).matches();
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
      public static final TaskStatus CANCELED = new TaskStatus("CANCELED");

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
      private TaskStatus status;
      private int progress;
      private final String outputName;

      public Task(Format format, String outputName) {
          this.format = format;
          this.outputName = outputName;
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

      public void setRunning() {
          this.status = TaskStatus.RUNNING;
      }

      public void setCanceled() {
          this.status = TaskStatus.CANCELED;
      }

      public void setCompleted() {
          this.status = TaskStatus.COMPLETED;
      }

      public void incrementProgress(int increment) {
          if (status != TaskStatus.CANCELED) {
              this.progress = Math.min(100, this.progress + increment);
              if (this.progress == 100) {
                  setCompleted();
              }
          }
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

          String outputName = generateNormalizedFilename(request.getDesiredOutputName(), request.getFormat());
          Task task = new Task(request.getFormat(), outputName);
          while (taskExistsWithOutputName(task.getOutputName())) {
              String baseOutputName = outputName.substring(0, outputName.length() - request.getFormat().getName().length() - 1); // Remove .ext
              String suffix = "_1.";
              int underscoreIndex = outputName.lastIndexOf("_") + 1;
              if (underscoreIndex > 0 && isSuffixNumeric(outputName.substring(underscoreIndex))) {
                  int number = Integer.parseInt(outputName.substring(underscoreIndex).replace(".",
                          ""));
                  suffix = "_" + (number + 1) + ".";
                  outputName = baseOutputName + suffix + request.getFormat().getName().toLowerCase(Locale.ROOT);
              } else {
                  outputName = outputName.replace(".", suffix + request.getFormat().getName().toLowerCase(Locale.ROOT));
                  task.setOutputName(outputName);
              }
              task.setOutputName(outputName);
          }
          tasks.add(task);
          return task;
      }

      public void tick() {
          if (activeIndex == -1 || (activeIndex >= 0 && tasks.get(activeIndex).getStatus().equals(TaskStatus.CANCELED))) {
              for (int i = 0; i < tasks.size(); i++) {
                  if (tasks.get(i).getStatus().equals(TaskStatus.PENDING)) {
                      tasks.get(i).setRunning();
                      activeIndex = i;
                      break;
                  }
              }
              return;
          }

          Task activeTask = tasks.get(activeIndex);

          if (activeTask.getStatus() != TaskStatus.CANCELED) {
              activeTask.incrementProgress(25);
              if (activeTask.getStatus() == TaskStatus.COMPLETED) {
                  activeIndex = -1;
              }
          }
      }

      public boolean cancel(Task task) {
          if (task.getStatus() == TaskStatus.RUNNING || task.getStatus() == TaskStatus.PENDING) {
              task.setCanceled();
              if (task.equals(tasks.get(activeIndex))) {
                  activeIndex = -1;
              }
              return true;
          }
          return false;
      }

      private boolean isSuffixNumeric(String suffix) {
          try {
              Double.parseDouble(suffix);
              return true;
          } catch (NumberFormatException ignored) {
          }
          return false;
      }

      private boolean taskExistsWithOutputName(String name) {
          for (Task task : tasks) {
              if (task.getOutputName().equals(name)) {
                  return true;
              }
          }
          return false;
      }

      private String generateNormalizedFilename(String name, Format format) {
          String normalized = Normalizer.normalize(name, Normalizer.Form.NFKD)
                  .toLowerCase(Locale.ROOT)
                  .replaceAll("[^a-zA-Z0-9\\-._]", "_") + "." + format.getName().toLowerCase(Locale.ROOT);
          return normalized;
      }
  }
}