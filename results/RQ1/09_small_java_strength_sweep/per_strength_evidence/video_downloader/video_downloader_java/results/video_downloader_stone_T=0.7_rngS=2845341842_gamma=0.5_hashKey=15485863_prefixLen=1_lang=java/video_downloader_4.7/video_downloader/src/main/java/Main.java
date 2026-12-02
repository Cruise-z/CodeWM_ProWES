import java.net.URI;
import java.net.URISyntaxException;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        // Entry point, starts and exits without IO
    }

    public static boolean isValidUrl(String url) {
        try {
            URI uri = new URI(url);
            return ("http".equalsIgnoreCase(uri.getScheme()) || "https".equalsIgnoreCase(uri.getScheme()))
                    && uri.getHost() != null && !uri.getHost().isEmpty();
        } catch (URISyntaxException ignored) {
            return false;
        }
    }

    public static class Format {
        public static final Format MP4 = new Format("mp4");
        public static final Format WEBM = new Format("webm");

        private final String format;

        private Format(String format) {
            this.format = format;
        }

        public String toString() {
            return format;
        }
    }

    public static class TaskStatus {
        public static final TaskStatus PENDING = new TaskStatus("PENDING");
        public static final TaskStatus RUNNING = new TaskStatus("RUNNING");
        public static final TaskStatus COMPLETED = new TaskStatus("COMPLETED");
        public static final TaskStatus CANCELED = new TaskStatus("CANCELED");

        private final String status;

        private TaskStatus(String status) {
            this.status = status;
        }

        public String toString() {
            return status;
        }
    }

    public static class Task {
        private TaskStatus status;
        private int progress;
        private final String outputName;
        private final Format format;

        public Task(Format format, String outputName) {
            this.format = format;
            this.outputName = outputName;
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

        void updateStatus(TaskStatus status) {
            this.status = status;
        }

        void updateProgress(int progress) {
            this.progress = progress;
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
                throw new IllegalArgumentException("Invalid URL: " + request.getUrl());
            }

            String safeOutputName = normalizeOutputName(request);
            Task newTask = new Task(request.getFormat(), safeOutputName);

            for (int i = 0; i < tasks.size(); i++) {
                if (safeOutputName.equals(tasks.get(i).getOutputName())) {
                    safeOutputName += "_1";
                    newTask = new Task(request.getFormat(), safeOutputName);
                }
            }

            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (TaskStatus.PENDING == tasks.get(i).getStatus()) {
                        tasks.get(i).updateStatus(TaskStatus.RUNNING);
                        tasks.get(i).updateProgress(0);
                        activeIndex = i;
                        break;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (TaskStatus.RUNNING == activeTask.getStatus()) {
                    int progress = activeTask.getProgress() + 25;
                    if (progress >= 100) {
                        progress = 100;
                        activeTask.updateStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                    activeTask.updateProgress(progress);
                }
            }
        }

        public boolean cancel(Task task) {
            if (TaskStatus.RUNNING == task.getStatus() || TaskStatus.PENDING == task.getStatus()) {
                task.updateStatus(TaskStatus.CANCELED);
                if (task == tasks.get(activeIndex)) {
                    task.updateProgress(task.getProgress());
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(DownloadRequest request) {
            String name = request.getDesiredOutputName();
            name = name.replace(".", "").replaceLast(Pattern.quote("." + request.getFormat()), "").toLowerCase(Locale.ROOT);
            name = Normalizer.normalize(name, Form.NFD)
                            .replaceAll("[^a-z0-9._-]+", "_")
                            .replaceAll("_+$", "")
                            + "_" + request.getFormat();
            return name.toLowerCase(Locale.ROOT).replaceAll("_+$", "");
        }
    }
}