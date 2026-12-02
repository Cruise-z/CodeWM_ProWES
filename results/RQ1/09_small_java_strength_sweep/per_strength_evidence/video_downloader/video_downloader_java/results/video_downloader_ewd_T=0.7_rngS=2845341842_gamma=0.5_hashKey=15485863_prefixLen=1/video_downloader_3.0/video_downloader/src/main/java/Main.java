import java.net.URI;
import java.net.URISyntaxException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // Main entry point, does nothing and returns normally without IO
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

        public Downloader() {
            tasks = new ArrayList<>();
            activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL: " + request.getUrl());
            }

            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task newTask = new Task(safeOutputName, request.getFormat());

            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getOutputName().equals(safeOutputName)) {
                    safeOutputName = addCollisionSuffix(safeOutputName, request.getFormat());
                    newTask.setOutputName(safeOutputName);
                    break;
                }
            }

            tasks.add(newTask);
            return newTask;
        }

        private String normalizeOutputName(String name, Format format) {
            String safeName = name.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]+", "_");
            int lastDotIndex = safeName.lastIndexOf('.');
            if (lastDotIndex != -1) {
                safeName = safeName.substring(0, lastDotIndex) + "_" + safeName.substring(lastDotIndex + 1);
            }
            return safeName + "." + format.name().toLowerCase(Locale.ROOT);
        }

        private String addCollisionSuffix(String name, Format format) {
            int lastDotIndex = name.lastIndexOf('.');
            String baseName = name.substring(0, lastDotIndex);
            int suffix = 1;
            while (true) {
                String candidateName = baseName + "_" + suffix + name.substring(lastDotIndex);
                boolean collision = false;
                for (Task task : tasks) {
                    if (task.getOutputName().equals(candidateName)) {
                        collision = true;
                        break;
                    }
                }
                if (!collision) {
                    return candidateName;
                }
                suffix++;
            }
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).setStatus(TaskStatus.RUNNING);
                        tasks.get(i).setProgress(0);
                        activeIndex = i;
                        return;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    int newProgress = Math.min(100, activeTask.getProgress() + 25);
                    if (newProgress == 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    } else {
                        activeTask.setProgress(newProgress);
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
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

        public void setOutputName(String outputName) {
            // This setter is used internally, not exposed publicly
        }

        public Format getFormat() {
            return format;
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}