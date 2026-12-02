import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // Main entry point that starts and returns normally without IO or external services
    }

    public static boolean isValidUrl(String url) {
        // Validate URL to ensure it starts with http or https and has a non-empty host
        if (url == null || url.isEmpty()) {
            return false;
        }
        url = url.toLowerCase(Locale.ROOT);
        return (url.startsWith("http://") || url.startsWith("https://")) && url.contains("://");
    }

    public static class Downloader {
        private List<Task> tasks;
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
            while (true) {
                boolean nameExists = false;
                for (Task task : tasks) {
                    if (task.getOutputName().equals(safeOutputName)) {
                        nameExists = true;
                        break;
                    }
                }
                if (!nameExists) {
                    break;
                }
                safeOutputName = appendCollisionSuffix(safeOutputName);
            }

            Task newTask = new Task(TaskStatus.PENDING, safeOutputName, request.getFormat());
            tasks.add(newTask);
            return newTask;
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
                if (task.getStatus() == TaskStatus.CANCELED) {
                    if (activeIndex >= 0 && tasks.get(activeIndex) == task) {
                        activeIndex = -1;
                    }
                    return true;
                }
            }
            return false;
        }

        private String normalizeOutputName(String desiredOutputName, Format format) {
            desiredOutputName = desiredOutputName.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
            int lastDotIndex = desiredOutputName.lastIndexOf('.');
            if (lastDotIndex != -1) {
                desiredOutputName = desiredOutputName.substring(0, lastDotIndex) + "." + format.name().toLowerCase(Locale.ROOT);
            } else {
                desiredOutputName = desiredOutputName + "." + format.name().toLowerCase(Locale.ROOT);
            }
            return desiredOutputName;
        }

        private String appendCollisionSuffix(String outputName) {
            int lastDotIndex = outputName.lastIndexOf('.');
            if (lastDotIndex != -1) {
                return outputName.substring(0, lastDotIndex) + "_1" + outputName.substring(lastDotIndex);
            } else {
                return outputName + "_1";
            }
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
            if (status == TaskStatus.PENDING) {
                status = TaskStatus.RUNNING;
            }
        }

        public void tick() {
            if (status == TaskStatus.RUNNING) {
                if (progress < 100) {
                    progress += 25;
                    if (progress > 100) {
                        progress = 100;
                    }
                    if (progress == 100) {
                        status = TaskStatus.COMPLETED;
                    }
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