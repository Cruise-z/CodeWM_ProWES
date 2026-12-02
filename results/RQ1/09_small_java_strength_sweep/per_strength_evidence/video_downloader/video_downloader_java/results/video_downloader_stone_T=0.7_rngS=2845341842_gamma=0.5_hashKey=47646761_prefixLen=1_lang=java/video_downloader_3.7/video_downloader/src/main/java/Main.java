import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        // Entry point that does nothing but return
    }

    public static boolean isValidUrl(String url) {
        try {
            URI uri = new URI(url);
            return (uri.getScheme().equalsIgnoreCase("http") || uri.getScheme().equalsIgnoreCase("https"))
                    && uri.getHost() != null && !uri.getHost().isEmpty();
        } catch (URISyntaxException e) {
            return false;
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

            String safeOutputName = generateSafeOutputName(request.getDesiredOutputName(), request.getFormat().toString().toLowerCase(Locale.ROOT));

            Task newTask = new Task(TaskStatus.PENDING, safeOutputName, request.getFormat());
            tasks.add(newTask);

            return newTask;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);
                    if (task.status == TaskStatus.PENDING) {
                        task.status = TaskStatus.RUNNING;
                        task.progress = 0;
                        activeIndex = i;
                        break;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.status == TaskStatus.RUNNING) {
                    if (activeTask.progress < 100) {
                        activeTask.progress += 25;
                        if (activeTask.progress >= 100) {
                            activeTask.status = TaskStatus.COMPLETED;
                            activeIndex = -1;
                        }
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.status == TaskStatus.PENDING || task.status == TaskStatus.RUNNING) {
                task.status = TaskStatus.CANCELED;
                if (activeTask() == task) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private Task activeTask() {
            return (activeIndex != -1) ? tasks.get(activeIndex) : null;
        }

        private String generateSafeOutputName(String desiredName, String format) {
            String baseName = desiredName.toLowerCase(Locale.ROOT)
                                          .replaceAll("[^a-z0-9._-]+", "_");
            String nameWithoutExt = stripExtension(baseName);
            String ext = format;

            String safeName = nameWithoutExt + "." + ext;
            Set<String> existingNames = new HashSet<>();
            for (Task task : tasks) {
                existingNames.add(stripExtension(task.outputName).toLowerCase(Locale.ROOT));
            }

            int counter = 1;
            while (existingNames.contains(nameWithoutExt)) {
                safeName = nameWithoutExt + "_" + counter + "." + ext;
                nameWithoutExt = stripExtension(safeName).toLowerCase(Locale.ROOT);
                counter++;
            }

            return safeName;
        }

        private String stripExtension(String fileName) {
            int pos = fileName.lastIndexOf('.');
            if (pos > 0 && pos < fileName.length() - 1) {
                return fileName.substring(0, pos);
            }
            return fileName;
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

        public Task(TaskStatus status, String outputName, Format format) {
            this.status = status;
            this.outputName = outputName;
            this.format = format;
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