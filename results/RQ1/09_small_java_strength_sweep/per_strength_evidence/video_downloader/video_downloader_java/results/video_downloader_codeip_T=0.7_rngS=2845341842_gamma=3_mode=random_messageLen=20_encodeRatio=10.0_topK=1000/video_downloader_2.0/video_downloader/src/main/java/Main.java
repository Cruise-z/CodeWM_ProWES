import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This is the main entry point, which does nothing but start and exit normally.
    }

    public static boolean isValidUrl(String url) {
        // Validates URL scheme to be http or https and host to be non-empty.
        if (url == null) {
            return false;
        }
        url = url.toLowerCase(Locale.ROOT);
        return (url.startsWith("http://") || url.startsWith("https://")) && url.contains("//");
    }

    public static class Downloader {

        private List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            // Constructs a fresh in-memory downloader queue with no tasks and no shared global state.
            tasks = new ArrayList<>();
            activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            // Validates URL, creates a PENDING task with safe, normalized output name.
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }
            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(normalizedOutputName, request.getFormat());
            tasks.add(task);
            return task;
        }

        public void tick() {
            // Advances the queue deterministically.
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
                    if (newProgress == 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            // Cancels a PENDING or RUNNING task.
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String name, Format format) {
            // Normalizes output name to be safe, handles collisions.
            String normalized = name.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT) + "." + format.name().toLowerCase(Locale.ROOT);
            int counter = 1;
            String baseName = normalized.substring(0, normalized.lastIndexOf('.'));
            String ext = normalized.substring(normalized.lastIndexOf('.'));
            String candidate = normalized;
            while (true) {
                boolean duplicate = tasks.stream().anyMatch(t -> t.getOutputName().equals(candidate));
                if (!duplicate) {
                    break;
                }
                candidate = baseName + "_" + counter + ext;
                counter++;
            }
            return candidate;
        }
    }

    public static class DownloadRequest {

        private final String url;
        private final Format format;
        private final String desiredOutputName;

        public DownloadRequest(String url, Format format, String desiredOutputName) {
            // Immutable request data holder.
            this.url = url;
            this.format = format;
            this.desiredOutputName = desiredOutputName;
        }

        public String getUrl() {
            // Returns the URL.
            return url;
        }

        public Format getFormat() {
            // Returns the format.
            return format;
        }

        public String getDesiredOutputName() {
            // Returns the desired output name.
            return desiredOutputName;
        }
    }

    public static class Task {

        private TaskStatus status;
        private int progress;
        private final String outputName;
        private final Format format;

        public Task(String outputName, Format format) {
            // Task constructor initializes the task in PENDING state.
            this.status = TaskStatus.PENDING;
            this.progress = 0;
            this.outputName = outputName;
            this.format = format;
        }

        public TaskStatus getStatus() {
            // Returns the task status.
            return status;
        }

        public int getProgress() {
            // Returns the task progress.
            return progress;
        }

        public String getOutputName() {
            // Returns the task output name.
            return outputName;
        }

        public void setStatus(TaskStatus status) {
            // Sets the task status.
            this.status = status;
        }

        public void setProgress(int progress) {
            // Sets the task progress.
            this.progress = progress;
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