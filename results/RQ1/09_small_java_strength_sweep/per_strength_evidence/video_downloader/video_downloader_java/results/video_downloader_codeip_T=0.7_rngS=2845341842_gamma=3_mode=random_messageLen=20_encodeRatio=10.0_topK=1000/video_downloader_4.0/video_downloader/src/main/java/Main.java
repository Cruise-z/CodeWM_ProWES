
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
            String newName = String.join(".", parts, "");
            if (!newName.isEmpty()) {
                newName += "." + format.name().toLowerCase(Locale.ROOT);
            }
            return newName;
        }

        private String getUniqueOutputName(List<Task> tasks, String desiredOutputName) {
            String candidateName = desiredOutputName;
            String[] parts = desiredOutputName.split("(?=\\.)"); // split at the last period, keep the period in the split part
            String prefix = parts[0];
            String suffix = "";
            if (parts.length > 1) {
                suffix = parts[1];
            }
            int counter = 1;

            for (; existsMatchingFileName(candidateName, tasks);) {
                candidateName = String.format("%s_%d%s", prefix, counter, suffix);
                counter++;
            }

            return candidateName;
        }

        private boolean existsMatchingFileName(String fileName, List<Task> tasks) {
            for (Task task : tasks) {
                if (task.getOutputName().equalsIgnoreCase(fileName)) {
                    return true;
                }
            }
            return false;
        }
    }

    // Public static method to check if the URL is valid
    public static boolean isValidUrl(String url) {
        return (url.startsWith("http://") || url.startsWith("https://")) && hasHostPart(url);
    }

    private static boolean hasHostPart(String url) {
        try {
            String[] parts = url.split("//")[1].split("/");
            String hostPart = parts[0].split(":")[0]; // Handle cases where the host might include a port number (host:port)
            return !hostPart.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    // Runtime entry point
    public static void main(String[] args) {
        // This method serves to demonstrate that the main can start normally but does nothing else in terms of IO
    }
}