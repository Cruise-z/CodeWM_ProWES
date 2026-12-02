import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This entry point does nothing and ensures the program starts and exits normally.
    }

    public static boolean isValidUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        String lowerCaseUrl = url.toLowerCase(Locale.ROOT);
        return (lowerCaseUrl.startsWith("http://") || lowerCaseUrl.startsWith("https://")) &&
               lowerCaseUrl.contains("://") &&
               lowerCaseUrl.substring(lowerCaseUrl.indexOf("://") + 3).contains("/");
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
            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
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
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    int currentProgress = activeTask.getProgress();
                    if (currentProgress < 100) {
                        activeTask.setProgress(currentProgress + 25);
                        if (activeTask.getProgress() >= 100) {
                            activeTask.setStatus(TaskStatus.COMPLETED);
                            activeIndex = -1;
                        }
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (activeIndex != -1 && tasks.get(activeIndex).equals(task)) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String desiredName, Format format) {
            String baseName = desiredName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            String extension = "." + format.toString().toLowerCase(Locale.ROOT);
            String candidateName = baseName + extension;
            int suffix = 1;
            while (true) {
                boolean conflict = tasks.stream()
                        .anyMatch(t -> t.getOutputName().equals(candidateName));
                if (!conflict) {
                    return candidateName;
                }
                candidateName = baseName + "_" + suffix + extension;
                suffix++;
            }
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

        public Task(String outputName, Format format) {
            this.status = TaskStatus.PENDING;
            this.progress = 0;
            this.outputName = outputName;
            this.format = format;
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