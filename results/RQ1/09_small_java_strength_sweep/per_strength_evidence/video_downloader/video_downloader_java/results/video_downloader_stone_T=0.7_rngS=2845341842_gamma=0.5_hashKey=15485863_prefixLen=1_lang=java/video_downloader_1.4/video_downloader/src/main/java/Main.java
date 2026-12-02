import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // Main entry point that starts and returns normally without IO or external services
    }

    public static boolean isValidUrl(String url) {
        // Validate URL to ensure it starts with http or https and has a non-empty host
        if (url == null || url.isEmpty()) {
            return false;
        }
        String lowerCaseUrl = url.toLowerCase(Locale.ROOT);
        return (lowerCaseUrl.startsWith("http://") || lowerCaseUrl.startsWith("https://")) &&
               lowerCaseUrl.contains("://") &&
               lowerCaseUrl.indexOf("/", lowerCaseUrl.indexOf("://") + 3) != -1;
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
                throw new IllegalArgumentException("Invalid URL: " + request.getUrl());
            }

            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task newTask = new Task(TaskStatus.PENDING, safeOutputName, request.getFormat());

            // Handle name collision
            String originalName = safeOutputName;
            int suffix = 1;
            while (taskExistsWithOutputName(newTask.getOutputName())) {
                String[] parts = originalName.split("\\.");
                String baseName = parts[0];
                String extension = parts.length > 1 ? "." + parts[1] : "";
                newTask.outputName = baseName + "_" + suffix + extension;
                suffix++;
            }

            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).setStatus(TaskStatus.RUNNING);
                        tasks.get(i).setProgress(0);
                        activeIndex = i;
                        break;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    int newProgress = activeTask.getProgress() + 25;
                    if (newProgress <= 100) {
                        activeTask.setProgress(newProgress);
                    }
                    if (newProgress >= 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (activeIndex >= 0 && tasks.get(activeIndex) == task) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private boolean taskExistsWithOutputName(String outputName) {
            for (Task task : tasks) {
                if (task.getOutputName().equals(outputName)) {
                    return true;
                }
            }
            return false;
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

    private static String normalizeOutputName(String desiredOutputName, Format format) {
        // Normalize the output name by replacing unsafe characters and forcing the extension
        String safeName = desiredOutputName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
        String[] parts = safeName.split("\\.");
        String baseName = parts[0];
        String extension = format.toString().toLowerCase(Locale.ROOT);
        return baseName + "." + extension;
    }
}