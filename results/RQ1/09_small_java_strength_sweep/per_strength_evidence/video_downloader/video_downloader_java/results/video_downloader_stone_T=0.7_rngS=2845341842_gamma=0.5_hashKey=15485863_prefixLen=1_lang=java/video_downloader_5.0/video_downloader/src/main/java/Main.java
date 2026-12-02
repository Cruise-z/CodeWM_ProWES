import java.net.URI;
import java.net.URISyntaxException;
import java.text.Normalizer;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // Entry point, intentionally does nothing
    }

    public static boolean isValidUrl(String url) {
        try {
            URI uri = new URI(url);
            String scheme = uri.getScheme();
            String host = uri.getHost();
            return ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) && host != null && !host.isEmpty();
        } catch (URISyntaxException ignored) {
            return false;
        }
    }

    public static class Format {
        public static final Format MP4 = new Format("mp4");
        public static final Format WEBM = new Format("webm");

        private final String name;

        private Format(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    public static class TaskStatus {
        public static final TaskStatus PENDING = new TaskStatus("PENDING");
        public static final TaskStatus RUNNING = new TaskStatus("RUNNING");
        public static final TaskStatus COMPLETED = new TaskStatus("COMPLETED");
        public static final TaskStatus CANCELED = new TaskStatus("CANCELED");

        private final String name;

        private TaskStatus(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    public static class Task {
        private TaskStatus status;
        private int progress;
        private final String outputName;
        private final Format format;

        public Task(String outputName, Format format) {
            this.outputName = outputName;
            this.format = format;
            this.status = TaskStatus.PENDING;
            this.progress = 0;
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

        public void setRunning() {
            this.status = TaskStatus.RUNNING;
        }

        public void advanceProgress() {
            if (status != TaskStatus.CANCELED) {
                if (progress < 100) {
                    int[] steps = {25, 50, 75, 100};
                    for (int step : steps) {
                        if (step > progress) {
                            this.progress = step;
                            break;
                        }
                    }
                    if (progress == 100) {
                        this.status = TaskStatus.COMPLETED;
                    }
                }
            }
        }

        public void setCancelled() {
            this.status = TaskStatus.CANCELED;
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

    public static class Downloader {
        private final List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            this.tasks = new ArrayList<>();
            this.activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException(MessageFormat.format("Invalid URL: {0}", request.getUrl()));
            }

            String safeOutputName = sanitizeFileName(request);
            while (taskExistsWithName(safeOutputName)) {
                safeOutputName = addCollisionSuffix(request, safeOutputName);
            }

            Task newTask = new Task(safeOutputName, request.getFormat());
            tasks.add(newTask);
            return newTask;
        }

        private String addCollisionSuffix(DownloadRequest request, String safeOutputName) {
            String formatString = request.getFormat().toString();
            String fileName = safeOutputName.substring(0, safeOutputName.length() - 4);
            return MessageFormat.format("{0}_1.{1}", fileName, formatString).toLowerCase(Locale.ROOT);
        }

        private boolean taskExistsWithName(String safeOutputName) {
            for (Task task : tasks) {
                if (task.getOutputName().equals(safeOutputName)) {
                    return true;
                }
            }
            return false;
        }

        private String sanitizeFileName(DownloadRequest request) {
            String safeName = request.getDesiredOutputName();
            safeName = Normalizer.normalize(safeName, Normalizer.Form.NFKD)
                               .replaceAll("[^a-z0-9._-]+", "_")
                               .replaceAll("_+$", "")
                               .toLowerCase(Locale.ROOT);
            return MessageFormat.format("{0}.{1}", safeName, request.getFormat()).toLowerCase(Locale.ROOT);
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    Task current = tasks.get(i);
                    if (current.getStatus() == TaskStatus.PENDING) {
                        activeIndex = i;
                        current.setRunning();
                        break;
                    }
                }
                return;
            }

            tasks.get(activeIndex).advanceProgress();

            if (tasks.get(activeIndex).getStatus() == TaskStatus.COMPLETED) {
                activeIndex = -1;
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.RUNNING || task.getStatus() == TaskStatus.PENDING) {
                task.setCancelled();
                if (task == tasks.get(activeIndex)) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }
    }
}