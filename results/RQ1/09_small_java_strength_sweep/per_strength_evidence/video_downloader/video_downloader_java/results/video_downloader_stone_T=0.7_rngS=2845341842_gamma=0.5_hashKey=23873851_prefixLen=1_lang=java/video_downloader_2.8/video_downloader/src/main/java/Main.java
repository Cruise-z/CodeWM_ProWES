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
            String safeName = desiredOutputName.replaceAll("[^a-z0-9._-]", "_") + "." + extension;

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
                        tasks.get(i).start();
                        activeIndex = i;
                        break;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() != TaskStatus.RUNNING || activeTask.getStatus() == TaskStatus.CANCELED) {
                    activeIndex = -1;
                    tick();
                } else {
                    activeTask.progress();
                    if (activeTask.getProgress() == 100) {
                        activeTask.complete();
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.cancel();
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

        public void start() {
            if (status == TaskStatus.PENDING) {
                status = TaskStatus.RUNNING;
            }
        }

        public void progress() {
            if (status == TaskStatus.RUNNING) {
                progress = Math.min(progress + 25, 100);
            }
        }

        public void complete() {
            if (status == TaskStatus.RUNNING && progress == 100) {
                status = TaskStatus.COMPLETED;
            }
        }

        public void cancel() {
            if (status == TaskStatus.PENDING || status == TaskStatus.RUNNING) {
                status = TaskStatus.CANCELED;
            }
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