import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

public class Main {

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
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

        public int getProgress() {
            return progress;
        }

        public String getOutputName() {
            return outputName;
        }

        void setStatus(TaskStatus status) {
            this.status = status;
        }

        void setProgress(int progress) {
            this.progress = progress;
        }
    }

    public static class Downloader {
        private final List<Task> tasks;
        private int activeIndex;
        private final HashSet<String> usedOutputNames;

        public Downloader() {
            this.tasks = new ArrayList<>();
            this.activeIndex = -1;
            this.usedOutputNames = new HashSet<>();
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL: " + request.getUrl());
            }
            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task newTask = new Task(request.getFormat(), normalizedOutputName);
            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex == -1 || tasks.get(activeIndex).getStatus() != TaskStatus.RUNNING) {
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
                if (activeTask.getProgress() < 100) {
                    activeTask.setProgress(activeTask.getProgress() + 25);
                    if (activeTask.getProgress() == 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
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

        private String normalizeOutputName(String desiredName, Format format) {
            String name = desiredName.toLowerCase(Locale.ROOT)
                                      .replaceAll("[^a-z0-9._-]+", "_");
            if (name.endsWith("." + format.name().toLowerCase(Locale.ROOT))) {
                name = name.substring(0, name.length() - (format.name().length() + 1));
            }
            String baseName = name;
            int suffix = 1;
            while (usedOutputNames.contains(name)) {
                name = baseName + "_" + suffix + "." + format.name().toLowerCase(Locale.ROOT);
                suffix++;
            }
            usedOutputNames.add(name);
            return name;
        }
    }

    public static boolean isValidUrl(String url) {
        try {
            URI uri = new URI(url);
            return (uri.getScheme().equals("http") || uri.getScheme().equals("https")) && uri.getHost() != null;
        } catch (URISyntaxException e) {
            return false;
        }
    }

    public static void main(String[] args) {
        // Entry point; no IO or external dependencies
    }
}