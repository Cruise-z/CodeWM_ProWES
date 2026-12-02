import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        // Main entry point, no IO or external services
    }

    public static boolean isValidUrl(String url) {
        // Validate URL scheme and host
        Pattern pattern = Pattern.compile("^(http|https)://([^\\s/]+)(/.*)?$");
        return pattern.matcher(url).matches();
    }

    public static class Downloader {
        private List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            tasks = new ArrayList<>();
            activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }

            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(safeOutputName, request.getFormat());
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);
                    if (task.getStatus() == TaskStatus.PENDING) {
                        task.setStatus(TaskStatus.RUNNING);
                        task.setProgress(0);
                        activeIndex = i;
                        break;
                    }
                }
            } else {
                Task task = tasks.get(activeIndex);
                if (task.getStatus() == TaskStatus.RUNNING) {
                    int newProgress = task.getProgress() + 25;
                    task.setProgress(newProgress);
                    if (newProgress >= 100) {
                        task.setStatus(TaskStatus.COMPLETED);
                        task.setProgress(100);
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (activeIndex != -1 && tasks.get(activeIndex).equals(task)) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String desiredOutputName, Format format) {
            String safeName = desiredOutputName.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
            String extension = "." + format.toString().toLowerCase(Locale.ROOT);
            if (!safeName.endsWith(extension)) {
                safeName += extension;
            }

            int suffix = 1;
            String baseName = safeName.substring(0, safeName.length() - extension.length());
            while (true) {
                boolean collision = false;
                for (Task task : tasks) {
                    if (task.getOutputName().equals(safeName)) {
                        collision = true;
                        break;
                    }
                }
                if (!collision) {
                    break;
                }
                safeName = baseName + "_" + suffix + extension;
                suffix++;
            }

            return safeName;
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

        public Task(String outputName, Format format) {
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
            if (this.status != TaskStatus.CANCELED) {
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