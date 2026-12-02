
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This entry point does nothing for tests, to ensure no persistent global state is affected.
    }

    public static boolean isValidUrl(String url) {
        String urlLower = url.toLowerCase(Locale.ROOT);
        return (urlLower.startsWith("http://") || urlLower.startsWith("https://")) && urlLower.indexOf('/', 7) > 7;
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

            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getOutputName().equals(normalizedOutputName)) {
                    String[] parts = normalizedOutputName.split("\\.");
                    String baseName = parts[0];
                    String extension = parts.length > 1 ? "." + parts[1] : "";
                    normalizedOutputName = baseName + "_1" + extension;
                    break;
                }
            }

            Task task = new Task(normalizedOutputName, request.getFormat());
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
                // Increase progress of the running task
                Task task = tasks.get(activeIndex);
                if (task.getProgress() < 100) {
                    task.setProgress(task.getProgress() + 25);
                }
                if (task.getProgress() == 100) {
                    task.setStatus(TaskStatus.COMPLETED);
                    activeIndex = -1;
                }
            } else {
                // Find and start the next pending task
                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);
                    if (task.getStatus() == TaskStatus.PENDING) {
                        task.setStatus(TaskStatus.RUNNING);
                        task.setProgress(0);
                        activeIndex = i;
                        break;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                // If the task was running, keep its progress where it is
                // If the task was pending, set its progress to 0 and clear the active index if needed
                if (task.getProgress() == 0 || activeIndex != -1 && tasks.get(activeIndex).equals(task)) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String desiredName, Format format) {
            String safeName = desiredName.toLowerCase(Locale.ROOT);
            safeName = safeName.replaceAll("[^a-z0-9._-]", "_");
            safeName = safeName.replaceAll("\\." + format.name().toLowerCase(Locale.ROOT) + "$", "");
            return safeName + "." + format.name().toLowerCase(Locale.ROOT);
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

        public Task(String outputName, Format format) {
            this.status = TaskStatus.PENDING;
            this.progress = 0;
            this.outputName = outputName;
            this.format = format;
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