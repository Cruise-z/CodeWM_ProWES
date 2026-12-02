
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

                // Generate suffix for conflicting names
                int dotIndex = normalizedOutputName.lastIndexOf('.');
                if (dotIndex == -1) {
                    normalizedOutputName += "_" + i;
                } else {
                    String baseName = normalizedOutputName.substring(0, dotIndex);
                    String extension = normalizedOutputName.substring(dotIndex);
                    normalizedOutputName = baseName + "_" + i + extension;
                }
            }

            throw new IllegalStateException("Failed to generate unique output name.");
        }

        public void tick() {
            if (activeIndex == -1) {
                // Find and start the first PENDING task
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == Main.TaskStatus.PENDING) {
                        tasks.get(i).setStatus(Main.TaskStatus.RUNNING);
                        tasks.get(i).setProgress(0);
                        activeIndex = i;
                        return;
                    }
                }
            } else {
                // Progress the running task
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() != Main.TaskStatus.CANCELED) {
                    int newProgress = Math.min(100, activeTask.getProgress() + 25);
                    activeTask.setProgress(newProgress);

                    if (newProgress == 100) {
                        activeTask.setStatus(Main.TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == Main.TaskStatus.PENDING || task.getStatus() == Main.TaskStatus.RUNNING) {
                task.setStatus(Main.TaskStatus.CANCELED);
                // Freeze progress at the point of cancellation
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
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
    }

    public static enum Format {
        MP4, WEBM
    }

    public static enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    private static String normalizeOutputName(String desiredOutputName, String format) {
        String normalized = desiredOutputName.toLowerCase(Locale.ROOT);
        normalized = normalized.replaceAll("[^a-z0-9._-]", "_");

        // Replace extension with correct format
        int dotIndex = normalized.lastIndexOf('.');
        if (dotIndex == -1) {
            normalized += "." + format;
        } else {
            normalized = normalized.substring(0, dotIndex) + "." + format;
        }

        return normalized;
    }
}