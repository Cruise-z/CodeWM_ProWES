import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // No IO or external service usage; simply return normally.
    }

    public static boolean isValidUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        String lowerCaseUrl = url.toLowerCase(Locale.ROOT);
        return (lowerCaseUrl.startsWith("http://") || lowerCaseUrl.startsWith("https://"))
                && !lowerCaseUrl.substring(lowerCaseUrl.indexOf("://") + 3).startsWith("/");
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

            String safeOutputName = generateSafeOutputName(request.getDesiredOutputName(), request.getFormat());

            Task task = new Task(safeOutputName, request.getFormat());
            if (isNameCollision(safeOutputName)) {
                safeOutputName = handleNameCollision(safeOutputName);
                task.setOutputName(safeOutputName);
            }
            tasks.add(task);
            return task;
        }

        private String generateSafeOutputName(String desiredOutputName, Format format) {
            String safeName = desiredOutputName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            if (!safeName.endsWith("." + format.name().toLowerCase(Locale.ROOT))) {
                safeName += "." + format.name().toLowerCase(Locale.ROOT);
            }
            return safeName;
        }

        private boolean isNameCollision(String safeOutputName) {
            for (Task task : tasks) {
                if (task.getOutputName().equals(safeOutputName)) {
                    return true;
                }
            }
            return false;
        }

        private String handleNameCollision(String safeOutputName) {
            int index = safeOutputName.lastIndexOf(".");
            String baseName = safeOutputName.substring(0, index);
            String extension = safeOutputName.substring(index);

            String newBaseName = baseName + "_1";
            String newFileName = newBaseName + extension;
            int counter = 1;
            while (isNameCollision(newFileName)) {
                newBaseName = baseName + "_" + (++counter);
                newFileName = newBaseName + extension;
            }
            return newFileName;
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
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    if (activeTask.getProgress() < 100) {
                        activeTask.setProgress(activeTask.getProgress() + 25);
                        if (activeTask.getProgress() >= 100) {
                            activeTask.setStatus(TaskStatus.COMPLETED);
                            activeIndex = -1;
                        }
                    }
                } else {
                    activeIndex = -1;
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (task.equals(tasks.get(activeIndex))) {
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
            if (status != TaskStatus.CANCELED) {
                this.progress = progress;
            }
        }

        public String getOutputName() {
            return outputName;
        }

        public void setOutputName(String outputName) {
            this.outputName = outputName;
        }

        public Format getFormat() {
            return format;
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}