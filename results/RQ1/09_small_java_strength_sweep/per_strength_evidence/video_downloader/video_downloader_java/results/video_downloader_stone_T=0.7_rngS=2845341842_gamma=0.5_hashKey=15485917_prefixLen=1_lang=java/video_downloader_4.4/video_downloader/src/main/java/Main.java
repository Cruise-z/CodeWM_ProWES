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

            // Check for collision and adjust filename if necessary
            int suffix = 0;
            boolean collision;
            do {
                collision = false;
                for (Task t : tasks) {
                    if (t.getOutputName().equalsIgnoreCase(outputName)) {
                        suffix++;
                        outputName = safeNormalizeName(request.getDesiredOutputName(), request.getFormat())
                                .replace("." + request.getFormat().toString().toLowerCase(Locale.ROOT),
                                         "_" + suffix + "." + request.getFormat().toString().toLowerCase(Locale.ROOT));
                        task.setOutputName(outputName);
                        collision = true;
                        break;
                    }
                }
            } while (collision);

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
                        return;
                    }
                }
            } else {
                Task task = tasks.get(activeIndex);
                if (task.getStatus() == TaskStatus.RUNNING) {
                    int progress = task.getProgress() + 25;
                    if (progress > 100) {
                        progress = 100;
                    }
                    task.setProgress(progress);
                    if (progress == 100) {
                        task.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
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
        private String outputName;
        private Format format;
        private int progress;
        private TaskStatus status;

        public Task(String outputName, Format format) {
            this.outputName = outputName;
            this.format = format;
            this.progress = 0;
            this.status = TaskStatus.PENDING;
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

        public int getProgress() {
            return progress;
        }

        public void setProgress(int progress) {
            this.progress = progress;
        }

        public TaskStatus getStatus() {
            return status;
        }

        public void setStatus(TaskStatus status) {
            this.status = status;
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    private static String safeNormalizeName(String desiredOutputName, Format format) {
        if (desiredOutputName == null || desiredOutputName.isEmpty()) {
            return "default." + format.toString().toLowerCase(Locale.ROOT);
        }
        String safeName = desiredOutputName.replaceAll("[^a-z0-9._-]", "_")
                                           .toLowerCase(Locale.ROOT);

        return safeName.endsWith(format.toString().toLowerCase(Locale.ROOT))
                ? safeName
                : safeName + "." + format.toString().toLowerCase(Locale.ROOT);
    }
}