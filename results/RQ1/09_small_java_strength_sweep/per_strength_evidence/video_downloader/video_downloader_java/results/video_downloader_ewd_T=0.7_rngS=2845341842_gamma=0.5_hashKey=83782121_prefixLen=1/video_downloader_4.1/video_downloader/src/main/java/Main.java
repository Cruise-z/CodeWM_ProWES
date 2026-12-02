import java.util.*;
import java.util.regex.*;

public class Main {

    public static void main(String[] args) {
        // Starts and returns normally without IO or external services
    }

    public static boolean isValidUrl(String url) {
        if (url == null) {
            return false;
        }
        String regex = "https?://[a-zA-Z0-9-]+(\\.[a-zA-Z0-9-]+)+(/.*)?";
        Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(url);
        return matcher.find();
    }

    public static class Downloader {
        private List<Task> tasks = new ArrayList<>();
        private Optional<Integer> activeIndex = Optional.empty();

        public Downloader() {}

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }
            String normalizedName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            if (isDuplicateName(normalizedName)) {
                normalizedName += "_1";
            }
            Task newTask = new Task(normalizedName, request.getFormat());
            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (!activeIndex.isPresent() && findFirstPendingIndex().isPresent()) {
                activeIndex = findFirstPendingIndex();
                tasks.get(activeIndex.get()).setStatus(TaskStatus.RUNNING);
            } else if (activeIndex.isPresent() && tasks.get(activeIndex.get()).getStatus() != TaskStatus.CANCELED &&
                    tasks.get(activeIndex.get()).getProgress() < 100) {
                tasks.get(activeIndex.get()).incrementProgress();
                if (tasks.get(activeIndex.get()).getProgress() >= 100) {
                    tasks.get(activeIndex.get()).setStatus(TaskStatus.COMPLETED);
                    activeIndex = Optional.empty();
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (activeIndex.isPresent() && tasks.get(activeIndex.get()) == task) {
                    task.setProgress(100); // freeze progress if running
                    activeIndex = Optional.empty();
                }
                return true;
            }
            return false;
        }

        private Optional<Integer> findFirstPendingIndex() {
            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                    return Optional.of(i);
                }
            }
            return Optional.empty();
        }

        private boolean isDuplicateName(String normalizedName) {
            for (Task task : tasks) {
                if (task.getOutputName().equals(normalizedName)) {
                    return true;
                }
            }
            return false;
        }
    }

    public static class DownloadRequest {
        private String url;
        private Format format;
        private String desiredOutputName;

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
        public enum Format {
            MP4, WEBM
        }

        public enum TaskStatus {
            PENDING, RUNNING, COMPLETED, CANCELED
        }

        private String outputName;
        private Format format;
        private TaskStatus status;
        private int progress;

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

        public void setStatus(TaskStatus status) {
            this.status = status;
        }

        public void setProgress(int progress) {
            this.progress = progress;
        }

        public void incrementProgress() {
            if (progress < 100) {
                this.progress = Math.min(progress + 25, 100);
            }
        }
    }

    private static String normalizeOutputName(String name, Format format) {
        if (name == null) {
            return "";
        }
        String cleanedName = name.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
        return cleanedName + "." + format.name().toLowerCase();
    }
}