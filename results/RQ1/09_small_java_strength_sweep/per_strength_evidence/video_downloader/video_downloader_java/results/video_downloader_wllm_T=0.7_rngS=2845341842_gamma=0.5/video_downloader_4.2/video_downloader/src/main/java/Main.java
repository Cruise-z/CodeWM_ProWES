
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        // No IO or external services; just returns normally without affecting test state.
    }

    public static boolean isValidUrl(String url) {
        // Validate URL scheme and host
        return url.matches("^(http|https)://[a-zA-Z0-9.-]+(?:/[a-zA-Z0-9._]*)*?");
    }

    public static class Downloader {
        private final List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            tasks = new ArrayList<>();
            activeIndex = -1; // No active task initially
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }
            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(request, normalizedOutputName);
            ensureUniqueOutputName(task);
            tasks.add(task);
            return task;
        }

        private String normalizeOutputName(String desiredName, Format format) {
            desiredName = desiredName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            if (!desiredName.endsWith("." + format.name().toLowerCase(Locale.ROOT))) {
                desiredName += "." + format.name().toLowerCase(Locale.ROOT);
            }
            return desiredName;
        }

        private void ensureUniqueOutputName(Task task) {
            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getOutputName().equals(task.getOutputName())) {
                    String[] parts = task.outputName.split("\\.");
                    String baseName = parts[0].concat("_").concat(String.valueOf(i + 1));
                    String ext = parts.length > 1 ? parts[parts.length - 1] : "";
                    task.outputName = baseName.concat(".").concat(ext);
                }
            }
        }

        public void tick() {
            if (activeIndex != -1 && (tasks.get(activeIndex).getStatus() == TaskStatus.PENDING || 
                                      tasks.get(activeIndex).getStatus() == TaskStatus.COMPLETED)) {
                activeIndex = -1; // No active task anymore
            }
            if (activeIndex == -1) {
                for (Task task : tasks) {
                    if (task.getStatus() == TaskStatus.PENDING) {
                        task.status = TaskStatus.RUNNING;
                        task.progress = 0;
                        activeIndex = tasks.indexOf(task);
                        return;
                    }
                }
            }
            if (activeIndex != -1) {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    if (activeTask.progress < 100) {
                        activeTask.progress += 25;
                    } else {
                        activeTask.progress = 100;
                        activeTask.status = TaskStatus.COMPLETED;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.status = TaskStatus.CANCELED;
                if (task == tasks.get(activeIndex)) {
                    activeIndex = -1; // Cancel running task; clear the active index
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
        private final DownloadRequest request;

        private Task(DownloadRequest request, String normalizedOutputName) {
            this.request = request;
            this.outputName = normalizedOutputName;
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
    }

    public static enum Format {
        MP4,
        WEBM
    }

    public static enum TaskStatus {
        PENDING,
        RUNNING,
        COMPLETED,
        CANCELED
    }
}