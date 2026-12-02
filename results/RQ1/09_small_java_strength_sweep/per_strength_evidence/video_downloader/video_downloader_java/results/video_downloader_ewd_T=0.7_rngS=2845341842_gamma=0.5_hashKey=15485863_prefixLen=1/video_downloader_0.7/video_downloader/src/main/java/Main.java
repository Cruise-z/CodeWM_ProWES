import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        // Main entry point, starts and returns normally without IO or external services.
    }

    public static boolean isValidUrl(String url) {
        // Validates URL scheme is 'http' or 'https' and the host is non-empty.
        Pattern urlPattern = Pattern.compile("^(http|https):\\/\\/(?!$)[^\\s]+");
        return urlPattern.matcher(url).matches();
    }

    public static class Downloader {

        private List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            // Constructs a fresh in-memory downloader queue with no tasks and no shared global state.
            this.tasks = new ArrayList<>();
            this.activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            // Validates URL, creates a PENDING task with a safe, normalized output name.
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }

            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());

            // Handle name collisions
            int suffix = 0;
            String baseName = normalizedOutputName;
            while (taskExistsWithOutputName(normalizedOutputName)) {
                suffix++;
                normalizedOutputName = baseName.substring(0, baseName.lastIndexOf('.')) + "_" + suffix + baseName.substring(baseName.lastIndexOf('.'));
            }

            Task task = new Task(normalizedOutputName, request.getFormat());
            tasks.add(task);
            return task;
        }

        private boolean taskExistsWithOutputName(String outputName) {
            for (Task task : tasks) {
                if (task.getOutputName().equals(outputName)) {
                    return true;
                }
            }
            return false;
        }

        private String normalizeOutputName(String desiredName, Format format) {
            // Normalizes the output name by making it lowercase, replacing unsafe characters, and forcing the extension.
            String safeName = desiredName.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
            return safeName + "." + format.toString().toLowerCase(Locale.ROOT);
        }

        public void tick() {
            // Advances the queue deterministically.
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).setStatus(TaskStatus.RUNNING);
                        tasks.get(i).setProgress(0);
                        activeIndex = i;
                        break;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    int newProgress = activeTask.getProgress() + 25;
                    if (newProgress <= 100) {
                        activeTask.setProgress(newProgress);
                    }
                    if (activeTask.getProgress() == 100) {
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
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }
    }

    public static class DownloadRequest {

        private String url;
        private Format format;
        private String desiredOutputName;

        public DownloadRequest(String url, Format format, String desiredOutputName) {
            // Immutable request data holder.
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
        private String outputName;
        private Format format;

        public Task(String outputName, Format format) {
            // Initializes a task with a safe, normalized output name and PENDING status.
            this.status = TaskStatus.PENDING;
            this.progress = 0;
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
            if (status != TaskStatus.CANCELED) {
                this.progress = progress;
            }
        }

        public String getOutputName() {
            return outputName;
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}