
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This entry point intentionally left blank with no IO or external dependencies.
    }

    public static boolean isValidUrl(String url) {
        return url.matches("^(http|https)://[a-zA-Z0-9.-]+(/.*)?$");
    }

    public static class Downloader {
        private List<Task> tasks;
        private Task activeTask;

        public Downloader() {
            this.tasks = new ArrayList<>();
            this.activeTask = null;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }

            String safeOutputName = safeNormalize(request.getDesiredOutputName(), request.getFormat().toString().toLowerCase());

            for (int index = 0; ; index++) {
                String candidateName = safeOutputName;
                if (index > 0) {
                    String extension = safeOutputName.substring(Math.max(0, safeOutputName.lastIndexOf('.')));
                    String baseName = safeOutputName.substring(0, safeOutputName.indexOf(extension));
                    candidateName = baseName + "_" + index + extension;
                }

                boolean conflict = tasks.stream().anyMatch(task -> task.getOutputName().equals(candidateName));
                if (!conflict) {
                    Task newTask = new Task(Main.TaskStatus.PENDING, candidateName);
                    tasks.add(newTask);
                    return newTask;
                }
            }
        }

        public void tick() {
            if (activeTask != null && (activeTask.getStatus() == Main.TaskStatus.CANCELED || activeTask.getProgress() == 100)) {
                activeTask = null;
            }

            if (activeTask == null && !tasks.isEmpty()) {
                activeTask = tasks.remove(0);
                activeTask.setStatus(Main.TaskStatus.RUNNING);
                activeTask.setProgress(0);
                return;
            }

            if (activeTask != null && activeTask.getStatus() == Main.TaskStatus.RUNNING) {
                int newProgress = Math.min(activeTask.getProgress() + 25, 100);
                activeTask.setProgress(newProgress);
                if (newProgress == 100) {
                    activeTask.setStatus(Main.TaskStatus.COMPLETED);
                    activeTask = null;
                }
            }
        }

        public boolean cancel(Task task) {
            if (task == activeTask && task.getStatus() == Main.TaskStatus.RUNNING) {
                task.setStatus(Main.TaskStatus.CANCELED);
                // Progress remains frozen
                return true;
            } else if (task != activeTask && task.getStatus() == Main.TaskStatus.PENDING) {
                task.setStatus(Main.TaskStatus.CANCELED);
                // Progress remains frozen
                return true;
            }
            return false;
        }

        private String safeNormalize(String desired, String format) {
            String safe = desired.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
            int lastDot = safe.lastIndexOf('.');
            String basename = safe.substring(0, lastDot >= 0 ? lastDot : safe.length());
            String extension = safe.substring(lastDot >= 0 ? lastDot : safe.length());
            return basename + "." + format;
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

        public Task(TaskStatus status, String outputName) {
            this.status = status;
            this.progress = 0;
            this.outputName = outputName;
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
    }

    public static enum Format {
        MP4, WEBM
    }

    public static enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}