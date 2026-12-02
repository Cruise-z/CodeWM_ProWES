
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
        private int activeIndex;

        public Downloader() {
            this.tasks = new ArrayList<>();
            this.activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }

            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat().toString().toLowerCase(Locale.ROOT));

            for (int i = 1; ; i++) {
                String candidateName = normalizedOutputName;
                if (i > 1) {
                    String[] parts = normalizedOutputName.split("\\.");
                    String basename = parts[0];
                    String extension = parts.length > 1 ? parts[1] : "";
                    candidateName = basename + "_" + i + "." + extension;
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
                    int newProgress = Math.min(activeTask.getProgress() + 25, 100);
                    activeTask.setProgress(newProgress);
                    if (newProgress == 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (task == tasks.get(activeIndex)) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String desiredOutputName, String format) {
            String basename = desiredOutputName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            return basename + "." + format;
        }
    }

    public static class DownloadRequest {

        private String url;
        private Format format;
        private String desiredOutputName;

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
        private String outputName;
        private Format format;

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

        public void setStatus(TaskStatus status) {
            this.status = status;
        }

        public void setProgress(int progress) {
            this.progress = progress;
        }
    }

    public static enum Format {
        MP4, WEBM
    }

    public static enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}