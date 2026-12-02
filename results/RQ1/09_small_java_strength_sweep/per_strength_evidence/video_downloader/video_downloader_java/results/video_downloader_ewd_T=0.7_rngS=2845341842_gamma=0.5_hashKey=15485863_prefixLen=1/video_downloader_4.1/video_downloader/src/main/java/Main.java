import java.net.URI;
import java.net.URISyntaxException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // Entry point for the application, intentionally left empty to meet the requirement.
        // This should return immediately without performing any IO or external calls.
    }

    public static boolean isValidUrl(String url) {
        try {
            URI uri = new URI(url);
            return ("http".equalsIgnoreCase(uri.getScheme()) || "https".equalsIgnoreCase(uri.getScheme()))
                    && uri.getHost() != null
                    && !uri.getHost().isEmpty();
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

            String desiredOutputName = request.getDesiredOutputName();
            String safeOutputName = normalizeOutputFileName(desiredOutputName, request.getFormat());

            while (true) {
                if (!isDuplicateName(safeOutputName)) {
                    Task newTask = new Task(request, safeOutputName);
                    tasks.add(newTask);
                    return newTask;
                }
                safeOutputName = getNextCollisionName(desiredOutputName, request.getFormat());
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

        private String normalizeOutputFileName(String desiredFileName, Format format) {
            desiredFileName = desiredFileName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            int lastDotIndex = desiredFileName.lastIndexOf('.');
            desiredFileName = (lastDotIndex != -1) 
                              ? desiredFileName.substring(0, lastDotIndex) 
                              : desiredFileName;
            desiredFileName += "." + format.name().toLowerCase(Locale.ROOT);
            return desiredFileName;
        }

        private String getNextCollisionName(String desiredFileName, Format format) {
            int collisionCount = nameCollisionMap.getOrDefault(desiredFileName, 0) + 1;
            nameCollisionMap.put(desiredFileName, collisionCount);
            int lastDotIndex = desiredFileName.lastIndexOf('.');
            String baseName = desiredFileName.substring(0, lastDotIndex);
            String extension = desiredFileName.substring(lastDotIndex);
            return baseName + "_" + collisionCount + extension;
        }

        public void tick() {
            if (activeIndex != -1) {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING && activeTask.getProgress() == 100) {
                    clearActiveTask();
                    return;
                }
                if (activeTask.getStatus() == TaskStatus.CANCELED) {
                    return;
                }
                if (activeTask.getStatus() == TaskStatus.RUNNING && activeTask.getProgress() < 100) {
                    int newProgress = Math.min(100, activeTask.getProgress() + 25);
                    activeTask.setProgress(newProgress);
                }
                if (activeTask.getStatus() == TaskStatus.RUNNING && activeTask.getProgress() == 100) {
                    clearActiveTask();
                    return;
                }
                return;
            } 

            for (int i = 0; i < tasks.size(); i++) {
                Task pendingTask = tasks.get(i);
                if (pendingTask.getStatus() == TaskStatus.PENDING) {
                    pendingTask.setStatus(TaskStatus.RUNNING);
                    pendingTask.setProgress(0);
                    activeIndex = i;
                    return;
                }
            }
        }

        private void clearActiveTask() {
            tasks.remove(activeIndex);
            activeIndex = -1;
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.RUNNING || task.getStatus() == TaskStatus.PENDING) {
                task.setStatus(TaskStatus.CANCELED);
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                    clearActiveTask(); // Remove canceled active task immediately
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
            this.status = TaskStatus.PENDING;
            this.progress = 0;
            this.outputName = safeOutputName;
        }

        public TaskStatus getStatus() {
            return status;
        }

        void setStatus(TaskStatus status) {
            this.status = status;
        }

        int getProgress() {
            return progress;
        }

        void setProgress(int progress) {
            this.progress = progress;
        }

        public String getOutputName() {
            return outputName;
        }
    }

    public enum Format {
        MP4,
        WEBM;
    }

    public enum TaskStatus {
        PENDING,
        RUNNING,
        COMPLETED,
        CANCELED;
    }
}