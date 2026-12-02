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
            Task task = new Task(request.getFormat(), safeOutputName);
            tasks.add(task);
            return task;
        }

        private String normalizeOutputName(DownloadRequest request) {
            String desiredName = request.getDesiredOutputName();
            desiredName = desiredName.toLowerCase(Locale.ROOT);
            desiredName = desiredName.replaceAll("[^a-z0-9._-]+", "_");
            desiredName = desiredName.replaceAll("_+$", ""); // Remove trailing underscores

            int collisionCount = nameCollisionMap.getOrDefault(desiredName, 0);
            while (true) {
                String candidateName = desiredName + (collisionCount == 0 ? "" : "_" + collisionCount) + "." + request.getFormat().toString().toLowerCase(Locale.ROOT);
                if (!isDuplicate(candidateName)) {
                    nameCollisionMap.put(desiredName, collisionCount);
                    return candidateName;
                }
                collisionCount++;
            }
        }

        private boolean isDuplicate(String name) {
            for (Task task : tasks) {
                if (task.getOutputName().equals(name)) {
                    return true;
                }
            }
            return false;
        }

        public void tick() {
            if (activeIndex == -1) {
                findNextPendingTask();
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() != TaskStatus.CANCELED) {
                    updateActiveTaskProgress();
                    if (activeTask.getStatus() == TaskStatus.COMPLETED) {
                        activeIndex = -1;
                        findNextPendingTask();
                    }
                }
            }
        }

        private void findNextPendingTask() {
            for (int i = 0; i < tasks.size(); i++) {
                Task task = tasks.get(i);
                if (task.getStatus() == TaskStatus.PENDING) {
                    task.setStatus(TaskStatus.RUNNING);
                    task.setProgress(0);
                    activeIndex = i;
                    return;
                }
            }
        }

        private void updateActiveTaskProgress() {
            Task activeTask = tasks.get(activeIndex);
            int progress = activeTask.getProgress() + 25;
            progress = Math.min(progress, 100);
            activeTask.setProgress(progress);
            if (progress == 100) {
                activeTask.setStatus(TaskStatus.COMPLETED);
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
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

        public Format getFormat() {
            return format;
        }
    }

    public enum Format {
        MP4, WEBM;
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED;
    }
}