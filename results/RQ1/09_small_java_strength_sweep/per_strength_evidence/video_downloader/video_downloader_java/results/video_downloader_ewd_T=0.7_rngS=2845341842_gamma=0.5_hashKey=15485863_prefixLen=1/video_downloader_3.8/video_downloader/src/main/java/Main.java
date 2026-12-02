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
        private final HashMap<String, Integer> nameCollisionMap;

        public Downloader() {
            tasks = new ArrayList<>();
            activeIndex = -1;
            nameCollisionMap = new HashMap<>();
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL: " + request.getUrl());
            }

            String safeOutputName = normalizeOutputName(request);
            while (true) {
                if (!isDuplicateName(safeOutputName)) {
                    break;
                }
                safeOutputName = getNextSafeName(request, safeOutputName);
            }

            Task newTask = new Task(request, safeOutputName);
            tasks.add(newTask);
            return newTask;
        }

        private boolean isDuplicateName(String name) {
            for (Task task : tasks) {
                if (task.getOutputName().equals(name)) {
                    return true;
                }
            }
            return false;
        }

        private String normalizeOutputName(DownloadRequest request) {
            String desiredName = request.getDesiredOutputName();
            desiredName = desiredName.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]+", "_");
            desiredName = desiredName.replaceAll("_+$", ""); // Remove trailing underscores

            int lastDotIndex = desiredName.lastIndexOf('.');
            if (lastDotIndex == -1) {
                return desiredName + "." + request.getFormat().toString().toLowerCase(Locale.ROOT);
            } else {
                return desiredName.substring(0, lastDotIndex) + "." + request.getFormat().toString().toLowerCase(Locale.ROOT);
            }
        }

        private String getNextSafeName(DownloadRequest request, String safeOutputName) {
            int collisionCount = nameCollisionMap.getOrDefault(safeOutputName, 0) + 1;
            nameCollisionMap.put(safeOutputName, collisionCount);

            int lastDotIndex = safeOutputName.lastIndexOf('.');
            String baseName = safeOutputName.substring(0, lastDotIndex);
            String extension = safeOutputName.substring(lastDotIndex);

            return baseName + "_" + collisionCount + extension;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.CANCELED) {
                activeIndex = -1;
            }

            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).start();
                        activeIndex = i;
                        break;
                    }
                }
                return;
            }

            tasks.get(activeIndex).advance();
            if (tasks.get(activeIndex).getStatus() == TaskStatus.COMPLETED) {
                activeIndex = -1;
            }
        }

        public boolean cancel(Task task) {
            for (Task t : tasks) {
                if (t == task && (t.getStatus() == TaskStatus.PENDING || t.getStatus() == TaskStatus.RUNNING)) {
                    t.cancel();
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

        private Task(DownloadRequest request, String safeOutputName) {
            this.outputName = safeOutputName;
            this.status = TaskStatus.PENDING;
            this.progress = 0;
        }

        public void start() {
            this.status = TaskStatus.RUNNING;
            this.progress = 0;
        }

        public void advance() {
            if (status == TaskStatus.RUNNING && progress < 100) {
                progress += 25;
                if (progress > 100) {
                    progress = 100;
                }
                if (progress == 100) {
                    status = TaskStatus.COMPLETED;
                }
            }
        }

        public void cancel() {
            if (status == TaskStatus.RUNNING || status == TaskStatus.PENDING) {
                status = TaskStatus.CANCELED;
            }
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
        MP4, WEBM;
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED;
    }
}