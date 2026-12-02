
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This method intentionally left blank to adhere to the requirement of no IO or external services.
    }

    public static boolean isValidUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        String[] schemes = {"http://", "https://"};
        for (String scheme : schemes) {
            if (url.startsWith(scheme)) {
                String remaining = url.substring(scheme.length());
                return !remaining.isEmpty() && remaining.contains("/");
            }
        }
        return false;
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
            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat().toString().toLowerCase(Locale.ROOT));
            Task task = new Task(request, safeOutputName);
            for (Task t : tasks) {
                if (t.getOutputName().equals(safeOutputName)) {
                    safeOutputName = safeOutputName.replaceFirst("\\." + request.getFormat().toString().toLowerCase(Locale.ROOT) + "$", "_1." + request.getFormat().toString().toLowerCase(Locale.ROOT));
                    break;
                }
            }
            task.setOutputName(safeOutputName);
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.CANCELED) {
                activeIndex = -1;
            }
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
                Task task = tasks.get(activeIndex);
                if (task.getProgress() < 100) {
                    task.setProgress(task.getProgress() + 25);
                    if (task.getProgress() == 100) {
                        task.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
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

        public Task(DownloadRequest request, String outputName) {
            this.status = TaskStatus.PENDING;
            this.progress = 0;
            this.outputName = outputName;
            this.format = request.getFormat();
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
            this.progress = progress;
        }

        public String getOutputName() {
            return outputName;
        }

        public void setOutputName(String outputName) {
            this.outputName = outputName;
        }
    }

    public enum Format {
        MP4,
        WEBM
    }

    public enum TaskStatus {
        PENDING,
        RUNNING,
        COMPLETED,
        CANCELED
    }

    private static String normalizeOutputName(String desiredName, String format) {
        String safeName = desiredName.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
        return safeName.endsWith("." + format) ? safeName : safeName + "." + format;
    }
}