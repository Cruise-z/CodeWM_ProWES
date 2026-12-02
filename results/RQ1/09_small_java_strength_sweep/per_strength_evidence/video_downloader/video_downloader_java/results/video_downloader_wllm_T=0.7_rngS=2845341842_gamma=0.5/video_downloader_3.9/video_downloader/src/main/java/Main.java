
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        // No IO or external services; just returns normally without affecting test state.
    }

    public static boolean isValidUrl(String url) {
        // Validate URL scheme and host
        return url.matches("^(http|https)://[a-zA-Z0-9.-]+(?:/[a-zA-Z0-9._%+-]*)*?");
    }

    public static class Downloader {
        private final List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            this.tasks = new ArrayList<>();
            this.activeIndex = -1; // No active task initially
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }
            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(normalizedOutputName, request.getFormat(), TaskStatus.PENDING);
            for (Task t : tasks) {
                if (t.getOutputName().equals(normalizedOutputName)) {
                    String[] parts = normalizedOutputName.split("\\.");
                    String name = parts[0] + "_1." + parts[1];
                    task.setOutputName(name);
                }
            }
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() != TaskStatus.CANCELED) {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    if (activeTask.getProgress() < 100) {
                        activeTask.setProgress(Math.min(activeTask.getProgress() + 25, 100));
                    } else {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1; // No active task now
                    }
                }
            } else if (hasPendingTask()) {
                Task pendingTask = null;
                for (Task t : tasks) {
                    if (t.getStatus() == TaskStatus.PENDING) {
                        pendingTask = t;
                        break;
                    }
                }
                if (pendingTask != null) {
                    pendingTask.setStatus(TaskStatus.RUNNING);
                    pendingTask.setProgress(0);
                    activeIndex = tasks.indexOf(pendingTask);
                }
            }
        }

        private boolean hasPendingTask() {
            for (Task t : tasks) {
                if (t.getStatus() == TaskStatus.PENDING) {
                    return true;
                }
            }
            return false;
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

        public Task(String outputName, Format format, TaskStatus status) {
            this.outputName = outputName;
            this.format = format;
            this.status = status;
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

        private void setStatus(TaskStatus status) {
            this.status = status;
        }

        private void setProgress(int progress) {
            if (status != TaskStatus.CANCELED) {
                this.progress = progress;
            }
        }

        private void setOutputName(String outputName) {
            this.outputName = outputName;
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

    private static String normalizeOutputName(String desiredName, Format format) {
        String name = desiredName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
        String[] parts = name.split("\\.");
        String baseName = parts.length > 0 ? parts[0] : "";
        String normalizedExtension = format.toString().toLowerCase(Locale.ROOT);
        return parts.length > 1 ? baseName + "." + normalizedExtension : baseName + "." + normalizedExtension;
    }
}