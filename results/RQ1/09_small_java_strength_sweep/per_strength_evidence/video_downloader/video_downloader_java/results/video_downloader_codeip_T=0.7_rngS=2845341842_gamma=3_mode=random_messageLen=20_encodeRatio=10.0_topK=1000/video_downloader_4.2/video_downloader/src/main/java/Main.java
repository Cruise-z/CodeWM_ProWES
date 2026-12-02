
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

    // Task representing a download job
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

    // Downloader managing and advancing download tasks
    public static class Downloader {
        private List<Task> tasks;
        private HashMap<String, Integer> outputNameCollisions;
        private Task activeTask;

        public Downloader() {
            tasks = new ArrayList<>();
            outputNameCollisions = new HashMap<>();
        }

        public Task enqueue(DownloadRequest request) {
            String normalizedOutputName = safeNormalizeFileName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(TaskStatus.PENDING, 0, normalizedOutputName);
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeTask != null && activeTask.getStatus() != TaskStatus.CANCELED) {
                advanceProgress();
                return;
            }

            for (Task task : tasks) {
                if (task.getStatus() == TaskStatus.PENDING) {
                    task.setStatus(TaskStatus.RUNNING);
                    task.setProgress(0);
                    activeTask = task;
                    break;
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

        private void advanceProgress() {
            if (activeTask == null) {
                return;
            }

            if (activeTask.getProgress() < 100) {
                activeTask.setProgress(activeTask.getProgress() + 25);
                if (activeTask.getProgress() >= 100) {
                    activeTask.setStatus(TaskStatus.COMPLETED);
                    activeTask.setProgress(100);
                    activeTask = null;
                }
            }
        }

        private String safeNormalizeFileName(String name, Format format) {
            String lowerCaseName = name.toLowerCase(Locale.ROOT)
                                        .replaceAll("[^a-z0-9._-]", "_") + "." + format.name().toLowerCase(Locale.ROOT);
            
            String baseName = lowerCaseName.substring(0, lowerCaseName.lastIndexOf("."));
            String ext = lowerCaseName.substring(lowerCaseName.lastIndexOf("."));
            
            String candidateName = baseName + ext;
            Integer collisionCount = outputNameCollisions.getOrDefault(candidateName, 0);

            if (collisionCount > 0) {
                candidateName = baseName + "_" + collisionCount.toString() + ext;
            }

            outputNameCollisions.put(lowerCaseName, collisionCount + 1);
            
            return candidateName;
        }
    }

    // Validates URL for HTTP or HTTPS protocols with a non-empty host
    public static boolean isValidUrl(String url) {
        return (url.startsWith("http://") || url.startsWith("https://"))
                && url.indexOf('/', "http://".length()) > -1
                && url.lastIndexOf('@') == -1
                && url.lastIndexOf('?') == -1
                && url.lastIndexOf('#') == -1
                && url.lastIndexOf(';') == -1
                && url.lastIndexOf(',') == -1
                && url.lastIndexOf('*') == -1
                && url.lastIndexOf('+') == -1
                && url.lastIndexOf('$') == -1
                && url.lastIndexOf('/') > ("http://".length());
    }

    // Runtime entry point
    public static void main(String[] args) {
        // This is the main entry point which does nothing but start normally
    }
}