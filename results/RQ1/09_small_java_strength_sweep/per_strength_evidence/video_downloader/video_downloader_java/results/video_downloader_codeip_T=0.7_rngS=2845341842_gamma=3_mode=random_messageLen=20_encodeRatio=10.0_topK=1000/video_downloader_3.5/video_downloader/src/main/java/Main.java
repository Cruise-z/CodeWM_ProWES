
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
        private String url;
        private Format format;
        private String desiredOutputName;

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

    // Task representing a download
    public static class Task {
        private TaskStatus status;
        private int progress;
        private String outputName;
        private Format format;

        public Task(TaskStatus status, int progress, String outputName, Format format) {
            this.status = status;
            this.progress = progress;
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

    // Downloader managing the queue of downloads
    public static class Downloader {
        private List<Task> tasks;
        private Map<String, Integer> outputNameCollisions;
        private int activeIndex;

        public Downloader() {
            tasks = new ArrayList<>();
            outputNameCollisions = new HashMap<>();
            activeIndex = -1; // No task is active initially
        }

        public Task enqueue(DownloadRequest request) {
            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(TaskStatus.PENDING, 0, normalizedOutputName, request.getFormat());
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        activeIndex = i;
                        tasks.get(activeIndex).setStatus(TaskStatus.RUNNING);
                        return;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() != TaskStatus.CANCELED) {
                    int newProgress = Math.min(100, activeTask.getProgress() + 25);
                    activeTask.setProgress(newProgress);
                    if (newProgress == 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1; // Clear active index on completion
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

        private String normalizeOutputName(String desiredOutputName, Format format) {
            String normalizedBaseName = desiredOutputName
                    .toLowerCase(Locale.ROOT)
                    .replaceAll("[^a-z0-9._-]", "_");
            String extension = "." + format.name().toLowerCase(Locale.ROOT);
            String candidateName = normalizedBaseName + extension;
            String finalName = candidateName;

            if (outputNameCollisions.containsKey(candidateName)) {
                int count = outputNameCollisions.get(candidateName) + 1;
                outputNameCollisions.put(candidateName, count);
                finalName = normalizedBaseName + "_" + count + extension;
            } else {
                outputNameCollisions.put(candidateName, 1);
            }

            for (Task existingTask : tasks) {
                if (existingTask.getOutputName().equals(finalName)) {
                    throw new IllegalStateException("Cannot handle more than one collision for the same base name");
                }
            }

            return finalName;
        }
    }

    // Validates the URL based on given rules
    public static boolean isValidUrl(String url) {
        // Simple regex for checking URL validity: starts with http or https, followed by non-empty host
        return url.matches("(http|https)://[\\w.-]+(/[\\w.-]*)*");
    }

    // Runtime entry point
    public static void main(String[] args) {
        // This is the main entry point which does nothing but comply with protocol
    }
}