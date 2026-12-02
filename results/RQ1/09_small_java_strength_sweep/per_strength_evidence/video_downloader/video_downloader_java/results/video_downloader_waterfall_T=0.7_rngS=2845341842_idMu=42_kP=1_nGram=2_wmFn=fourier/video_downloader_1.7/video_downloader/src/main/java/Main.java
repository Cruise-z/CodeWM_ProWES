import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // Entry point, no IO or external services
    }

    public static boolean isValidUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        String[] parts = url.split("://");
        if (parts.length != 2) {
            return false;
        }
        String scheme = parts[0].toLowerCase(Locale.ROOT);
        String host = parts[1].split("/")[0];
        return (scheme.equals("http") || scheme.equals("https")) && !host.isEmpty();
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
            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(normalizedOutputName, request.getFormat());
            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getOutputName().equals(normalizedOutputName)) {
                    normalizedOutputName = addCollisionSuffix(normalizedOutputName);
                    task.setOutputName(normalizedOutputName);
                    break;
                }
            }
            tasks.add(task);
            return task;
        }

        public void tick() {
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
                        if (newProgress == 100) {
                            activeTask.setStatus(TaskStatus.COMPLETED);
                            activeIndex = -1;
                        }
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String addCollisionSuffix(String outputName) {
            String[] parts = outputName.split("\\.");
            String baseName = parts[0];
            String extension = parts.length > 1 ? parts[1] : "";
            return baseName + "_1" + (extension.isEmpty() ? "" : "." + extension);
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
            this.progress = progress;
        }

        public String getOutputName() {
            return outputName;
        }

        public void setOutputName(String outputName) {
            this.outputName = outputName;
        }
    }

    public enum Format {
        MP4,
        WEBM
    }

    public enum TaskStatus {
        PENDING,
        RUNNING,
        COMPLETED,
        CANCELED
    }

    private static String normalizeOutputName(String name, Format format) {
        if (name == null || name.isEmpty()) {
            return "default" + "." + format.name().toLowerCase(Locale.ROOT);
        }
        String normalizedName = name.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
        String[] parts = normalizedName.split("\\.");
        String baseName = parts[0];
        String extension = format.name().toLowerCase(Locale.ROOT);
        return baseName + "." + extension;
    }
}