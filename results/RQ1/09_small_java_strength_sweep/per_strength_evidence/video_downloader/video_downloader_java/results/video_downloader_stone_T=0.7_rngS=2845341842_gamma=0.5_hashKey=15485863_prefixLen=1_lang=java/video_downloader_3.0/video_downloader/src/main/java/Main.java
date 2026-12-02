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
                        tasks.get(i).start();
                        break;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    activeTask.increaseProgress();
                    if (activeTask.getProgress() == 100) {
                        activeTask.complete();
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
            String safeName = desiredName.toLowerCase(Locale.ROOT)
                    .replaceAll("[^a-z0-9._-]+", "_")
                    .replaceAll("_+$", "")
                    + "." + format.name().toLowerCase(Locale.ROOT);

            String originalName = safeName;
            int suffix = 0;
            while (true) {
                if (!nameCollisionMap.containsKey(safeName)) {
                    nameCollisionMap.put(safeName, 0);
                    break;
                } else {
                    suffix++;
                    safeName = originalName.replaceAll("\\.[^.]+$", "_" + suffix + "$0");
                }
            }
            return safeName;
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

        public void start() {
            status = TaskStatus.RUNNING;
        }

        public void increaseProgress() {
            if (status == TaskStatus.RUNNING) {
                if (progress < 75) {
                    progress += 25;
                } else {
                    progress = 100;
                }
            }
        }

        public void complete() {
            status = TaskStatus.COMPLETED;
        }

        public void cancel() {
            status = TaskStatus.CANCELED;
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}