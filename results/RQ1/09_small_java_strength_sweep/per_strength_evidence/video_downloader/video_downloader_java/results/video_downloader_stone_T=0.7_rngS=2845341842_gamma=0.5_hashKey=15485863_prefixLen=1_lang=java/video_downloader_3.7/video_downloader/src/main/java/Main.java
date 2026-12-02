import java.net.URI;
import java.net.URISyntaxException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // Main entry point, starts and exits without IO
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
            Task newTask = new Task(request, safeName);
            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).start();
                        activeIndex = i;
                        break;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    activeTask.increaseProgress();
                    if (activeTask.getStatus() == TaskStatus.COMPLETED) {
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.cancel();
                if (task == tasks.get(activeIndex)) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(DownloadRequest request) {
            String desiredName = request.getDesiredOutputName();
            String safeName = desiredName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            String[] parts = safeName.split("\\.");
            String nameWithoutExtension = parts[0].trim();
            String format = request.getFormat().toString().toLowerCase(Locale.ROOT);

            if (parts.length > 1) {
                nameWithoutExtension += "." + parts[1];
            }

            String proposedName = nameWithoutExtension + "." + format;
            if (nameCollisionMap.containsKey(proposedName)) {
                int suffix = nameCollisionMap.get(proposedName) + 1;
                nameCollisionMap.put(proposedName, suffix);
                proposedName = nameWithoutExtension + "_" + suffix + "." + format;
            } else {
                nameCollisionMap.put(proposedName, 0);
            }

            return proposedName;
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

        public Task(DownloadRequest request, String safeName) {
            this.outputName = safeName;
            this.format = request.getFormat();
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
                this.status = TaskStatus.RUNNING;
                this.progress = 0;
            }
        }

        public void increaseProgress() {
            if (status == TaskStatus.RUNNING) {
                if (progress < 100) {
                    progress += 25;
                    if (progress >= 100) {
                        progress = 100;
                        status = TaskStatus.COMPLETED;
                    }
                }
            }
        }

        public void cancel() {
            if (status == TaskStatus.PENDING || status == TaskStatus.RUNNING) {
                this.status = TaskStatus.CANCELED;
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