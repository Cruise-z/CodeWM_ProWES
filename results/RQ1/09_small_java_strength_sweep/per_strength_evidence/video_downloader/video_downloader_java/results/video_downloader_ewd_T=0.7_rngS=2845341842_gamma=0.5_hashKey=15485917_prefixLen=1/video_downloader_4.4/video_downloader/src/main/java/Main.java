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
            Task task = new Task(safeOutputName, request.getFormat());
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
                Task task = tasks.get(activeIndex);
                if (task.getStatus() != TaskStatus.CANCELED) {
                    if (task.getProgress() < 100) {
                        task.setProgress(task.getProgress() + 25);
                        if (task.getProgress() >= 100) {
                            task.setProgress(100);
                            task.setStatus(TaskStatus.COMPLETED);
                            activeIndex = -1;
                        }
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (tasks.contains(task)) {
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
            int counter = 1;
            String uniqueName = safeName;
            while (isNameCollided(uniqueName, tasks)) {
                uniqueName = baseName + "_" + counter++ + "." + extension;
            }
            return uniqueName;
        }

        private boolean isNameCollided(String name, List<Task> tasks) {
            for (Task task : tasks) {
                if (task.getOutputName().equalsIgnoreCase(name)) {
                    return true;
                }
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

        public Task(String outputName, Format format) {
            this.status = TaskStatus.PENDING;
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
            if (status != TaskStatus.CANCELED || (status == TaskStatus.CANCELED && progress == this.progress)) {
                this.progress = progress;
            }
        }

        public String getOutputName() {
            return outputName;
        }

        public Format getFormat() {
            return format;
        }
    }

    public static class Format {
        public static final Format MP4 = new Format();
        public static final Format WEBM = new Format();

        private Format() {
            // Private to prevent instantiation outside this class
        }
    }

    public static class TaskStatus {
        public static final TaskStatus PENDING = new TaskStatus();
        public static final TaskStatus RUNNING = new TaskStatus();
        public static final TaskStatus COMPLETED = new TaskStatus();
        public static final TaskStatus CANCELED = new TaskStatus();

        private TaskStatus() {
            // Private to prevent instantiation outside this class
        }
    }

    public static boolean isValidUrl(String url) {
        return url != null && url.matches("^(http|https):\\/\\/(?:[\\w-]+\\.)+[\\w-]+(?:\\/[\\w-]*)*(\\/)?$");
    }
}