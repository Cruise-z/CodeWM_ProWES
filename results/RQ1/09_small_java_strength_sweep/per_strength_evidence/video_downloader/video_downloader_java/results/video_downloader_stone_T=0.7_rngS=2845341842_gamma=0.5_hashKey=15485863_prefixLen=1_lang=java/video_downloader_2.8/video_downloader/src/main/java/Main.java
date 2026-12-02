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
            String safeName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(safeName, request.getFormat());
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        activeIndex = i;
                        tasks.get(activeIndex).start();
                        break;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    activeTask.tick();
                    if (activeTask.getStatus() == TaskStatus.COMPLETED) {
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.cancel();
                if (activeIndex >= 0 && tasks.get(activeIndex) == task) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String desiredName, Format format) {
            String safeName = Normalizer.normalize(desiredName.toLowerCase(Locale.ROOT), Normalizer.Form.NFD)
                    .replaceAll("[^a-z0-9._-]", "_")
                    .replaceAll("_+", "_")
                    .replaceAll("[._-]$", "");
            String extension = "." + format.name().toLowerCase(Locale.ROOT);
            String baseName = safeName.replaceAll(extension + "$", "");

            String finalName = baseName + extension;
            if (nameCollisionMap.containsKey(finalName)) {
                int suffix = nameCollisionMap.get(finalName);
                finalName = baseName + "_" + suffix + extension;
                nameCollisionMap.put(baseName + extension, suffix + 1);
            } else {
                nameCollisionMap.put(finalName, 1);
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

        public void start() {
            if (status == TaskStatus.PENDING) {
                status = TaskStatus.RUNNING;
                progress = 0;
            }
        }

        public void tick() {
            if (status == TaskStatus.RUNNING) {
                if (progress < 100) {
                    progress += 25;
                }
                if (progress >= 100) {
                    status = TaskStatus.COMPLETED;
                }
            }
        }

        public void cancel() {
            if (status == TaskStatus.PENDING || status == TaskStatus.RUNNING) {
                status = TaskStatus.CANCELED;
            }
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}