import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {}

    public static boolean isValidUrl(String url) {
        String regex = "^https?://[^ ]+$";
        return Pattern.matches(regex, url);
    }

    public static class Downloader {

        private List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            this.tasks = new ArrayList<>();
            this.activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }

            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(normalizedOutputName, request.getFormat());
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex < 0 || tasks.get(activeIndex).getStatus().equals(TaskStatus.CANCELED)) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus().equals(TaskStatus.PENDING)) {
                        tasks.get(i).setProgress(0);
                        tasks.get(i).setStatus(TaskStatus.RUNNING);
                        activeIndex = i;
                        return;
                    }
                }
            } else {
                Task currentTask = tasks.get(activeIndex);
                if (!currentTask.getStatus().equals(TaskStatus.CANCELED)) {
                    currentTask.setProgress(currentTask.getProgress() + 25);
                    if (currentTask.getProgress() >= 100) {
                        currentTask.setProgress(100);
                        currentTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus().equals(TaskStatus.PENDING) || task.getStatus().equals(TaskStatus.RUNNING)) {
                task.setProgress(task.getStatus().equals(TaskStatus.RUNNING) ? task.getProgress() : 0);
                task.setStatus(TaskStatus.CANCELED);
                if (task.equals(tasks.get(activeIndex))) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String name, Format format) {
            String baseName = name.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_").replaceAll("_+", "_").replaceAll("_$", "");
            String ext = "." + format.name().toLowerCase(Locale.ROOT);
            String normalizedName = baseName + ext;

            for (int suffix = 0; ; suffix++) {
                boolean isDuplicate = tasks.stream()
                    .anyMatch(t -> t.getOutputName().equals(normalizedName));

                if (!isDuplicate) break;

                if (suffix > 0) baseName = baseName.replaceAll("_(\\d+)$", "_" + suffix);
                if (suffix >= 1) baseName = baseName.substring(0, baseName.length() - ("_" + (suffix)).length()) + "_" + suffix;
                if (suffix >= 0) baseName = baseName + "_" + (suffix + 1);

                if (!baseName.matches("[a-zA-Z0-9_-]*$")) {
                    throw new IllegalStateException("Normalization failed: name too long");
                }

                normalizedName = baseName + ext;
            }

            return normalizedName;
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
        private TaskStatus status;
        private int progress;
        private final String outputName;
        private final Format format;

        public Task(String outputName, Format format) {
            this.outputName = outputName;
            this.format = format;
            this.progress = 0;
            this.status = TaskStatus.PENDING;
        }

        public TaskStatus getStatus() { return status; }

        public int getProgress() { return progress; }

        public String getOutputName() { return outputName; }

        public Format getFormat() { return format; }

        public void setProgress(int progress) { this.progress = Math.min(100, Math.max(0, progress)); }

        public void setStatus(TaskStatus status) { this.status = status; }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}