import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

## src/main/java/Main.java

public class Main {

    // Enum for supported video formats
    public static enum Format {
        MP4, WEBM
    }

    // Enum for task statuses
    public static enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    // Immutable Download Request Data Holder
    public static class DownloadRequest {
        private final String url;
        private final Format format;
        private final String desiredOutputName;

        public DownloadRequest(String url, Format format, String desiredOutputName) {
            if (!isValidUrl(url)) {
                throw new IllegalArgumentException("Invalid URL");
            }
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

    // Task representing a download job
    public static class Task {
        private TaskStatus status;
        private int progress;
        private String outputName;

        public Task(TaskStatus status, int progress, String outputName) {
            this.status = status;
            this.progress = progress;
            this.outputName = outputName;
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

        public void setStatus(TaskStatus status) {
            this.status = status;
        }

        public void setProgress(int progress) {
            if (status != TaskStatus.CANCELED) {
                this.progress = progress;
            }
        }
    }

    // Downloader managing the queue of downloads
    public static class Downloader {
        private List<Task> tasks;
        private HashMap<String, Integer> outputNameCollisions;
        private Task activeTask;

        public Downloader() {
            tasks = new ArrayList<>();
            outputNameCollisions = new HashMap<>();
        }

        public Task enqueue(DownloadRequest request) {
            String safeOutputName = getSafeOutputName(request.getFormat().toString().toLowerCase(),
                    request.getDesiredOutputName());
            Task task = new Task(TaskStatus.PENDING, 0, safeOutputName);
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeTask == null) {
                for (Task task : tasks) {
                    if (task.getStatus() == TaskStatus.PENDING) {
                        activeTask = task;
                        activeTask.setStatus(TaskStatus.RUNNING);
                        activeTask.setProgress(0);
                        return;
                    }
                }
            } else {
                if (activeTask.getStatus() != TaskStatus.CANCELED) {
                    int newProgress = Math.min(100, activeTask.getProgress() + 25);
                    activeTask.setProgress(newProgress);
                    if (activeTask.getProgress() == 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeTask = null;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() != TaskStatus.RUNNING && task.getStatus() != TaskStatus.PENDING) {
                return false;
            }
            task.setProgress(task.getStatus() == TaskStatus.RUNNING ? task.getProgress() : 0);
            task.setStatus(TaskStatus.CANCELED);
            if (task.equals(activeTask)) {
                activeTask = null; // clear the active index if the active task is canceled
            }
            return true;
        }

        private String getSafeOutputName(String format, String desiredOutputName) {
            String lowerCaseName = desiredOutputName.toLowerCase();
            String safeFileName = lowerCaseName.replaceAll("[^a-z0-9._-]", "_") + "." + format;
            if (outputNameCollisions.containsKey(safeFileName)) {
                Integer counter = outputNameCollisions.get(safeFileName);
                outputNameCollisions.put(safeFileName, counter + 1);
                return insertSuffixBeforeExtension(lowerCaseName, counter, format);
            }
            outputNameCollisions.put(safeFileName, 1);
            return safeFileName;
        }

        private String insertSuffixBeforeExtension(String nameWithoutFormat, int counter, String format) {
            String prefix = nameWithoutFormat.substring(0, nameWithoutFormat.length() - format.length() - 1);
            String suffix = String.format("_%d", counter);
            String modifiedFileName = String.format("%s%s.%s", prefix, suffix, format);
            if (outputNameCollisions.containsKey(modifiedFileName)) {
                return insertSuffixBeforeExtension(nameWithoutFormat, counter + 1, format);
            }
            outputNameCollisions.put(modifiedFileName, 1);
            return modifiedFileName;
        }
    }

    // Runtime entrypoint that does nothing but comply with protocol
    public static void main(String[] args) {}

    // Validates URL for HTTP or HTTPS and a non-empty host
    public static boolean isValidUrl(String url) {
        try {
            url = url.trim().toLowerCase(Locale.ROOT);
            if ((url.startsWith("http://") || url.startsWith("https://"))
                    && !url.contains("//")) { // invalid URLs like "ftp://"
                return true;
            }
        } catch (Exception ignore) {}
        return false;
    }
}