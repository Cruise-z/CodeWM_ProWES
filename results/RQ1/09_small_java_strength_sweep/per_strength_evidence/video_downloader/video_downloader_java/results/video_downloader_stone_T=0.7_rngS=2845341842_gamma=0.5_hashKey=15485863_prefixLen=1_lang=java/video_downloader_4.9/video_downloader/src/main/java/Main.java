import java.net.URI;
import java.net.URISyntaxException;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        // Entry point, starts and exits without IO
    }

    public static boolean isValidUrl(String url) {
        try {
            URI uri = new URI(url);
            return ("http".equalsIgnoreCase(uri.getScheme()) || "https".equalsIgnoreCase(uri.getScheme()))
                    && uri.getHost() != null && !uri.getHost().isEmpty();
        } catch (URISyntaxException ignored) {
            return false;
        }
    }

    public static class Format {
        public static final Format MP4 = new Format("mp4");
        public static final Format WEBM = new Format("webm");

        private final String format;

        private Format(String format) {
            this.format = format;
        }

        public String toString() {
            return format;
        }
    }

    public static class TaskStatus {
        public static final TaskStatus PENDING = new TaskStatus("PENDING");
        public static final TaskStatus RUNNING = new TaskStatus("RUNNING");
        public static final TaskStatus COMPLETED = new TaskStatus("COMPLETED");
        public static final TaskStatus CANCELED = new TaskStatus("CANCELED");

        private final String status;

        private TaskStatus(String status) {
            this.status = status;
        }

        public String toString() {
            return status;
        }
    }

    public static class Task {
        private TaskStatus status;
        private int progress;
        private final String outputName;
        private final Format format;

        public Task(Format format, String outputName) {
            this.format = format;
            this.outputName = outputName;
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

        void update(TaskStatus status, int progress) {
            this.status = status;
            this.progress = progress;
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

            String safeName = sanitizeFileName(request.getDesiredOutputName()) + "." + request.getFormat();
            int collisionCount = 0;
            for (Task task : tasks) {
                if (task.getOutputName().equals(safeName)) {
                    collisionCount++;
                }
            }
            if (collisionCount > 0) {
                safeName = insertCollisionSuffix(safeName, collisionCount);
            }

            Task newTask = new Task(request.getFormat(), safeName);
            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex >= 0 && activeIndex < tasks.size()) {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    if (activeTask.getProgress() < 100) {
                        activeTask.update(TaskStatus.RUNNING, activeTask.getProgress() + 25);
                        if (activeTask.getProgress() == 100) {
                            activeTask.update(TaskStatus.COMPLETED, 100);
                        }
                    }
                } else if (activeTask.getStatus() == TaskStatus.CANCELED) {
                    // Do nothing, task remains canceled
                }
                return;
            }

            for (int i = 0; i < tasks.size(); i++) {
                Task pendingTask = tasks.get(i);
                if (pendingTask.getStatus() == TaskStatus.PENDING) {
                    pendingTask.update(TaskStatus.RUNNING, 0);
                    activeIndex = i;
                    break;
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                if (task.getStatus() == TaskStatus.RUNNING && task.getProgress() > 0) {
                    task.update(TaskStatus.CANCELED, task.getProgress());
                } else {
                    task.update(TaskStatus.CANCELED, 0);
                }
                if (task.equals(tasks.get(activeIndex))) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String sanitizeFileName(String fileName) {
            String safeName = fileName.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]+", "_");
            return safeName;
        }

        private String insertCollisionSuffix(String safeName, int collisionCount) {
            String[] nameParts = safeName.split("[.]", 2);
            if (nameParts.length == 2) {
                return nameParts[0] + "_" + collisionCount + "." + nameParts[1];
            }
            return safeName + "_" + collisionCount;
        }
    }
}