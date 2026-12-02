
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Main {

    // Enum for supported video formats
    public static enum Format {
        MP4, WEBM
    }

    // Enum for task statuses
    public static enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    // Immutable Download Request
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

    // Task representing a download
    public static class Task {
        private TaskStatus status;
        private int progress;
        private final String outputName;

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

    // Downloader managing the queue of downloads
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

            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task newTask = new Task(TaskStatus.PENDING, 0, safeOutputName);

            // Handle name collision
            Map<String, Integer> nameCountMap = new HashMap<>();
            for (Task task : tasks) {
                nameCountMap.put(task.getOutputName(), nameCountMap.getOrDefault(task.getOutputName(), 0) + 1);
            }
            if (nameCountMap.containsKey(safeOutputName)) {
                int count = nameCountMap.get(safeOutputName);
                newTask.setOutputName(insertSuffixIfNeeded(safeOutputName, count));
            }

            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        activeIndex = i;
                        tasks.get(activeIndex).setStatus(TaskStatus.RUNNING);
                        tasks.get(activeIndex).setProgress(0);
                        return;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() != TaskStatus.CANCELED) {
                    int newProgress = Math.min(100, activeTask.getProgress() + 25);
                    activeTask.setProgress(newProgress);
                    if (newProgress >= 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1; // Clear active index once task is completed
                    }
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

        // Helper function to normalize the output name
        private String normalizeOutputName(String name, Format format) {
            String lowerCaseName = name.toLowerCase(Locale.ROOT);
            String safeName = lowerCaseName.replaceAll("[^a-z0-9._-]", "_");
            String extension = "." + format.name().toLowerCase(Locale.ROOT);
            if (safeName.endsWith(extension)) {
                return safeName.substring(0, safeName.length() - extension.length()) + extension;
            }
            return safeName + extension;
        }

        // Helper function to insert suffix for name collision handling
        private String insertSuffixIfNeeded(String name, int count) {
            if (count == 0) {
                return name;
            }
            StringBuilder sb = new StringBuilder();
            int dotIndex = name.lastIndexOf('.');
            if (dotIndex == -1) {
                return name + "_" + count;
            }
            sb.append(name.substring(0, dotIndex))
              .append("_")
              .append(count)
              .append(name.substring(dotIndex));
            return sb.toString();
        }
    }

    // Validates URL for HTTP or HTTPS protocols with a non-empty host
    public static boolean isValidUrl(String url) {
        try {
            String protocol;
            String host;

            if (url.startsWith("http://")) {
                protocol = "http://";
            } else if (url.startsWith("https://")) {
                protocol = "https://";
            } else {
                return false;
            }

            String remainder = url.substring(protocol.length());

            if (remainder.isEmpty() || remainder.startsWith("/")) {
                return false;
            }

            if (remainder.contains("/")) {
                host = remainder.substring(0, remainder.indexOf("/"));
            } else {
                host = remainder;
            }

            return !host.isEmpty();

        } catch (Exception e) {
            return false;
        }
    }

    // Main entry point
    public static void main(String[] args) {
        // This function intentionally left empty as per the task requirement
    }
}