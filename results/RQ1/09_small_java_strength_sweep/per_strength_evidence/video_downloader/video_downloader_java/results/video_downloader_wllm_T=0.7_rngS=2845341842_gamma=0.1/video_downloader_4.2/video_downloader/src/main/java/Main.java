
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This entry point does nothing as per the requirements
    }

    public static boolean isValidUrl(String url) {
        return url.matches("^(http|https)://[a-zA-Z0-9.-]+(?:\\/[a-zA-Z0-9._%+-]*)*$");
    }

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

            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat().toString().toLowerCase(Locale.ROOT));

            for (int i = 1; i < Integer.MAX_VALUE; i++) {
                boolean conflict = false;
                for (Task task : tasks) {
                    if (task.getOutputName().equals(normalizedOutputName)) {
                        conflict = true;
                        break;
                    }
                }

                if (!conflict) {
                    Task newTask = new Task(Main.TaskStatus.PENDING, 0, normalizedOutputName, request.getFormat());
                    tasks.add(newTask);
                    return newTask;
                }

                // Generate a new name with suffix _i
                String[] parts = normalizedOutputName.split("\\.(?=[^\\.]+$)");
                if (parts.length == 2) {
                    String baseName = parts[0];
                    String extension = parts[1];
                    normalizedOutputName = baseName + "_" + i + "." + extension;
                } else {
                    normalizedOutputName = normalizedOutputName + "_" + i;
                }
            }

            throw new RuntimeException("Failed to generate a unique output name.");
        }

        public void tick() {
            if (activeIndex == -1 || tasks.get(activeIndex).getStatus() != Main.TaskStatus.RUNNING) {
                // Find the first PENDING task and transition it to RUNNING
                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);
                    if (task.getStatus() == Main.TaskStatus.PENDING) {
                        task.setStatus(Main.TaskStatus.RUNNING);
                        task.setProgress(0);
                        activeIndex = i;
                        return; // Consume one tick
                    }
                }
            } else {
                // Progress the running task
                Task runningTask = tasks.get(activeIndex);
                int progress = runningTask.getProgress();
                if (progress == 100) {
                    // Running task is complete
                    runningTask.setStatus(Main.TaskStatus.COMPLETED);
                    activeIndex = -1;
                } else {
                    // Increase the progress by 25%
                    runningTask.setProgress(Math.min(progress + 25, 100));
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == Main.TaskStatus.PENDING || task.getStatus() == Main.TaskStatus.RUNNING) {
                task.setStatus(Main.TaskStatus.CANCELED);
                // Progress is frozen
                if (activeIndex >= 0 && tasks.get(activeIndex) == task) {
                    activeIndex = -1; // Clear the active index since this task was running
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String desiredName, String format) {
            String normalized = desiredName.toLowerCase(Locale.ROOT);
            normalized = normalized.replaceAll("[^a-z0-9._-]", "_");
            if (!normalized.endsWith("." + format)) {
                // Replace extension with desired format
                int lastDotIndex = normalized.lastIndexOf('.');
                if (lastDotIndex != -1) {
                    normalized = normalized.substring(0, lastDotIndex);
                }
                normalized += "." + format;
            }
            return normalized;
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

        public Task(TaskStatus status, int progress, String outputName, Format format) {
            this.status = status;
            this.progress = progress;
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

        public Format getFormat() {
            return format;
        }
    }

    public static enum Format {
        MP4,
        WEBM
    }

    public static enum TaskStatus {
        PENDING,
        RUNNING,
        COMPLETED,
        CANCELED
    }
}