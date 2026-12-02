
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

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
            this.progress = progress;
        }
    }

    // Downloader managing and advancing download tasks
    public static class Downloader {
        private List<Task> tasks;
        private HashMap<String, Integer> outputNameCollisions;
        private Task activeTask;

        public Downloader() {
            tasks = new ArrayList<>();
            outputNameCollisions = new HashMap<>();
        }

        public Task enqueue(DownloadRequest request) {
            String normalizedOutputName = safeNormalizeFileName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(TaskStatus.PENDING, 0, normalizedOutputName);
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeTask != null && activeTask.getStatus() != TaskStatus.CANCELED) {
                advanceProgress();
                return;
            }

            for (Task task : tasks) {
                if (task.getStatus() == TaskStatus.PENDING) {
                    task.setStatus(TaskStatus.RUNNING);
                    task.setProgress(0);
                    activeTask = task;
                    break;
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                return true;
            }
            return false;
        }

        private void advanceProgress() {
            if (activeTask == null) {
                return;
            }

            if (activeTask.getProgress() < 100) {
                activeTask.setProgress(activeTask.getProgress() + 25);
                if (activeTask.getProgress() > 100) {
                    activeTask.setProgress(100);
                }
            }

            if (activeTask.getProgress() == 100) {
                activeTask.setStatus(TaskStatus.COMPLETED);
                activeTask = null;
            }
        }

        private String safeNormalizeFileName(String fileName, Format format) {
            String lowerCaseName = fileName.toLowerCase(Locale.ROOT)
                    .replaceAll("[^a-z0-9._-]", "_")
                    + "." + format.name().toLowerCase(Locale.ROOT);

            String base = "";
            String ext = "";
            if (lowerCaseName.contains(".")) {
                base = lowerCaseName.substring(0, lowerCaseName.lastIndexOf("."));
                ext = lowerCaseName.substring(lowerCaseName.lastIndexOf("."));
            } else {
                base = lowerCaseName;
            }

            String candidate = base + ext;
            if (outputNameCollisions.containsKey(candidate)) {
                outputNameCollisions.put(candidate, outputNameCollisions.get(candidate) + 1);
                return base + "_" + outputNameCollisions.get(candidate) + ext;
            }

            outputNameCollisions.put(candidate, 0);
            return candidate;
        }
    }

    // Validates URLs based on the scheme and host requirements
    public static boolean isValidUrl(String url) {
        if (url == null) {
            return false;
        }
        try {
            String[] parts = url.split(":", -1);
            if (parts.length >= 2 && "http".equalsIgnoreCase(parts[0].toLowerCase()) || "https".equalsIgnoreCase(parts[0].toLowerCase())) {
                parts[1] = ":" + parts[1];
                return !parts[1].startsWith(":///") && parts[1].contains("///") ? true : false;
            }
        } catch (Exception ignore) {}

        return false;
    }

    // Runtime entrypoint that does nothing but ensure proper return
    public static void main(String[] args) {}
}