import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        // No operation needed, as per API Contract A01
    }

    public static boolean isValidUrl(String url) {
        // URL validation logic, as per API Contract A10
        Pattern pattern = Pattern.compile("^(http|https):\\/\\/(?!$)[^\\s]+(?:\\/[^\\s]*)?$");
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
                throw new IllegalArgumentException("Invalid URL: " + request.getUrl());
            }
            String outputName = generateSafeOutputName(request);
            Task task = new Task(outputName, request.getFormat());
            tasks.add(task);
            return task;
        }

        private String generateSafeOutputName(DownloadRequest request) {
            String desiredOutputName = request.getDesiredOutputName().toLowerCase(Locale.ROOT);
            String extension = request.getFormat().toString().toLowerCase(Locale.ROOT);
            String safeName = desiredOutputName.replaceAll("[^a-z0-9._-]", "_").concat("." + extension);

            int suffix = 0;
            while (true) {
                boolean collision = tasks.stream()
                        .anyMatch(t -> t.getOutputName().equals(safeName));
                if (!collision) {
                    return safeName;
                }
                safeName = desiredOutputName + "_" + (++suffix) + "." + extension;
            }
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

        public void start() {
            this.status = TaskStatus.RUNNING;
            this.progress = 0;
        }

        public void progress() {
            if (this.progress < 100) {
                this.progress += 25;
            }
        }

        public void cancel() {
            this.status = TaskStatus.CANCELED;
        }

        public void complete() {
            this.status = TaskStatus.COMPLETED;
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