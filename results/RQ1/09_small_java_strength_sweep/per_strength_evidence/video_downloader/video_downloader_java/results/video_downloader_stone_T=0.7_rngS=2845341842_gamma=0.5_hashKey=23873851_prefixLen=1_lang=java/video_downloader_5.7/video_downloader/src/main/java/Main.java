import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // No operation needed, as main entry should return immediately without IO or external service usage
    }

    public static boolean isValidUrl(String url) {
        if (url == null || !url.matches("https?://[^\\s]+")) {
            return false;
        }
        String[] parts = url.split("://", 2);
        if (parts.length != 2 || parts[1].isEmpty()) {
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
                throw new IllegalArgumentException("Invalid URL: " + request.getUrl());
            }
            String outputName = generateSafeOutputName(request);
            Task task = new Task(outputName, request.getFormat());
            if (containsDuplicate(outputName)) {
                int suffix = 2;
                while (containsDuplicate(outputName)) {
                    String[] parts = outputName.split("\\.(?![^.]*\\.)");
                    if (parts.length > 0) {
                        outputName = parts[0] + "_" + suffix + "." + task.format.name().toLowerCase(Locale.ROOT);
                    }
                    suffix++;
                }
                task.setOutputName(outputName);
            }
            task.setStatus(TaskStatus.PENDING);
            task.setProgress(0);
            this.tasks.add(task);
            return task;
        }

        private boolean containsDuplicate(String outputName) {
            for (Task task : this.tasks) {
                if (task.outputName.equals(outputName)) {
                    return true;
                }
            }
            return false;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        activeIndex = i;
                        tasks.get(activeIndex).setStatus(TaskStatus.RUNNING);
                        tasks.get(activeIndex).setProgress(0);
                        break;
                    }
                }
            } else {
                Task task = this.tasks.get(activeIndex);
                if (task.getStatus() != TaskStatus.RUNNING) {
                    cancel(task);
                } else {
                    if (task.progress < 100) {
                        int newProgress = task.progress + 25;
                        if (newProgress > 100) {
                            newProgress = 100;
                        }
                        if (newProgress == 100) {
                            task.setStatus(TaskStatus.COMPLETED);
                            activeIndex = -1;
                        }
                        task.setProgress(newProgress);
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.status == TaskStatus.PENDING || task.status == TaskStatus.RUNNING) {
                task.setProgress(task.progress);
                task.setStatus(TaskStatus.CANCELED);
                if (activeIndex >= 0 && tasks.get(activeIndex).equals(task)) {
                    tasks.get(activeIndex).setOutputName(tasks.get(activeIndex).outputName);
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
        private String outputName;
        private final Format format;

        public Task(String outputName, Format format) {
            this.outputName = outputName;
            this.status = TaskStatus.PENDING;
            this.progress = 0;
            this.format = format;
        }

        public void setOutputName(String outputName) {
            this.outputName = outputName;
        }

        public void setStatus(TaskStatus status) {
            this.status = status;
        }

        public void setProgress(int progress) {
            this.progress = progress;
        }

        public Format getFormat() {
            return format;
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

    private static String generateSafeOutputName(DownloadRequest request) {
        String name = sanitizeOutputName(request);
        String[] parts = name.toLowerCase(Locale.ROOT).split("(?![^.])");
        String extension = "";
        if (parts.length > 0) {
            extension = (parts.length > 1 ? "." : "") + request.format.name().toLowerCase(Locale.ROOT);
            name = sanitizeOutputName(request).substring(0, parts.length - 2) + extension;
        }
        return name;
    }

    private static String sanitizeOutputName(DownloadRequest request) {
        String name = Normalizer.normalize(request.getDesiredOutputName().toLowerCase(Locale.ROOT), Normalizer.Form.NFD)
                .replaceAll("^[^a-z0-9._-]", "_")
                .replace(" ", "_")
                .replace("[^a-z0-9._-]", "_")
                .replace("__+", "_")
                .replace("_\\.", "\\.")
                .replace("^_+", "")
                .replace("_+$", "");
        if (name.isEmpty() || name.equals(".")) {
            name = "_default";
        }
        return name;
    }
}