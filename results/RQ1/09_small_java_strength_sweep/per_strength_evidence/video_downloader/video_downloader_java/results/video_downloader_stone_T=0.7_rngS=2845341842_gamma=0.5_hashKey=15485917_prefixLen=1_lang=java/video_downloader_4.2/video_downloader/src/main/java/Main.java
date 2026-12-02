import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // No-op: starts and returns normally without IO or external services
    }

    public static boolean isValidUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        String lowerUrl = url.toLowerCase(Locale.ROOT);
        return (lowerUrl.startsWith("http://") || lowerUrl.startsWith("https://"))
                && !extractHost(lowerUrl).isEmpty();
    }

    private static String extractHost(String url) {
        int start = (url.startsWith("https://")) ? 8 : 7;
        int end = url.indexOf('/', start);
        return (end == -1) ? url.substring(start) : url.substring(start, end);
    }

    public static class Downloader {
        private final List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            this.tasks = new ArrayList<>();
            this.activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            if (!Main.isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }
            String outputName = safeNormalizeName(request.getDesiredOutputName(), request.getFormat());

            Task task = new Task(outputName, request.getFormat());
            // Check for collision and adjust output name if necessary
            if (isNameCollided(outputName, task.getFormat())) {
                outputName = handleCollision(outputName, request.getFormat());
                task.setOutputName(outputName);
            }
            tasks.add(task);
            return task;
        }

        private boolean isNameCollided(String name, Format format) {
            for (Task task : tasks) {
                if (task.getOutputName().equalsIgnoreCase(name)) {
                    return true;
                }
            }
            return false;
        }

        private String handleCollision(String baseName, Format format) {
            String baseWithoutExt = baseName.substring(0, baseName.lastIndexOf('.'));  // Remove existing extension
            int suffix = 1;
            String collisionFreeName = baseWithoutExt + "_" + suffix + "." + format.name().toLowerCase(Locale.ROOT);

            while (isNameCollided(collisionFreeName, format)) {
                suffix++;
                collisionFreeName = baseWithoutExt + "_" + suffix + "." + format.name().toLowerCase(Locale.ROOT);
            }
            return collisionFreeName;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.CANCELED) {
                tasks.get(activeIndex).freezeProgress();
            }

            if (activeIndex == -1 || tasks.get(activeIndex).getStatus() == TaskStatus.CANCELED) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).setStatus(TaskStatus.RUNNING, 0);
                        activeIndex = i;
                        break;
                    }
                }
                return;
            }

            Task task = tasks.get(activeIndex);

            if (task.getStatus() == TaskStatus.RUNNING) {
                int currentProgress = task.getProgress();
                if (currentProgress < 100) {
                    switch (currentProgress) {
                        case 0:
                            task.setProgress(25);
                            break;
                        case 25:
                            task.setProgress(50);
                            break;
                        case 50:
                            task.setProgress(75);
                            break;
                        case 75:
                            task.setProgress(100);
                            task.setStatus(TaskStatus.COMPLETED, 100);
                            activeIndex = -1;
                            break;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.cancelTask();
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

        public Task(String outputName, Format format) {
            this.status = TaskStatus.PENDING;
            this.progress = 0;
            this.outputName = outputName;
            this.format = format;
        }

        public void setStatus(TaskStatus status, int progress) {
            this.status = status;
            this.progress = progress;
        }

        public void setProgress(int progress) {
            this.progress = progress;
        }

        public void cancelTask() {
            if (status == TaskStatus.RUNNING || status == TaskStatus.PENDING) {
                setStatus(TaskStatus.CANCELED, this.progress);  // Freezes the current progress
            }
        }

        public void freezeProgress() {
            // Nothing needed as long as we don't modify the progress
        }

        public void setOutputName(String outputName) {
            this.outputName = outputName;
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

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    private static String safeNormalizeName(String originalName, Format format) {
        String lowerCaseName = originalName.toLowerCase(Locale.ROOT);
        String safeBaseName = lowerCaseName.replaceAll("[^a-z0-9._-]", "_");  // Replace unsafe characters
        return safeBaseName + "." + format.name().toLowerCase(Locale.ROOT);  // Force lowercase format extension
    }
}