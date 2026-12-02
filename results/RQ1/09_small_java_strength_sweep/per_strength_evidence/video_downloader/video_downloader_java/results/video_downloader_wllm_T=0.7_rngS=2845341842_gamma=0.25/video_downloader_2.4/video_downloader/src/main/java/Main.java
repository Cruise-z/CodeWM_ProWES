import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This entry point does nothing for tests, just returns normally.
    }

    public static boolean isValidUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        String[] parts = url.split("://");
        if (parts.length != 2) {
            return false;
        }
        String scheme = parts[0];
        String rest = parts[1];
        return ("http".equals(scheme) || "https".equals(scheme)) && !rest.isEmpty();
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
            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(normalizedOutputName, request.getFormat());
            ensureUniqueOutputName(task);
            tasks.add(task);
            return task;
        }

        private String normalizeOutputName(String desiredOutputName, Format format) {
            if (desiredOutputName == null || desiredOutputName.isEmpty()) {
                throw new IllegalArgumentException("Desired output name cannot be null or empty");
            }
            String safeName = desiredOutputName.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
            int extensionIndex = safeName.lastIndexOf('.');
            if (extensionIndex != -1) {
                safeName = safeName.substring(0, extensionIndex);
            }
            return safeName + "." + format.name().toLowerCase(Locale.ROOT);
        }

        private void ensureUniqueOutputName(Task task) {
            for (int i = 1; ; i++) {
                boolean isUnique = true;
                for (Task existingTask : tasks) {
                    if (existingTask.getOutputName().equals(task.getOutputName())) {
                        isUnique = false;
                        break;
                    }
                }
                if (isUnique) {
                    return;
                }
                String nameWithoutExtension = task.outputName.substring(0, task.outputName.lastIndexOf('.'));
                String extension = task.outputName.substring(task.outputName.lastIndexOf('.'));
                task.outputName = nameWithoutExtension + "_" + i + extension;
            }
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).status != TaskStatus.CANCELED) {
                Task task = tasks.get(activeIndex);
                if (task.progress < 100) {
                    task.progress += 25;
                    if (task.progress > 100) {
                        task.progress = 100;
                    }
                }
                if (task.progress == 100) {
                    task.status = TaskStatus.COMPLETED;
                    activeIndex = -1;
                }
            } else {
                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);
                    if (task.status == TaskStatus.PENDING) {
                        task.status = TaskStatus.RUNNING;
                        task.progress = 0;
                        activeIndex = i;
                        return;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.status == TaskStatus.PENDING || task.status == TaskStatus.RUNNING) {
                task.status = TaskStatus.CANCELED;
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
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