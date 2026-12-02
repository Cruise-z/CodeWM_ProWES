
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
            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(request, safeOutputName);
            tasks.add(task);
            return task;
        }

        private String normalizeOutputName(String desiredName, Format format) {
            desiredName = desiredName.toLowerCase(Locale.ROOT);
            desiredName = desiredName.replaceAll("[^a-z0-9._-]", "_");
            desiredName = desiredName.replaceFirst("_*$", ""); // Trim trailing underscores

            String ext = "." + format.toString().toLowerCase(Locale.ROOT);
            if (desiredName.endsWith(ext)) {
                desiredName = desiredName.substring(0, desiredName.lastIndexOf(ext));
            }
            desiredName += ext;

            // Check for collisions and append '_1', '_2', etc. if necessary
            for (int i = 0; i < tasks.size(); ++i) {
                if (tasks.get(i).getOutputName().equals(desiredName)) {
                    String suffix = ext + "_" + (i + 2); // Start with _2 for the second collision
                    int index = desiredName.lastIndexOf(ext);
                    if (index != -1) {
                        desiredName = desiredName.substring(0, index) + suffix;
                    } else {
                        desiredName += suffix;
                    }
                }
            }
            return desiredName;
        }

        public void tick() {
            if (activeIndex != -1 && (tasks.get(activeIndex).getStatus() == TaskStatus.PENDING || 
                                      tasks.get(activeIndex).getStatus() == TaskStatus.COMPLETED)) {
                activeIndex = -1; // No active task or previously active task is now completed
            }
            if (activeIndex == -1) {
                // Start a new task
                for (int i = 0; i < tasks.size(); ++i) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).setStatus(TaskStatus.RUNNING);
                        tasks.get(i).setProgress(0);
                        activeIndex = i;
                        return;
                    }
                }
            } else if (tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
                // Progress the current task
                Task task = tasks.get(activeIndex);
                if (task.getProgress() < 100) {
                    int newProgress = Math.min(task.getProgress() + 25, 100);
                    task.setProgress(newProgress);
                }
                if (task.getProgress() == 100) {
                    task.setStatus(TaskStatus.COMPLETED);
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (task == tasks.get(activeIndex)) {
                    activeIndex = -1; // If we cancel the currently active task, clear the active index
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

        protected Task(DownloadRequest request, String safeOutputName) {
            this.outputName = safeOutputName;
            this.status = TaskStatus.PENDING;
            this.progress = 0;
        }

        public TaskStatus getStatus() {
            return status;
        }

        protected void setStatus(TaskStatus status) {
            if (this.status == TaskStatus.COMPLETED) {
                return; // Once a task is COMPLETED, it cannot transition to any other status
            }
            if (this.status == TaskStatus.CANCELED) {
                return; // Once a task is CANCELED, it cannot transition to any other status
            }
            this.status = status;
        }

        protected void setProgress(int progress) {
            if (status != TaskStatus.COMPLETED && status != TaskStatus.CANCELED) {
                this.progress = progress;
            }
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