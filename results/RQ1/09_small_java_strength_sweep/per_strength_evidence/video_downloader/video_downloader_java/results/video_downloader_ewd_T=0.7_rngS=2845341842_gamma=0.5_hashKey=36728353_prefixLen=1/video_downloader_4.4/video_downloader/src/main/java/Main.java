import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {}

    public static boolean isValidUrl(String url) {
        if (!url.matches("(http|https)://[^ ]+")) {
            return false;
        }
        String host = url.split("://")[1].split("/")[0];
        return !host.isEmpty();
    }

    public static class Downloader {

        private List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            tasks = new ArrayList<>();
            activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }
            String outputName = safeNormalize(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(request.getUrl(), request.getFormat(), outputName);
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1 && !isTaskRunning()) {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == Task.TaskStatus.CANCELED) {
                    return;
                }
                if (activeTask.progress == 0) {
                    activeTask.setStatus(Task.TaskStatus.RUNNING);
                }
                if (activeTask.progress == 100) {
                    activeTask.setStatus(Task.TaskStatus.COMPLETED);
                    activeIndex = -1;
                } else {
                    activeTask.progress += 25;
                }
            } else if (!hasPendingTasks()) {
                return;
            } else {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == Task.TaskStatus.PENDING) {
                        activeIndex = i;
                        return;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == Task.TaskStatus.PENDING || task.getStatus() == Task.TaskStatus.RUNNING) {
                task.setStatus(Task.TaskStatus.CANCELED);
                if (task.getProgress() > 0) {
                    return true; // Progress remains frozen at the point where it was cancelled
                }
            }
            return false;
        }

        private boolean isTaskRunning() {
            if (activeIndex == -1) return false;
            Task activeTask = tasks.get(activeIndex);
            return activeTask.getStatus() == Task.TaskStatus.RUNNING;
        }

        private boolean hasPendingTasks() {
            for (Task task : tasks) {
                if (task.getStatus() == Task.TaskStatus.PENDING) return true;
            }
            return false;
        }

        private String safeNormalize(String name, Main.Format format) {
            String normalized = Normalizer.normalize(name, Normalizer.Form.NFD)
                    .toLowerCase(Locale.ROOT)
                    .replaceAll("[^a-z0-9._-]", "_");

            String baseExtension = "." + format.toString().toLowerCase(Locale.ROOT);
            if (!normalized.endsWith(baseExtension)) {
                if (!normalized.contains(baseExtension)) {
                    normalized += baseExtension;
                }
            } else {
                baseExtension = "";
            }

            String baseName = normalized.substring(0, normalized.length() - baseExtension.length());
            String finalName = baseName + baseExtension;
            for (int suffix = 0; suffix < tasks.size(); suffix++) {
                if (!finalName.equals(tasks.get(suffix).getOutputName())) {
                    continue;
                }
                finalName = String.format("%s_%d%s", baseName, suffix + 1, baseExtension);
            }
            return finalName;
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

        public String getUrl() { return url; }

        public Format getFormat() { return format; }

        public String getDesiredOutputName() { return desiredOutputName; }
    }

    public static class Task {
        private final String url;
        private final Format format;
        private final String outputName;
        private TaskStatus status;
        private int progress;

        public Task(String url, Format format, String outputName) {
            this.url = url;
            this.format = format;
            this.outputName = outputName;
            this.status = TaskStatus.PENDING;
            this.progress = 0;
        }

        public String getUrl() { return url; }

        public Format getFormat() { return format; }

        public String getOutputName() { return outputName; }

        public TaskStatus getStatus() { return status; }

        public int getProgress() { return progress; }

        public void setStatus(TaskStatus newStatus) { this.status = newStatus; }

    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}