
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class Main {

    // Enum for supported video formats
    public static enum Format {
        MP4, WEBM
    }

    // Enum for task statuses
    public static enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    // Immutable Download Request Data Holder
    public static class DownloadRequest {
        private final String url;
        private final Format format;
        private final String desiredOutputName;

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

    // Task Data Holder
    public static class Task {
        private TaskStatus status;
        private int progress;
        private String outputName;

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

    // Downloader Queue Management Class
    public static class Downloader {
        private List<Task> tasks;
        private Task activeTask;

        public Downloader() {
            tasks = new ArrayList<>();
        }

        public Task enqueue(DownloadRequest request) {
            String safeFileName = safeNormalizeFileName(request.getFormat().toString().toLowerCase(),
                                                      request.getDesiredOutputName());
            Task newTask = new Task(TaskStatus.PENDING, 0, safeFileName);
            
            // Handle naming collision
            if (isFileNameCollision(newTask.getOutputName())) {
                newTask.setOutputName(resolveNamingCollision(newTask.getOutputName()));
            }

            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeTask == null && hasPendingTasks()) {
                activeTask = findNextPendingTask();
                activeTask.setStatus(TaskStatus.RUNNING);
                activeTask.setProgress(0);
                return;
            }

            if (activeTask != null && activeTask.getStatus() != TaskStatus.CANCELED) {
                incrementTaskProgress(activeTask);
                return;
            }

            // Handle next pending task after cancel
            if (activeTask != null && activeTask.getStatus() == TaskStatus.CANCELED) {
                activeTask = findNextPendingTask();
                if (activeTask != null) {
                    activeTask.setStatus(TaskStatus.RUNNING);
                    activeTask.setProgress(0);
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

        // Helper Methods

        private Task findNextPendingTask() {
            for (Task task : tasks) {
                if (task.getStatus() == TaskStatus.PENDING) {
                    return task;
                }
            }
            return null;
        }

        private void incrementTaskProgress(Task task) {
            if (task.getProgress() < 100) {
                task.setProgress(task.getProgress() + 25);
                if (task.getProgress() >= 100) {
                    task.setProgress(100);
                    task.setStatus(TaskStatus.COMPLETED);
                    activeTask = null; // Clear active task after completion
                }
            }
        }

        private String safeNormalizeFileName(String format, String fileName) {
            String cleanedFileName = fileName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            cleanedFileName = cleanedFileName.split("\\.")[0].concat(".").concat(format);
            return cleanedFileName;
        }

        private boolean isFileNameCollision(String fileName) {
            for (Task task : tasks) {
                if (task.getOutputName().equalsIgnoreCase(fileName)) {
                    return true;
                }
            }
            return false;
        }

        private String resolveNamingCollision(String fileName) {
            String baseFileName = fileName.substring(0, fileName.lastIndexOf(".")).replaceAll("_1$", "");
            String ext = fileName.substring(fileName.lastIndexOf("."));
            String candidateFileName = baseFileName + "_1" + ext;
            if (isFileNameCollision(candidateFileName)) {
                return resolveNamingCollision(candidateFileName);
            }
            return candidateFileName;
        }

        private boolean hasPendingTasks() {
            for (Task task : tasks) {
                if (task.getStatus() == TaskStatus.PENDING) {
                    return true;
                }
            }
            return false;
        }
    }

    // Validates URL for being http or https with non-empty host.
    public static boolean isValidUrl(String url) {
        return (url.toLowerCase().startsWith("http://") || url.toLowerCase().startsWith("https://"))
                && extractHost(url.trim()).length() > 0;
    }

    // Helper function to extract host from the url for validity check.
    private static String extractHost(String url) {
        try {
            if (url.contains("//")) {
                return url.split("//")[1].split("/")[0].split(":")[0].split("\\?")[0].split("#")[0].split("@")[0];
            }
        } catch (Exception ignore) {
        }
        return "";
    }

    // Runtime Entry Point Method
    public static void main(String[] args) {
        // This is the main entry point which currently does nothing but can be extended for future requirements.
        // It is intended not to perform I/O operations, leave persistent global state, or depend on external services.
    }
}