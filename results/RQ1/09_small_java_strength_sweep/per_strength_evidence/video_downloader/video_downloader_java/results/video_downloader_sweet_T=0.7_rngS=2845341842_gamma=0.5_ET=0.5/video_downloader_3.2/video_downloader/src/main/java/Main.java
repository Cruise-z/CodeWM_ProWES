
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This method intentionally left blank to comply with the requirement of returning normally without IO or external services.
    }

    public static boolean isValidUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        String[] schemes = {"http://", "https://"};
        for (String scheme : schemes) {
            if (url.startsWith(scheme)) {
                String remaining = url.substring(scheme.length());
                if (!remaining.isEmpty() && remaining.contains("/")) {
                    String host = remaining.substring(0, remaining.indexOf("/"));
                    return !host.isEmpty();
                } else if (!remaining.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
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
            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat().name().toLowerCase(Locale.ROOT));
            Task task = new Task(normalizedOutputName, request.getFormat());
            for (Task t : tasks) {
                if (t.getOutputName().equals(normalizedOutputName)) {
                    normalizedOutputName = incrementFileNameSuffix(normalizedOutputName);
                    task.setOutputName(normalizedOutputName);
                    break;
                }
            }
            task.setOutputName(normalizedOutputName);
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
                Task task = tasks.get(activeIndex);
                if (task.getProgress() < 100) {
                    task.setProgress(task.getProgress() + 25);
                }
                if (task.getProgress() == 100) {
                    task.setStatus(TaskStatus.COMPLETED);
                    activeIndex = -1;
                }
            } else {
                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);
                    if (task.getStatus() == TaskStatus.PENDING) {
                        task.setStatus(TaskStatus.RUNNING);
                        task.setProgress(0);
                        activeIndex = i;
                        break;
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

        private String incrementFileNameSuffix(String originalName) {
            if (originalName.endsWith(".mp4") || originalName.endsWith(".webm")) {
                return originalName.replaceFirst("(\\.[^.]+)$", "_1$1");
            }
            return originalName + "_1";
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
        private String outputName;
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

        public void setStatus(TaskStatus status) {
            this.status = status;
        }

        public void setProgress(int progress) {
            this.progress = progress;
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

    private static String normalizeOutputName(String desiredName, String formatExtension) {
        if (desiredName == null || desiredName.isEmpty()) {
            return "output." + formatExtension;
        }
        String safeName = desiredName.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
        if (!safeName.endsWith("." + formatExtension)) {
            safeName += "." + formatExtension;
        }
        return safeName;
    }
}