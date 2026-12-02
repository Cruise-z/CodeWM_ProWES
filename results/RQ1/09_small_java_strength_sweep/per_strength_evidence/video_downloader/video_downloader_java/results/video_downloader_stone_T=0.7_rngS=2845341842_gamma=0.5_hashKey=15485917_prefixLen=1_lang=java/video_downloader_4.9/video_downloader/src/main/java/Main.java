import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // No-op: starts and returns without IO or external dependencies
    }

    public static boolean isValidUrl(String url) {
        if (url == null || !url.matches("^(http|https)://([^\\s:/]+).*")) {
            return false;
        }
        return true;
    }

    public static class Downloader {
        private final List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            this.tasks = new ArrayList<>();
            this.activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }

            String safeOutputName = generateSafeOutputName(request);

            Task task = new Task(safeOutputName, request.getFormat());
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
                int progress = tasks.get(activeIndex).getProgress();
                if (progress < 100) {
                    if (progress == 0) {
                        tasks.get(activeIndex).setStatus(TaskStatus.RUNNING);
                    }
                    tasks.get(activeIndex).setProgress(Math.min(progress + 25, 100));
                    if (tasks.get(activeIndex).getProgress() == 100) {
                        tasks.get(activeIndex).setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
                return;
            }

            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                    activeIndex = i;
                    tasks.get(activeIndex).setStatus(TaskStatus.RUNNING);
                    return;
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

        private String generateSafeOutputName(DownloadRequest request) {
            String baseName = request.getDesiredOutputName().replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            String extension = request.getFormat().toString().toLowerCase(Locale.ROOT);

            String safeName = baseName + "." + extension;
            int suffix = 0;

            while (true) {
                boolean collision = tasks.stream()
                        .anyMatch(t -> t.getOutputName().equalsIgnoreCase(safeName));
                if (!collision) {
                    return safeName;
                }
                safeName = baseName + "_" + (++suffix) + "." + extension;
            }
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

        public Task(String outputName, Format format) {
            this.status = TaskStatus.PENDING;
            this.progress = 0;
            this.outputName = outputName;
            this.format = format;
        }

        public void setStatus(TaskStatus status) {
            this.status = status;
        }

        public void setProgress(int progress) {
            this.progress = progress;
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
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}