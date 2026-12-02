import java.net.URI;
import java.net.URISyntaxException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // Main entry point - does nothing and returns normally without IO
    }

    public static boolean isValidUrl(String url) {
        try {
            URI uri = new URI(url);
            String scheme = uri.getScheme();
            String host = uri.getHost();
            return ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) && host != null && !host.isEmpty();
        } catch (URISyntaxException e) {
            return false;
        }
    }

    public static class Downloader {
        private final List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            tasks = new ArrayList<>();
            activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL: " + request.getUrl());
            }

            String safeOutputName = normalizeOutputName(request);
            Task newTask = new Task(safeOutputName, request.getFormat());

            for (Task task : tasks) {
                if (task.getOutputName().equals(safeOutputName)) {
                    safeOutputName = addCollisionSuffix(safeOutputName);
                    newTask.setOutputName(safeOutputName);
                }
            }

            tasks.add(newTask);
            return newTask;
        }

        private String normalizeOutputName(DownloadRequest request) {
            String name = request.getDesiredOutputName();
            String format = request.getFormat().toString().toLowerCase(Locale.ROOT);
            String safeName = name.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            int lastDotIndex = safeName.lastIndexOf('.');
            if (lastDotIndex > -1) {
                safeName = safeName.substring(0, lastDotIndex) + "_" + format;
            } else {
                safeName += "." + format;
            }
            return safeName;
        }

        private String addCollisionSuffix(String name) {
            int lastDotIndex = name.lastIndexOf('.');
            String baseName = name.substring(0, lastDotIndex);
            String extension = name.substring(lastDotIndex);
            int suffix = 1;
            while (true) {
                String candidateName = baseName + "_" + suffix + extension;
                boolean collision = false;
                for (Task task : tasks) {
                    if (task.getOutputName().equals(candidateName)) {
                        collision = true;
                        break;
                    }
                }
                if (!collision) {
                    return candidateName;
                }
                suffix++;
            }
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);
                    if (task.getStatus() == TaskStatus.PENDING) {
                        task.setStatus(TaskStatus.RUNNING);
                        task.setProgress(0);
                        activeIndex = i;
                        return;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    int newProgress = Math.min(100, activeTask.getProgress() + 25);
                    activeTask.setProgress(newProgress);
                    if (newProgress == 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (task.getStatus() == TaskStatus.RUNNING && task.getProgress() == 0) {
                    activeIndex = -1;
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

        public Task(String outputName, Format format) {
            this.status = TaskStatus.PENDING;
            this.progress = 0;
            this.outputName = outputName;
        }

        private Task(TaskStatus status, int progress, String outputName) {
            this.status = status;
            this.progress = progress;
            this.outputName = outputName;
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

        private void setOutputName(String outputName) {
            this.outputName = outputName;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Task task = (Task) obj;
            return progress == task.progress &&
                   status == task.status &&
                   outputName.equals(task.outputName);
        }

        @Override
        public int hashCode() {
            int result = status.hashCode();
            result = 31 * result + progress;
            result = 31 * result + outputName.hashCode();
            return result;
        }

        @Override
        public String toString() {
            return "Task{" +
                    "status=" + status +
                    ", progress=" + progress +
                    ", outputName='" + outputName + '\'' +
                    '}';
        }

    }

    public enum Format {
        MP4, WEBM;
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED;
    }
}