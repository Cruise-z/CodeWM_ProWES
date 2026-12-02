import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // No IO or external services; does not leave persistent state affecting tests.
    }

    public static boolean isValidUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        String regex = "https?://[a-zA-Z0-9.-]+(:[0-9]+)?(/.*)?";
        Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(url);
        return matcher.find();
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
            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task newTask = new Task(normalizedOutputName, request.getFormat());
            for (int i = 0; ; i++) {
                String candidateName = normalizedOutputName;
                if (i > 0) {
                    int extensionStart = candidateName.lastIndexOf('.');
                    String prefix = candidateName.substring(0, extensionStart);
                    String extension = candidateName.substring(extensionStart);
                    candidateName = prefix + "_" + i + extension;
                }
                if (tasks.stream().noneMatch(t -> t.outputName.equals(candidateName))) {
                    newTask.outputName = candidateName;
                    break;
                }
            }
            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex != -1) {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.status == TaskStatus.CANCELED) {
                    // Do nothing, skip this tick
                } else if (activeTask.progress < 100) {
                    activeTask.progress += 25;
                } else {
                    activeTask.status = TaskStatus.COMPLETED;
                    activeIndex = -1;
                }
            } else {
                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);
                    if (task.status == TaskStatus.PENDING) {
                        task.status = TaskStatus.RUNNING;
                        task.progress = 0;
                        activeIndex = i;
                        break;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.status == TaskStatus.PENDING || task.status == TaskStatus.RUNNING) {
                task.status = TaskStatus.CANCELED;
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                    tasks.get(activeIndex).status = TaskStatus.CANCELED;
                    activeIndex = -1; // Reset active index if the active task is canceled
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String desiredName, Format format) {
            if (desiredName == null || desiredName.isEmpty()) {
                return format.name().toLowerCase(Locale.ROOT);
            }
            String cleanedName = desiredName.replaceAll("[^a-z0-9._-]", "_");
            String extension = "." + format.name().toLowerCase(Locale.ROOT);
            if (cleanedName.endsWith(extension)) {
                return cleanedName;
            } else {
                return cleanedName + extension;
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
        private String outputName;
        private final Format format;

        public Task(String outputName, Format format) {
            this.status = TaskStatus.PENDING;
            this.progress = 0;
            this.outputName = outputName;
            this.format = format;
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