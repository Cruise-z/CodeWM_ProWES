import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // No-op: starts and returns normally without IO or external services
    }

    public static class Downloader {

        private final List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            this.tasks = new ArrayList<>();
            this.activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }
            String safeOutputName = generateSafeOutputName(request.getFormat(), request.getDesiredOutputName(), tasks);
            Task task = new Task(TaskStatus.PENDING, 0, safeOutputName, request.getFormat());
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).setStatus(TaskStatus.RUNNING);
                        tasks.get(i).setProgress(0);
                        activeIndex = i;
                        break;
                    }
                }
            } else {
                Task runningTask = tasks.get(activeIndex);
                switch (runningTask.getStatus()) {
                    case RUNNING:
                        int progress = runningTask.getProgress();
                        if (progress < 100) {
                            progress += 25;
                            if (progress > 100) {
                                progress = 100;
                            }
                            runningTask.setProgress(progress);
                            if (progress == 100) {
                                runningTask.setStatus(TaskStatus.COMPLETED);
                                activeIndex = -1;
                            }
                        }
                        break;
                    case CANCELLED:
                        activeIndex = -1;
                        break;
                    default:
                        activeIndex = -1;
                        break;
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELLED);
                if (tasks.get(activeIndex) == task) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String generateSafeOutputName(Format format, String desiredOutputName, List<Task> tasks) {
            String baseName = desiredOutputName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            String extension = format.name().toLowerCase(Locale.ROOT);
            String safeName = baseName + "." + extension;
            if (!isUniqueOutputName(safeName, tasks)) {
                safeName = baseName + "_1" + "." + extension;
                int suffix = 1;
                while (!isUniqueOutputName(safeName, tasks)) {
                    suffix++;
                    safeName = baseName + "_" + suffix + "." + extension;
                }
            }
            return safeName;
        }

        private boolean isUniqueOutputName(String outputName, List<Task> tasks) {
            for (Task task : tasks) {
                if (outputName.equals(task.getOutputName())) {
                    return false;
                }
            }
            return true;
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

        public Task(TaskStatus status, int progress, String outputName, Format format) {
            this.status = status;
            this.progress = progress;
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
            if (status != TaskStatus.CANCELLED) {
                this.progress = progress;
            }
        }

        public String getOutputName() {
            return outputName;
        }

    }

    public static class Format {

        public static final Format MP4 = new Format();
        public static final Format WEBM = new Format();

        private Format() {}

    }

    public static class TaskStatus {
        
        public static final TaskStatus PENDING = new TaskStatus();
        public static final TaskStatus RUNNING = new TaskStatus();
        public static final TaskStatus COMPLETED = new TaskStatus();
        public static final TaskStatus CANCELLED = new TaskStatus();

        private TaskStatus() {}

    }

    public static boolean isValidUrl(String url) {
        return url != null && url.matches("^(https?://)([^/\\s]+)(/.*)?");
    }
    
}