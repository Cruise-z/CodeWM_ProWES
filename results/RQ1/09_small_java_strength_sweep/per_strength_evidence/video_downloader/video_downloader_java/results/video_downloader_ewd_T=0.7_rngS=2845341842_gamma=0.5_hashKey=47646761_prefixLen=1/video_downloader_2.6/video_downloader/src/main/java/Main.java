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

        void start() {
            if (status == TaskStatus.PENDING) {
                status = TaskStatus.RUNNING;
                progress = 0;
            }
        }

        void advance() {
            if (status == TaskStatus.RUNNING) {
                progress += 25;
                if (progress >= 100) {
                    progress = 100;
                    status = TaskStatus.COMPLETED;
                }
            }
        }

        void cancel() {
            if (status == TaskStatus.PENDING || status == TaskStatus.RUNNING) {
                status = TaskStatus.CANCELED;
            }
        }
    }

    public static class Downloader {
        private final List<Task> tasks;
        private final HashSet<String> outputNames;
        private int activeIndex;

        public Downloader() {
            this.tasks = new ArrayList<>();
            this.outputNames = new HashSet<>();
            this.activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL: " + request.getUrl());
            }

            String baseName = request.getDesiredOutputName()
                                     .replaceAll("[^a-z0-9._-]", "_")
                                     .toLowerCase(Locale.ROOT);
            String extension = request.getFormat().toString().toLowerCase(Locale.ROOT);
            String outputName = generateUniqueOutputName(baseName, extension);

            Task newTask = new Task(request.getFormat(), outputName);
            tasks.add(newTask);
            return newTask;
        }

        private String generateUniqueOutputName(String baseName, String extension) {
            String name = baseName.endsWith(extension) ? baseName : baseName + "." + extension;
            if (!outputNames.contains(name)) {
                outputNames.add(name);
                return name;
            }
            int counter = 1;
            while (true) {
                name = baseName + "_" + counter + "." + extension;
                if (!outputNames.contains(name)) {
                    outputNames.add(name);
                    return name;
                }
                counter++;
            }
        }

        public void tick() {
            if (activeIndex != -1) {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    activeTask.advance();
                    if (activeTask.getStatus() == TaskStatus.COMPLETED) {
                        activeIndex = -1;
                    }
                    return;
                }
            }
            for (int i = 0; i < tasks.size(); i++) {
                Task task = tasks.get(i);
                if (task.getStatus() == TaskStatus.PENDING) {
                    task.start();
                    activeIndex = i;
                    return;
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.cancel();
                if (activeIndex == tasks.indexOf(task)) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }
    }

    public static boolean isValidUrl(String url) {
        try {
            URI uri = new URI(url);
            return (uri.getScheme().equals("http") || uri.getScheme().equals("https"))
                && uri.getHost() != null && !uri.getHost().isEmpty();
        } catch (URISyntaxException e) {
            return false;
        }
    }

    public static void main(String[] args) {
        // Entry point with no IO or external dependencies
    }
}