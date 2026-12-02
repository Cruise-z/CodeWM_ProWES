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
                    if (tasks.get(i).getStatus() == Task.TaskStatus.PENDING) {
                        activeIndex = i;
                        tasks.get(activeIndex).start();
                        break;
                    }
                }
            } else {
                Task task = tasks.get(activeIndex);
                if (task.getStatus() == Task.TaskStatus.RUNNING) {
                    int newProgress = Math.min(task.getProgress() + 25, 100);
                    if (newProgress == 100) {
                        task.setProgress(newProgress);
                        task.setStatus(Task.TaskStatus.COMPLETED);
                        activeIndex = -1;
                    } else {
                        task.setProgress(newProgress);
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus().equals(Task.TaskStatus.PENDING) || task.getStatus().equals(Task.TaskStatus.RUNNING)) {
                task.cancel();
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                    tasks.remove(activeIndex);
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
        private final String desiredOutputName;
        private final Format format;

        public DownloadRequest(String url, Format format, String desiredOutputName) {
            this.url = url;
            this.format = format;
            this.desiredOutputName = desiredOutputName;
        }

        public String getUrl() {
            return this.url;
        }

        public Format getFormat() {
            return this.format;
        }

        public String getDesiredOutputName() {
            return this.desiredOutputName;
        }
    }

    public static class Task {

        private final String outputName;
        private final Format format;
        private int progress;
        private TaskStatus status;

        public Task(String outputName, Format format) {
            this.outputName = outputName;
            this.progress = 0;
            this.status = TaskStatus.PENDING;
            this.format = format;
        }

        public TaskStatus getStatus() {
            return this.status;
        }

        public int getProgress() {
            return this.progress;
        }

        public String getOutputName() {
            return this.outputName;
        }

        public void setProgress(int progress) {
            this.progress = progress;
        }

        public void setStatus(TaskStatus status) {
            this.status = status;
        }

        public void setOutputName(String outputName) {
            this.outputName = outputName;
        }

        public void cancel() {
            if (this.status == TaskStatus.RUNNING) {
                this.status = TaskStatus.CANCELED;
            }
        }

        public void start() {
            if (this.status == TaskStatus.PENDING) {
                this.status = TaskStatus.RUNNING;
            }
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    private static String generateSafeOutputName(DownloadRequest request) {
        String desiredOutputName = request.getDesiredOutputName().toLowerCase(Locale.ROOT);
        String cleanedOutputName = Normalizer.normalize(desiredOutputName, Normalizer.Form.NFD)
                .replace("[^a-z0-9._-]", "_")
                .replace("__+", "_")
                .replace("_\\.", ".");
        String extension = request.getFormat().toString().toLowerCase(Locale.ROOT);
        int lastIndexOfPeriod = cleanedOutputName.lastIndexOf('.');
        if (lastIndexOfPeriod != -1) {
            return cleanedOutputName.substring(0, lastIndexOfPeriod) + "." + extension;
        } else {
            return cleanedOutputName + "." + extension;
        }
    }
}