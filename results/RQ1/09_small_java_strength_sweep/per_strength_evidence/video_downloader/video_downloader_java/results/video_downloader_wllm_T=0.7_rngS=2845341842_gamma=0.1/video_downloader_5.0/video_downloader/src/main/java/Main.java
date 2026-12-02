
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This entry point does nothing as per the requirements
    }

    public static boolean isValidUrl(String url) {
        return url.matches("^(http|https)://[a-zA-Z0-9.-]+(?:\\/[a-zA-Z0-9._%+-]*)*$");
    }

    public static class Downloader {

        private List<Task> tasks;
        private Task activeTask;

        public Downloader() {
            tasks = new ArrayList<>();
            activeTask = null;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }

            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat().toString().toLowerCase(Locale.ROOT));
            for (int i = 1; i < Integer.MAX_VALUE; i++) {
                String candidateName = safeOutputName;
                if (i > 1) {
                    String[] parts = safeOutputName.split("\\.");
                    String baseName = parts[0];
                    String extension = parts[1];
                    candidateName = baseName + "_" + (i - 1) + "." + extension;
                }

                boolean conflict = false;
                for (Task task : tasks) {
                    if (task.getOutputName().equals(candidateName)) {
                        conflict = true;
                        break;
                    }
                }

                if (!conflict) {
                    Task task = new Task(candidateName, request.getFormat(), TaskStatus.PENDING);
                    tasks.add(task);
                    return task;
                }
            }

            throw new IllegalStateException("Overflow of task output names");
        }

        public void tick() {
            if (activeTask != null && activeTask.getStatus() != TaskStatus.CANCELED) {
                updateActiveTask();
            } else {
                for (Task task : tasks) {
                    if (task.getStatus() == TaskStatus.PENDING) {
                        activeTask = task;
                        activeTask.setStatus(TaskStatus.RUNNING);
                        activeTask.setProgress(0);
                        break;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (task == activeTask) {
                    activeTask = null;
                }
                return true;
            }
            return false;
        }

        private void updateActiveTask() {
            int progress = activeTask.getProgress();
            if (progress == 100) {
                activeTask.setStatus(TaskStatus.COMPLETED);
                activeTask = null;
            } else {
                activeTask.setProgress(progress + 25);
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

        public Task(String outputName, Format format, TaskStatus status) {
            this.outputName = outputName;
            this.format = format;
            this.status = status;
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
            this.progress = Math.min(progress, 100);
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

    private static String normalizeOutputName(String desiredOutputName, String format) {
        String safeName = desiredOutputName.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
        return safeName.replaceAll("\\." + format + "$", "") + "." + format;
    }
}