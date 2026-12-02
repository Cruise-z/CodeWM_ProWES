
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

        public Task(Format format, String outputName) {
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
            if (status != TaskStatus.CANCELED) {
                this.progress = progress;
            }
        }
    }

    // DownloadRequest class to hold download details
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
            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(request.getFormat(), safeOutputName);
            tasks.add(task);
            return task;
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
                    activeTask.setProgress(activeTask.getProgress() + 25);
                    if (activeTask.getProgress() >= 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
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
            String base = desiredOutputName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            String extension = "." + format.name().toLowerCase(Locale.ROOT);
            String candidateName = base + extension;
            Map<String, Integer> nameCountMap = new HashMap<>();
            
            for (Task existingTask : tasks) {
                String existingName = existingTask.getOutputName();
                if (existingName.equals(candidateName)) {
                    Integer count = nameCountMap.getOrDefault(existingName, 0) + 1;
                    nameCountMap.put(existingName, count);
                    candidateName = base + "_" + count + extension;
                }
            }
            return candidateName;
        }
    }

    // Method to check if the URL is valid
    public static boolean isValidUrl(String url) {
        if (url == null) {
            return false;
        }
        url = url.toLowerCase(Locale.ROOT);
        return (url.startsWith("http://") || url.startsWith("https://")) && url.contains("//") && url.lastIndexOf('/') > url.indexOf("//");
    }

    // Main entry point
    public static void main(String[] args) {
        // Intentionally left blank as per protocol
    }
}