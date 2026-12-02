import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This method is the entry point of the program and must return normally without IO or external dependencies.
    }

    public static boolean isValidUrl(String url) {
        // Returns true only if scheme is 'http' or 'https' and the host is nonempty; the path is optional.
        if (url == null || url.isEmpty()) {
            return false;
        }
        String[] parts = url.split("://");
        if (parts.length != 2) {
            return false;
        }
        String scheme = parts[0];
        String rest = parts[1];
        return (scheme.equals("http") || scheme.equals("https")) && !rest.isEmpty();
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
            // Validates URL via A10; if invalid, throws IllegalArgumentException.
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }

            // Create a PENDING task with safe, normalized output name.
            String outputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task newTask = new Task(TaskStatus.PENDING, 0, outputName, request.getFormat());

            // Handle output name collisions.
            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getOutputName().equals(outputName)) {
                    String[] parts = outputName.split("\\.");
                    String baseName = parts[0];
                    String extension = parts[1];
                    outputName = baseName + "_1." + extension;
                }
            }

            newTask.setOutputName(outputName);
            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            // Advances the queue deterministically.
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).setStatus(TaskStatus.RUNNING);
                        tasks.get(i).setProgress(0);
                        activeIndex = i;
                        return;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    int progress = activeTask.getProgress();
                    if (progress < 100) {
                        activeTask.setProgress(progress + 25);
                    }
                    if (activeTask.getProgress() == 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            // If task status is PENDING or RUNNING, sets status to CANCELED and freezes progress.
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                return true;
            }
            return false;
        }

        private void appendCollisionSuffix(String[] parts) {
            String baseName = parts[0];
            String extension = parts[1];
            baseName += "_1";
            parts[0] = baseName;
            parts[1] = extension;
        }
    }

    public static class DownloadRequest {
        private final String url;
        private final Format format;
        private final String desiredOutputName;

        public DownloadRequest(String url, Format format, String desiredOutputName) {
            // Immutable request data holder for enqueue.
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
        private final Format format;

        public Task(TaskStatus status, int progress, String outputName, Format format) {
            this.status = status;
            this.progress = progress;
            this.outputName = outputName;
            this.format = format;
        }

        public TaskStatus getStatus() {
            // Returns current status.
            return status;
        }

        public void setStatus(TaskStatus status) {
            // Sets the task status.
            this.status = status;
        }

        public int getProgress() {
            // Returns progress percentage.
            return progress;
        }

        public void setProgress(int progress) {
            // Sets the task progress.
            this.progress = progress;
        }

        public String getOutputName() {
            // Returns the safe, normalized output filename.
            return outputName;
        }

        public void setOutputName(String outputName) {
            // Sets the task output name.
            this.outputName = outputName;
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    private static String normalizeOutputName(String desiredOutputName, Format format) {
        // Safe output naming normalization and collision handling.
        String name = desiredOutputName.toLowerCase(Locale.ROOT);
        name = name.replaceAll("[^a-z0-9._-]", "_");
        String[] parts = name.split("\\.");
        if (parts.length > 1) {
            parts[0] = parts[0].replaceAll("[^a-z0-9._-]", "_");
            parts[1] = format.name().toLowerCase(Locale.ROOT);
        } else {
            parts = new String[]{parts[0], format.name().toLowerCase(Locale.ROOT)};
        }
        return String.join(".", parts);
    }
}