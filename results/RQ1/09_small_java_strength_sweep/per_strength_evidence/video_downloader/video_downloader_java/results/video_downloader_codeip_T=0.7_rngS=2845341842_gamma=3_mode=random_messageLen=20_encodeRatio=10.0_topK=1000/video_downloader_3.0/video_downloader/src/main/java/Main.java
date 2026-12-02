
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

    // Task class to represent individual download tasks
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
    }

    // DownloadRequest class to hold request data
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
                        tasks.get(activeIndex).status = TaskStatus.RUNNING;
                        return;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() != TaskStatus.CANCELED) {
                    if (activeTask.getProgress() < 100) {
                        activeTask.progress += 25;
                        if (activeTask.getProgress() > 100) {
                            activeTask.progress = 100;
                        }
                    }
                    if (activeTask.getProgress() == 100) {
                        activeTask.status = TaskStatus.COMPLETED;
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.status = TaskStatus.CANCELED;
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String desiredOutputName, Format format) {
            String baseName = desiredOutputName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            String extension = "." + format.name().toLowerCase(Locale.ROOT);
            String candidateName = baseName + extension;
            Map<String, Integer> nameCountMap = new HashMap<>();
            
            for (Task existingTask : tasks) {
                String existingName = existingTask.getOutputName();
                if (existingName.startsWith(baseName + extension)) {
                    nameCountMap.put(existingName, nameCountMap.getOrDefault(existingName, 0) + 1);
                }
            }

            if (nameCountMap.containsKey(candidateName)) {
                candidateName = baseName + "_" + nameCountMap.size() + extension;
            }

            return candidateName;
        }
    }

    // Main method to start the application
    public static void main(String[] args) {
        // Application entry point, does nothing but start normally and exit
    }

    // Utility method to validate URLs
    public static boolean isValidUrl(String url) {
        return (url.toLowerCase(Locale.ROOT).startsWith("http://") || url.toLowerCase(Locale.ROOT).startsWith("https://"))
                && url.contains("//")
                && url.substring(url.indexOf("//") + 2).contains(".");
    }
}