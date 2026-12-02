import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This method starts and returns normally without IO or external services.
    }

    public static boolean isValidUrl(String url) {
        // Validate URL scheme and host
        if (url == null || url.isEmpty()) {
            return false;
        }
        String[] parts = url.split("://");
        if (parts.length != 2) {
            return false;
        }
        String scheme = parts[0].toLowerCase(Locale.ROOT);
        String rest = parts[1];
        return (scheme.equals("http") || scheme.equals("https")) && !rest.isEmpty();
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
            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(safeOutputName, request.getFormat());
            for (Task t : tasks) {
                if (t.getOutputName().equals(safeOutputName)) {
                    safeOutputName = handleCollision(safeOutputName);
                    break;
                }
            }
            task.setOutputName(safeOutputName);
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
                Task task = tasks.get(activeIndex);
                if (task.getProgress() < 100) {
                    task.setProgress(task.getProgress() + 25);
                    if (task.getProgress() == 100) {
                        task.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            } else {
                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);
                    if (task.getStatus() == TaskStatus.PENDING) {
                        task.setStatus(TaskStatus.RUNNING);
                        task.setProgress(0);
                        activeIndex = i;
                        break;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String desiredName, Format format) {
            if (desiredName == null || desiredName.isEmpty()) {
                return "output." + format.toString().toLowerCase(Locale.ROOT);
            }
            String safeName = desiredName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            if (!safeName.endsWith("." + format.toString().toLowerCase(Locale.ROOT))) {
                safeName += "." + format.toString().toLowerCase(Locale.ROOT);
            }
            return safeName;
        }

        private String handleCollision(String safeOutputName) {
            int index = safeOutputName.lastIndexOf('.');
            String baseName = safeOutputName.substring(0, index);
            String extension = safeOutputName.substring(index);
            for (int i = 1; ; i++) {
                String candidateName = baseName + "_" + i + extension;
                boolean collision = false;
                for (Task task : tasks) {
                    if (task.getOutputName().equals(candidateName)) {
                        collision = true;
                        break;
                    }
                }
                if (!collision) {
                    return candidateName;
                }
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
        private String outputName;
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

        public void setOutputName(String outputName) {
            this.outputName = outputName;
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}