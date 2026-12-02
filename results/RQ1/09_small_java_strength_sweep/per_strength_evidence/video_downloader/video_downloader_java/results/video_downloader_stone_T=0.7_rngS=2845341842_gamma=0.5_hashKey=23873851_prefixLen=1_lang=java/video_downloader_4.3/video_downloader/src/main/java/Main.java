import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // No operation needed, as per API Contract A01
    }

    public static boolean isValidUrl(String url) {
        // URL validation logic, as per API Contract A10
        if (url == null || !url.matches("https?://[^/]+(/.*)?")) {
            return false;
        }
        return true;
    }

    public static class Downloader {

        private final List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            this.tasks = new ArrayList<>();
            this.activeIndex = -1; // No active task initially
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL: " + request.getUrl());
            }
            String outputName = generateSafeOutputName(request);
            Task task = new Task(outputName, request.getFormat());
            tasks.add(task);
            return task;
        }

        private String generateSafeOutputName(DownloadRequest request) {
            String desiredOutputName = request.getDesiredOutputName();
            String format = request.getFormat().toString().toLowerCase(Locale.ROOT);

            String safeName = sanitizeFileName(desiredOutputName);
            String extension = "." + format;
            String candidateName = safeName + extension;

            int suffix = 0;
            while (isNameTaken(candidateName)) {
                candidateName = safeName + "_" + (++suffix) + extension;
            }

            return candidateName;
        }

        private String sanitizeFileName(String input) {
            String nfd = Normalizer.normalize(input, Normalizer.Form.NFD);
            return nfd.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
        }

        private boolean isNameTaken(String outputName) {
            for (Task task : tasks) {
                if (task.outputName.equals(outputName)) {
                    return true;
                }
            }
            return false;
        }

        public void tick() {
            if (activeIndex == -1) {
                // Find and set a pending task to running
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).status == Task.TaskStatus.PENDING) {
                        activeIndex = i;
                        tasks.get(activeIndex).status = Task.TaskStatus.RUNNING;
                        tasks.get(activeIndex).progress = 0;
                        return;
                    }
                }
            } else {
                Task task = tasks.get(activeIndex);
                if (task.status == Task.TaskStatus.RUNNING) {
                    task.progress += 25;
                    if (task.progress >= 100) {
                        task.progress = 100;
                        task.status = Task.TaskStatus.COMPLETED;
                        activeIndex = -1; // No active task anymore
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.status == Task.TaskStatus.PENDING || task.status == Task.TaskStatus.RUNNING) {
                task.status = Task.TaskStatus.CANCELED;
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

        public Task(String outputName, Format format) {
            this.outputName = outputName;
            this.format = format;
            this.status = TaskStatus.PENDING;
            this.progress = 0;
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