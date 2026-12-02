import java.net.URI;
import java.net.URISyntaxException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // Main entry point, starts and exits normally without IO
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
        private List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            this.tasks = new ArrayList<>();
            this.activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL: " + request.getUrl());
            }

            String safeOutputName = normalizeOutputName(request);
            Task newTask = new Task(request.getFormat(), safeOutputName);
            tasks.add(newTask);
            return newTask;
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
                if (task.getProgress() > 0) {
                    task.setProgress(task.getProgress());  // Progress remains frozen
                }
                if (task == tasks.get(activeIndex)) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(DownloadRequest request) {
            String desiredName = request.getDesiredOutputName();
            String format = request.getFormat().toString().toLowerCase(Locale.ROOT);
            String safeName = desiredName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            String baseName = safeName.substring(0, safeName.lastIndexOf('.') + 1);
            String extension = "." + format;
            String finalName = baseName + extension;

            HashMap<String, Integer> nameCount = new HashMap<>();
            for (Task task : tasks) {
                String name = task.getOutputName();
                if (name.equals(finalName)) {
                    int count = nameCount.getOrDefault(name, 0) + 1;
                    nameCount.put(name, count);
                }
            }

            if (nameCount.getOrDefault(finalName, 0) > 0) {
                finalName = baseName + "_" + nameCount.get(finalName) + extension;
            }

            return finalName;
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

        public Task(Format format, String outputName) {
            this.format = format;
            this.outputName = outputName;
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