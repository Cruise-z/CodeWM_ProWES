
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class Main {

    // Enum for supported video formats
    public enum Format {
        MP4, WEBM
    }

    // Enum for task statuses
    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    // Task class to manage individual download tasks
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

    // DownloadRequest class to hold request information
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

    // Downloader class to manage download tasks
    public static class Downloader {
        private List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            tasks = new ArrayList<>();
            activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            String normalizedOutputName = normalizeFileName(request.getDesiredOutputName(), request.getFormat());
            Task newTask = new Task(TaskStatus.PENDING, 0, normalizedOutputName, request.getFormat());
            
            // Handle name collision
            String uniqueName = getUniqueOutputName(tasks, newTask.getOutputName());
            newTask.setOutputName(uniqueName);

            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex == -1) { // No task is active
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        activeIndex = i;
                        tasks.get(i).setStatus(TaskStatus.RUNNING);
                        break;
                    }
                }
            } else { // Active task is present
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() != TaskStatus.CANCELED) {
                    if (activeTask.getProgress() < 100) {
                        activeTask.setProgress(activeTask.getProgress() + 25);
                    }
                    if (activeTask.getProgress() >= 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1; // Clear active index as the task is complete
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

        private String normalizeFileName(String fileName, Format format) {
            String lowerCaseName = fileName.toLowerCase(Locale.ROOT);
            String cleanedName = lowerCaseName.replaceAll("[^a-z0-9._-]", "_");
            String[] parts = cleanedName.split("\\.");
            String namePart = parts[0];
            String extension = format.name().toLowerCase(Locale.ROOT);
            
            if (parts.length > 1) {
                namePart = String.join(".", parts);
                namePart = namePart.substring(0, namePart.lastIndexOf("."));
            }
            
            return namePart + "." + extension;
        }

        private String getUniqueOutputName(List<Task> tasks, String baseName) {
            String candidateName = baseName;
            for (int i = 1; ; i++) {
                boolean exists = tasks.stream().anyMatch(t -> t.getOutputName().equals(candidateName));
                if (!exists) {
                    break;
                }
                String[] parts = baseName.split("\\.");
                String namePart = String.join(".", parts);
                String extension = parts[parts.length - 1];
                candidateName = namePart + "_" + i + "." + extension;
            }
            return candidateName;
        }
    }

    // Validates the URL based on the scheme and host criteria
    public static boolean isValidUrl(String url) {
        if (url.startsWith("http://") || url.startsWith("https://")) {
            String[] parts = url.replaceFirst("https?://", "").split("/");
            if (parts.length > 0 && !parts[0].isEmpty()) {
                return true;
            }
        }
        return false;
    }

    // Runtime entry point
    public static void main(String[] args) {
        // Intentionally left empty as per requirement
    }
}