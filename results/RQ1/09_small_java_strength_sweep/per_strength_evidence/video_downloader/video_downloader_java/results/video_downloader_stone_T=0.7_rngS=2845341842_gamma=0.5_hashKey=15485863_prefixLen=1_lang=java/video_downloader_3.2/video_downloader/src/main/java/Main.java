import java.net.URI;
import java.net.URISyntaxException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // Main entry point, does nothing and returns normally
    }

    public static boolean isValidUrl(String url) {
        try {
            URI uri = new URI(url);
            return ("http".equalsIgnoreCase(uri.getScheme()) || "https".equalsIgnoreCase(uri.getScheme()))
                    && uri.getHost() != null && !uri.getHost().isEmpty();
        } catch (URISyntaxException e) {
            return false;
        }
    }

    public static class Downloader {
        private final List<Task> tasks;
        private final HashMap<String, Integer> nameCollisionMap;
        private int activeIndex;

        public Downloader() {
            tasks = new ArrayList<>();
            nameCollisionMap = new HashMap<>();
            activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }
            String safeName = normalizeOutputName(request);
            Task task = new Task(request.getUrl(), request.getFormat(), safeName);
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex >= 0 && tasks.get(activeIndex).getStatus() != TaskStatus.CANCELED) {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING && activeTask.getProgress() < 100) {
                    int newProgress = Math.min(100, activeTask.getProgress() + 25);
                    if (newProgress == 100) {
                        activeTask.status = TaskStatus.COMPLETED;
                        activeIndex = -1;
                    } else {
                        activeTask.progress = newProgress;
                    }
                }
                return;
            }

            for (int i = 0; i < tasks.size(); i++) {
                Task task = tasks.get(i);
                if (task.getStatus() == TaskStatus.PENDING) {
                    task.status = TaskStatus.RUNNING;
                    task.progress = 0;
                    activeIndex = i;
                    return;
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.status = TaskStatus.CANCELED;
                if (activeIndex == tasks.indexOf(task)) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(DownloadRequest request) {
            String desiredName = request.getDesiredOutputName();
            String formatExt = request.getFormat().toString().toLowerCase(Locale.ROOT);
            String safeName = desiredName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            String baseName = safeName.replaceAll("\\.[^.]+$", "");
            String fileName = baseName + "." + formatExt;
            int collisionCount = nameCollisionMap.getOrDefault(fileName, 0);

            while (true) {
                if (collisionCount > 0) {
                    fileName = baseName + "_" + collisionCount + "." + formatExt;
                }
                if (!isDuplicateName(fileName)) {
                    nameCollisionMap.put(fileName, collisionCount);
                    return fileName;
                }
                collisionCount++;
            }
        }

        private boolean isDuplicateName(String name) {
            for (Task task : tasks) {
                if (task.getOutputName().equals(name)) {
                    return true;
                }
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

        public Task(String url, Format format, String outputName) {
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
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}