import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // Main entry point that does nothing but return normally
    }

    public static boolean isValidUrl(String url) {
        // Validate URL to ensure it starts with http or https and has a non-empty host
        if (url == null || url.isEmpty()) {
            return false;
        }
        String lowerCaseUrl = url.toLowerCase(Locale.ROOT);
        if (!lowerCaseUrl.startsWith("http://") && !lowerCaseUrl.startsWith("https://")) {
            return false;
        }
        String hostPart = lowerCaseUrl.substring(7); // Remove "http://" or "https://"
        int pathStart = hostPart.indexOf('/');
        String host = (pathStart != -1) ? hostPart.substring(0, pathStart) : hostPart;
        return !host.isEmpty();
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
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        activeIndex = i;
                        tasks.get(activeIndex).start();
                        break;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    activeTask.tick();
                    if (activeTask.getProgress() == 100) {
                        activeTask.complete();
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.cancel();
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                    activeIndex = -1; // Clear the active index if the active task was canceled
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String desiredName, Format format) {
            String baseName = desiredName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            String extension = "." + format.name().toLowerCase(Locale.ROOT);
            String safeName = baseName + extension;
            int suffix = 1;
            while (true) {
                boolean collision = tasks.stream()
                        .anyMatch(task -> task.getOutputName().equals(safeName));
                if (!collision) {
                    return safeName;
                }
                safeName = baseName + "_" + suffix + extension;
                suffix++;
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

        public TaskStatus getStatus() {
            return status;
        }

        public int getProgress() {
            return progress;
        }

        public String getOutputName() {
            return outputName;
        }

        public void start() {
            if (status == TaskStatus.PENDING) {
                status = TaskStatus.RUNNING;
            }
        }

        public void tick() {
            if (status == TaskStatus.RUNNING) {
                if (progress < 100) {
                    progress += 25;
                }
            }
        }

        public void complete() {
            if (status == TaskStatus.RUNNING) {
                status = TaskStatus.COMPLETED;
                progress = 100;
            }
        }

        public void cancel() {
            if (status == TaskStatus.PENDING || status == TaskStatus.RUNNING) {
                status = TaskStatus.CANCELED;
            }
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}