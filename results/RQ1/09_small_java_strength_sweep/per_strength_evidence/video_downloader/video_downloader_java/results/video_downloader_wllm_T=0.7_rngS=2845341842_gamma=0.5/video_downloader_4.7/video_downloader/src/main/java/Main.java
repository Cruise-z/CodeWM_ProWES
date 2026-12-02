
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
            desiredName = desiredName.endsWith("." + format.name().toLowerCase(Locale.ROOT)) ?
                          desiredName.substring(0, desiredName.lastIndexOf('.')) :
                          desiredName;
            desiredName += "." + format.name().toLowerCase(Locale.ROOT);
            for (int i = 0; ; i++) {
                if (tasks.stream()
                         .noneMatch(t -> desiredName.equals(t.getOutputName()))) {
                    return desiredName;
                }
                // Collision detected, add _1, _2, etc.
                if (!desiredName.endsWith(".mp4") && !desiredName.endsWith(".webm")) {
                    int index = desiredName.lastIndexOf("_");
                    if (index != -1) {
                        desiredName = desiredName.substring(0, index);
                    }
                }
                if (i > 0) {
                    int suffixIndex = desiredName.lastIndexOf('_' + (i));
                    if (suffixIndex != -1) {
                        desiredName = desiredName.substring(0, suffixIndex);
                    }
                }
                desiredName = desiredName + "_" + (i + 1);
                if (desiredName.endsWith(".mp4_" + (i + 1))) {
                    desiredName = desiredName.substring(0, desiredName.lastIndexOf("_")) + ".mp4";
                } else if (desiredName.endsWith(".webm_" + (i + 1))) {
                    desiredName = desiredName.substring(0, desiredName.lastIndexOf("_")) + ".webm";
                }
            }
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.COMPLETED) {
                activeIndex = -1; // Clear active index if completed
            }
            if (activeIndex == -1) {
                // Start first PENDING task
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).setStatus(TaskStatus.RUNNING);
                        tasks.get(i).setProgress(0);
                        activeIndex = i;
                        return;
                    }
                }
            }
            if (activeIndex != -1) {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    int newProgress = Math.min(activeTask.getProgress() + 25, 100);
                    activeTask.setProgress(newProgress);
                    if (newProgress == 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1; // No active task anymore
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (task == tasks.get(activeIndex)) {
                    activeIndex = -1; // If canceled task was active, clear it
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

        private Task(DownloadRequest request, String safeOutputName) {
            this.format = request.getFormat();
            this.outputName = safeOutputName;
            this.status = TaskStatus.PENDING;
            this.progress = 0;
        }

        public TaskStatus getStatus() {
            return status;
        }

        private void setStatus(TaskStatus status) {
            if (this.status == TaskStatus.COMPLETED || this.status == TaskStatus.CANCELED) {
                return; // Ignore status changes for completed or canceled tasks
            }
            this.status = status;
        }

        public int getProgress() {
            return progress;
        }

        private void setProgress(int progress) {
            if (this.status == TaskStatus.COMPLETED || this.status == TaskStatus.CANCELED) {
                return; // Ignore progress change for completed or canceled tasks
            }
            if (progress == 0 || (progress == 25 && this.progress == 0) ||
                (progress == 50 && this.progress == 25) ||
                (progress == 75 && this.progress == 50) ||
                (progress == 100 && this.progress == 75)) {
                this.progress = progress;
            }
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