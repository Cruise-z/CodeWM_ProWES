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

        private String sanitizeFileName(String fileName) {
            String sanitized = fileName.toLowerCase(Locale.ROOT);
            sanitized = Normalizer.normalize(sanitized, Normalizer.Form.NFD)
                                  .replaceAll("[^a-z0-9._-]", "_")
                                  .replace(" ", "_");
            return sanitized;
        }

        private boolean isNameTaken(String outputName) {
            for (Task task : tasks) {
                if (task.getOutputName().equals(outputName)) {
                    return true;
                }
            }
            return false;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == Task.TaskStatus.RUNNING) {
                int currentProgress = tasks.get(activeIndex).getProgress();
                if (currentProgress < 100) {
                    tasks.get(activeIndex).setProgress(currentProgress + 25);
                }
                if (tasks.get(activeIndex).getProgress() == 100) {
                    tasks.get(activeIndex).setStatus(Task.TaskStatus.COMPLETED);
                    activeIndex = -1; // No more active task
                }
            } else {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == Task.TaskStatus.PENDING) {
                        activeIndex = i;
                        tasks.get(activeIndex).setStatus(Task.TaskStatus.RUNNING);
                        tasks.get(activeIndex).setProgress(0);
                        break;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == Task.TaskStatus.PENDING || task.getStatus() == Task.TaskStatus.RUNNING) {
                task.setStatus(Task.TaskStatus.CANCELED);
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                    activeIndex = -1; // No more active task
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
        private final String outputName;
        private final Format format;
        private TaskStatus status;
        private int progress;

        public Task(String outputName, Format format) {
            this.outputName = outputName;
            this.format = format;
            this.status = TaskStatus.PENDING;
            this.progress = 0;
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

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}