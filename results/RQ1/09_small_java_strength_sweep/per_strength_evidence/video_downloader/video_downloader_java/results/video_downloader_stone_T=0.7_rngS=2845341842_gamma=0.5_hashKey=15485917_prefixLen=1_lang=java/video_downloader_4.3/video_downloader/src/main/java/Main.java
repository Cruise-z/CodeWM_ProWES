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
            // Check for collision and adjust if necessary
            if (tasks.stream().anyMatch(t -> t.getOutputName().equals(outputName))) {
                outputName = incrementFileName(outputName);
                task.setOutputName(outputName);
            }
            tasks.add(task);
            return task;
        }

        private String safeNormalizeName(String name, Format format) {
            String safeName = name.toLowerCase(Locale.ROOT)
                    .replaceAll("[^a-z0-9._-]", "_")
                    .replace(".", "_")
                    .concat("." + format.name().toLowerCase(Locale.ROOT));
            return safeName;
        }

        private String incrementFileName(String baseName) {
            String[] parts = baseName.split("\\.");
            String namePart = parts[0];
            String extension = (parts.length > 1) ? parts[parts.length - 1] : "";
            int counter = 0;
            String increment = "_";

            while (true) {
                String candidateName = namePart + increment + counter + "." + extension;
                if (tasks.stream().noneMatch(t -> t.getOutputName().equalsIgnoreCase(candidateName))) {
                    return candidateName;
                }
                counter++;
            }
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
                return;
            }

            Task task = tasks.get(activeIndex);

            if (task.getStatus() == TaskStatus.CANCELED) {
                activeIndex = -1;
                return;
            }

            if (task.getProgress() < 100) {
                int newProgress = task.getProgress() + 25;
                newProgress = (newProgress > 100) ? 100 : newProgress;
                task.setProgress(newProgress);
                if (newProgress == 100) {
                    task.setStatus(TaskStatus.COMPLETED);
                    activeIndex = -1;
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (tasks.get(activeIndex) == task) {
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