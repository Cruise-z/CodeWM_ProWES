import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Main {

    // Enum for supported video formats
    public enum Format {
        MP4, WEBM
    }

    // Enum for task status
    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    // Task class representing a download task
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

    // DownloadRequest class to hold download details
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

    // Downloader class to manage download tasks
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
            Task task = new Task(TaskStatus.PENDING, 0, normalizedOutputName, request.getFormat());
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex == -1 || tasks.get(activeIndex).getStatus() != TaskStatus.RUNNING) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        activeIndex = i;
                        tasks.get(activeIndex).setStatus(TaskStatus.RUNNING);
                        break;
                    }
                }
            }

            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() != TaskStatus.CANCELED) {
                Task currentTask = tasks.get(activeIndex);
                currentTask.setProgress(currentTask.getProgress() + 25);
                if (currentTask.getProgress() > 100) {
                    currentTask.setProgress(100);
                    currentTask.setStatus(TaskStatus.COMPLETED);
                    activeIndex = -1; // Clear active index after completion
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
            String baseName = desiredOutputName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            String extension = "." + format.name().toLowerCase(Locale.ROOT);
            String candidateName = baseName + extension;
            Map<String, Integer> nameCollisions = new HashMap<>();

            for (Task existingTask : tasks) {
                String existingName = existingTask.getOutputName();
                if (existingName.startsWith(baseName) && existingName.endsWith(extension)) {
                    nameCollisions.put(existingName, nameCollisions.getOrDefault(existingName, 0) + 1);
                }
            }

            if (nameCollisions.containsKey(candidateName)) {
                int collisionCount = nameCollisions.get(candidateName);
                candidateName = baseName + "_" + collisionCount + extension;
            }

            return candidateName;
        }
    }

    // Public method to check if the URL is valid
    public static boolean isValidUrl(String url) {
        return url.matches("(http|https)://[a-zA-Z0-9.-]+\\b(?:/[a-zA-Z0-9._-]*)*");
    }

    // Entry point of the application
    public static void main(String[] args) {
        // Main method intentionally left empty to fulfill the requirement of no IO or external services
    }
}