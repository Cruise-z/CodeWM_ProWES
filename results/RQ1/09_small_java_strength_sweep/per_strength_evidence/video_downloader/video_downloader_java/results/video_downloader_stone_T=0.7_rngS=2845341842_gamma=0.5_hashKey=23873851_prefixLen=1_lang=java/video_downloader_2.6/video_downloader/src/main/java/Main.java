import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        // No operation needed, as per the specification
    }

    public static boolean isValidUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        Pattern pattern = Pattern.compile("^(http|https):\\/\\/(?!$)([^\\s]+)(\\/[^\\s]*)?$");
        return pattern.matcher(url).matches();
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

            String outputName = normalizeOutputName(request);
            Task task = new Task(outputName, request.getFormat());
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        activeIndex = i;
                        tasks.get(activeIndex).start();
                        break;
                    }
                }
            } else {
                Task task = tasks.get(activeIndex);
                if (task.getStatus() == TaskStatus.RUNNING) {
                    task.progress();
                    if (task.getProgress() == 100) {
                        task.complete();
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.cancel();
                if (activeIndex >= 0 && tasks.get(activeIndex) == task) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(DownloadRequest request) {
            String desiredOutputName = request.getDesiredOutputName().toLowerCase(Locale.ROOT);
            desiredOutputName = desiredOutputName.replaceAll("[^a-z0-9._-]", "_");

            String extension = request.getFormat().toString().toLowerCase(Locale.ROOT);
            String baseName = desiredOutputName.replaceAll("\\.[^.]*$", ""); // remove existing extension
            String fullName = baseName + "." + extension;

            int suffix = 0;
            while (true) {
                boolean collision = false;
                for (Task otherTask : tasks) {
                    if (otherTask.getOutputName().equals(fullName)) {
                        collision = true;
                        break;
                    }
                }
                if (!collision) {
                    return fullName;
                }
                suffix++;
                fullName = baseName + "_" + suffix + "." + extension;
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
        private final String outputName;
        private final Format format;

        public Task(String outputName, Format format) {
            this.status = TaskStatus.PENDING;
            this.progress = 0;
            this.outputName = outputName;
            this.format = format;
        }

        public void start() {
            this.status = TaskStatus.RUNNING;
            this.progress = 0;
        }

        public void progress() {
            if (this.status != TaskStatus.CANCELED) {
                this.progress += 25;
                if (this.progress > 100) {
                    this.progress = 100;
                }
            }
        }

        public void complete() {
            this.status = TaskStatus.COMPLETED;
        }

        public void cancel() {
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
}