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
        String lowerCaseUrl = url.toLowerCase(Locale.ROOT);
        return (lowerCaseUrl.startsWith("http://") || lowerCaseUrl.startsWith("https://"))
               && !extractHost(lowerCaseUrl).isEmpty();
    }

    private static String extractHost(String url) {
        int start = 0;
        if (url.startsWith("http://")) {
            start = 7;
        } else if (url.startsWith("https://")) {
            start = 8;
        }
        int end = url.indexOf('/', start);
        if (end == -1) {
            end = url.length();
        }
        return url.substring(start, end);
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
            String safeOutputName = getSafeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(safeOutputName, request.getFormat());
            if (isOutputNameCollided(safeOutputName)) {
                safeOutputName = handleCollision(safeOutputName, request.getFormat());
                task.setOutputName(safeOutputName);
            }
            tasks.add(task);
            return task;
        }

        private boolean isOutputNameCollided(String outputName) {
            for (Task task : tasks) {
                if (task.getOutputName().equals(outputName)) {
                    return true;
                }
            }
            return false;
        }

        private String handleCollision(String baseName, Format format) {
            String extension = "." + format.name().toLowerCase(Locale.ROOT);
            String baseNameWithoutExtension = baseName.substring(0, baseName.length() - extension.length());
            String proposedName = baseNameWithoutExtension + "_1" + extension;
            int counter = 2;
            while (isOutputNameCollided(proposedName)) {
                proposedName = baseNameWithoutExtension + "_" + counter + extension;
                counter++;
            }
            return proposedName;
        }

        private String getSafeOutputName(String desiredOutputName, Format format) {
            String safeBaseName = desiredOutputName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            String extension = "." + format.name().toLowerCase(Locale.ROOT);
            if (safeBaseName.endsWith(extension)) {
                return safeBaseName;
            }
            return safeBaseName + extension;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() != TaskStatus.CANCELED) {
                int progress = tasks.get(activeIndex).getProgress();
                if (progress < 100) {
                    tasks.get(activeIndex).setProgress(progress + 25);
                }
                if (tasks.get(activeIndex).getProgress() == 100) {
                    tasks.get(activeIndex).setStatus(TaskStatus.COMPLETED);
                    activeIndex = -1;
                }
                return;
            }

            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                    activeIndex = i;
                    tasks.get(activeIndex).setStatus(TaskStatus.RUNNING);
                    return;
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

        public void setStatus(TaskStatus status) {
            this.status = status;
        }

        public void setProgress(int progress) {
            this.progress = progress;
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
}