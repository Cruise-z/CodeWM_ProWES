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
                safeOutputName = getNextSafeName(request);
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
            int lastDotIndex = desiredName.lastIndexOf('.');
            if (lastDotIndex != -1) {
                String nameWithoutExtension = desiredName.substring(0, lastDotIndex);
                String extension = request.getFormat().toString().toLowerCase(Locale.ROOT);
                return nameWithoutExtension + "." + extension;
            } else {
                return desiredName + "." + request.getFormat().toString().toLowerCase(Locale.ROOT);
            }
        }

        private String getNextSafeName(DownloadRequest request) {
            String desiredName = request.getDesiredOutputName();
            desiredName = desiredName.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]+", "_");
            int lastDotIndex = desiredName.lastIndexOf('.');
            String nameWithoutExtension, extension;
            if (lastDotIndex != -1) {
                nameWithoutExtension = desiredName.substring(0, lastDotIndex);
                extension = request.getFormat().toString().toLowerCase(Locale.ROOT);
            } else {
                nameWithoutExtension = desiredName;
                extension = request.getFormat().toString().toLowerCase(Locale.ROOT);
            }

            int collisionCount = nameCollisionMap.getOrDefault(nameWithoutExtension, 0) + 1;
            nameCollisionMap.put(nameWithoutExtension, collisionCount);
            return nameWithoutExtension + "_" + collisionCount + "." + extension;
        }

        public void tick() {
            if (activeIndex == -1) {
                findNextPendingTask();
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING && !activeTask.isCanceled()) {
                    if (activeTask.getProgress() == 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    } else {
                        activeTask.increaseProgress();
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

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (task.getProgress() == 0 || task.getProgress() == 100) {
                    task.setProgress(-1); // Indicate that progress was frozen
                }
                if (activeIndex == tasks.indexOf(task)) {
                    activeIndex = -1;
                }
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

        private Task(DownloadRequest request, String safeOutputName) {
            this.outputName = safeOutputName;
            this.status = TaskStatus.PENDING;
            this.progress = -1;
        }

        public TaskStatus getStatus() {
            return status;
        }

        private void setStatus(TaskStatus status) {
            this.status = status;
        }

        private boolean isCanceled() {
            return status == TaskStatus.CANCELED;
        }

        private int getProgress() {
            return progress;
        }

        private void setProgress(int progress) {
            this.progress = progress;
        }

        private void increaseProgress() {
            switch (progress) {
                case 0:
                    setProgress(25);
                    break;
                case 25:
                    setProgress(50);
                    break;
                case 50:
                    setProgress(75);
                    break;
                case 75:
                    setProgress(100);
                    break;
                // Do nothing for completed or canceled tasks
                default:
                    // Ignore progress increase
            }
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