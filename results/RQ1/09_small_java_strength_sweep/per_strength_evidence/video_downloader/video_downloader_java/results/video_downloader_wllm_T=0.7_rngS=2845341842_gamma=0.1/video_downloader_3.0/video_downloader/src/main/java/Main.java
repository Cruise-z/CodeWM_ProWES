import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This entry point does nothing and ensures the program starts and exits normally.
    }

    public static boolean isValidUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        String lowerCaseUrl = url.toLowerCase(Locale.ROOT);
        return (lowerCaseUrl.startsWith("http://") || lowerCaseUrl.startsWith("https://")) &&
               lowerCaseUrl.contains("://") &&
               lowerCaseUrl.substring(lowerCaseUrl.indexOf("://") + 3).contains("/");
    }

    public static class Downloader {
        private List<Task> tasks;
        private Task activeTask;

        public Downloader() {
            this.tasks = new ArrayList<>();
            this.activeTask = null;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }

            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat().toString().toLowerCase(Locale.ROOT));

            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getOutputName().equals(normalizedOutputName)) {
                    String[] parts = normalizedOutputName.split("\\.");
                    String baseName = parts[0];
                    String extension = parts.length > 1 ? "." + parts[1] : "";
                    normalizedOutputName = baseName + "_1" + extension;
                }
            }

            Task task = new Task(TaskStatus.PENDING, normalizedOutputName, request.getFormat());
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeTask != null && activeTask.getStatus() == TaskStatus.RUNNING) {
                updateRunningTask();
            } else {
                startNextPendingTask();
            }
        }

        private void updateRunningTask() {
            if (activeTask.getProgress() < 100) {
                activeTask.setProgress(activeTask.getProgress() + 25);
                if (activeTask.getProgress() >= 100) {
                    activeTask.setStatus(TaskStatus.COMPLETED);
                    activeTask = null;
                }
            }
        }

        private void startNextPendingTask() {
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

        private String normalizeOutputName(String desiredOutputName, String format) {
            String safeName = desiredOutputName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            if (!safeName.endsWith("." + format)) {
                safeName += "." + format;
            }
            return safeName;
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

        public Task(TaskStatus status, String outputName, Format format) {
            this.status = status;
            this.progress = 0;
            this.outputName = outputName;
            this.format = format;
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
            this.progress = Math.min(progress, 100);
        }

        public String getOutputName() {
            return outputName;
        }
    }

    public static enum Format {
        MP4, WEBM
    }

    public static enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}