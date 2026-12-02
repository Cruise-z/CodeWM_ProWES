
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

                // Generate a new name with suffix in case of conflict
                int dotIndex = normalizedOutputName.lastIndexOf('.');
                String baseName = normalizedOutputName.substring(0, dotIndex);
                String extension = normalizedOutputName.substring(dotIndex);
                normalizedOutputName = baseName + "_" + i + extension;
            }

            // Unreachable due to Integer.MAX_VALUE check; prevents compiler error
            throw new IllegalStateException("Unable to resolve task output name collision.");
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() != Main.TaskStatus.CANCELED) {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getProgress() < 100) {
                    activeTask.setProgress(activeTask.getProgress() + 25);
                    if (activeTask.getProgress() == 100) {
                        activeTask.setStatus(Main.TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
                return;
            }

            for (int i = 0; i < tasks.size(); i++) {
                Task task = tasks.get(i);
                if (task.getStatus() == Main.TaskStatus.PENDING) {
                    task.setStatus(Main.TaskStatus.RUNNING);
                    task.setProgress(0);
                    activeIndex = i;
                    return;
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == Main.TaskStatus.PENDING || task.getStatus() == Main.TaskStatus.RUNNING) {
                task.setStatus(Main.TaskStatus.CANCELED);
                // If the canceled task was active, reset the active index
                if (activeIndex != -1 && tasks.get(activeIndex).equals(task)) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String desiredOutputName, String format) {
            String normalized = desiredOutputName.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
            int dotIndex = normalized.lastIndexOf('.');
            String baseName;
            if (dotIndex == -1) {
                baseName = normalized;
            } else {
                baseName = normalized.substring(0, dotIndex);
            }
            return baseName + "." + format;
        }
    }

    public static class DownloadRequest {

        private String url;
        private Format format;
        private String desiredOutputName;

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
        MP4, WEBM
    }

    public static enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}