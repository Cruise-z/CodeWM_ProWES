
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // Startup entry point, intended to return immediately
    }

    public static boolean isValidUrl(String url) {
        return url != null && (url.startsWith("http://") || url.startsWith("https://")) && url.split("://")[1].contains(".");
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
                throw new IllegalArgumentException("Invalid URL");
            }

            String safeOutputName = safeNormalize(request.getDesiredOutputName(), request.getFormat().toString().toLowerCase());
            for (int i = 1; ; i++) {
                boolean conflict = false;
                for (Task task : tasks) {
                    if (task.getOutputName().equals(safeOutputName)) {
                        conflict = true;
                        break;
                    }
                }
                if (!conflict) {
                    Task task = new Task(Main.TaskStatus.PENDING, safeOutputName, request.getFormat());
                    tasks.add(task);
                    return task;
                } else {
                    String[] parts = safeOutputName.split("\\.");
                    String baseName = parts[0];
                    String extension = parts[1];
                    safeOutputName = baseName + "_" + i + "." + extension;
                }
            }
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == Main.TaskStatus.PENDING) {
                        activeIndex = i;
                        tasks.get(activeIndex).setStatus(Main.TaskStatus.RUNNING);
                        tasks.get(activeIndex).setProgress(0);
                        return;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == Main.TaskStatus.RUNNING) {
                    int progress = activeTask.getProgress();
                    if (progress < 100) {
                        activeTask.setProgress(progress + 25);
                        if (activeTask.getProgress() == 100) {
                            activeTask.setStatus(Main.TaskStatus.COMPLETED);
                            activeIndex = -1;
                        }
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == Main.TaskStatus.PENDING || task.getStatus() == Main.TaskStatus.RUNNING) {
                task.setStatus(Main.TaskStatus.CANCELED);
                // Progress frozen on CANCEL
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

        public Task(TaskStatus status, String outputName, Format format) {
            this.status = status;
            this.progress = 0;
            this.outputName = outputName;
            this.format = format;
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

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    private static String safeNormalize(String desired, String format) {
        return desired.toLowerCase(Locale.ROOT)
                  .replaceAll("[^a-z0-9._-]", "_") + "." + format.toLowerCase(Locale.ROOT);
    }
}