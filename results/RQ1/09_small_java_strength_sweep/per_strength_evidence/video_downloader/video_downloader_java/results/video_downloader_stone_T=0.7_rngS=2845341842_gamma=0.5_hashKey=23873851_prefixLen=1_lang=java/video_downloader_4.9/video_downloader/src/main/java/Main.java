import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // No operation needed, as main entry should return immediately without IO or external service usage
    }

    public static boolean isValidUrl(String url) {
        if (url == null || !url.matches("https?://[^\\s]+")) {
            return false;
        }
        String host = url.replaceAll("https?://([^/]+).*", "$1");
        return !host.isEmpty();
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
                throw new IllegalArgumentException("Invalid URL: " + request.getUrl());
            }
            String outputName = generateSafeOutputName(request);
            Task task = new Task(outputName, request.getFormat());
            if (containsDuplicate(outputName)) {
                int suffix = 2;
                while (containsDuplicate(outputName + '_' + suffix + task.getFormat())) {
                    suffix++;
                }
                task.setOutputName(outputName + '_' + suffix + task.getFormat());
            }
            this.tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        activeIndex = i;
                        this.tasks.get(activeIndex).start();
                        break;
                    }
                }
            } else {
                Task task = this.tasks.get(activeIndex);
                if (task.getStatus() != TaskStatus.RUNNING) {
                    throw new IllegalStateException("Active task should be in RUNNING status");
                }
                this.tasks.get(activeIndex).progress();
                if (this.tasks.get(activeIndex).getStatus() == TaskStatus.COMPLETED) {
                    activeIndex = -1;
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.cancel();
                if (activeIndex != -1 && this.tasks.get(activeIndex).equals(task)) {
                    activeIndex = -1;
                    // A new task should be started on next tick if possible
                }
                return true;
            }
            return false;
        }

        private boolean containsDuplicate(String outputName) {
            for (Task task : this.tasks) {
                if (task.getOutputName().equals(outputName)) {
                    return true;
                }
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

        private final String outputName;
        private final Format format;
        private TaskStatus status;
        private int progress;

        public Task(String outputName, Format format) {
            this.outputName = outputName;
            this.format = format;
            this.status = TaskStatus.PENDING;
            this.progress = 0;
        }

        public void setOutputName(String outputName) {
            this.outputName = outputName;
        }

        public void start() {
            if (this.status != TaskStatus.PENDING) {
                throw new IllegalStateException("Only pending task could start");
            }
            this.status = TaskStatus.RUNNING;
            this.progress = 0;
        }

        public void progress() {
            if (this.status != TaskStatus.RUNNING) {
                throw new IllegalStateException("Only running tasks could make progress");
            }
            this.progress += 25;
            if (this.progress >= 100) {
                this.status = TaskStatus.COMPLETED;
            }
        }

        public void cancel() {
            if (this.status != TaskStatus.PENDING && this.status != TaskStatus.RUNNING) {
                throw new IllegalStateException("Only pending and running tasks could be canceled");
            }
            this.status = TaskStatus.CANCELED;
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

    private static String normalizeOutputName(String input) {
        String nfd = Normalizer.normalize(input, Normalizer.Form.NFD);
        String ascii = nfd.replaceAll("[^\\x00-\\x7F]", "_")
                           .replace(" ", "_")
                           .replace("-", "_")
                           .replace("_+", "_")
                           .replace("_\\.", "\\.")
                           .toLowerCase(Locale.ROOT);
        return ascii.replaceAll("[^a-z0-9._-]", "_").replaceAll("_+", "_").strip();
    }

    private static String generateSafeOutputName(DownloadRequest request) {
        String desiredOutputName = request.getDesiredOutputName();
        int dotIndex = desiredOutputName.lastIndexOf('.');
        String namePart = (dotIndex != -1) ? desiredOutputName.substring(0, dotIndex) : desiredOutputName;
        String extension = (request.getFormat() != null) ? request.getFormat().name().toLowerCase(Locale.ROOT) : "";
        String outputFileName = (namePart.isEmpty() ? "default" : namePart) + "." + extension;
        return normalizeOutputName(outputFileName);
    }
}