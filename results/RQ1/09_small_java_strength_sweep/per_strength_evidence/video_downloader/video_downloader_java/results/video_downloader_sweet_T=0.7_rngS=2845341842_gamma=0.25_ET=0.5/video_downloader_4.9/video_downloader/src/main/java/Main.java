
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This entry point exists to ensure that the main method adheres to the expected form,
        // but there is no additional work to perform in this scenario.
    }

    public static boolean isValidUrl(String url) {
        // URL validation checks for http and https schemes with a non-empty host component.
        String httpRegex = "^(http|https)://[a-zA-Z0-9.-]+(/[a-zA-Z0-9._@:\\-~!$&'()*+,;=]*)?$";
        return url.matches(httpRegex);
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

            String safeFileName = safeFileName(request.getDesiredOutputName(), request.getFormat().name().toLowerCase(Locale.ROOT));
            Task task = new Task(Main.TaskStatus.PENDING, safeFileName, request.getFormat(), 0);
            for (Task existingTask : tasks) {
                if (existingTask.getOutputName().equals(safeFileName)) {
                    String suffix = "_1." + request.getFormat().name().toLowerCase(Locale.ROOT);
                    String suffixFileName = safeFileName.replace("." + request.getFormat().name().toLowerCase(Locale.ROOT), suffix);
                    task.outputName = suffixFileName;
                    break;
                }
            }
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() != Main.TaskStatus.CANCELED) {
                Task runningTask = tasks.get(activeIndex);
                if (runningTask.getStatus() == Main.TaskStatus.RUNNING) {
                    if (runningTask.getProgress() < 100) {
                        runningTask.progress += 25;
                    }
                    if (runningTask.getProgress() >= 100) {
                        runningTask.status = Main.TaskStatus.COMPLETED;
                        activeIndex = -1;
                    }
                }
            } else {
                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);
                    if (task.getStatus() == Main.TaskStatus.PENDING) {
                        task.status = Main.TaskStatus.RUNNING;
                        activeIndex = i;
                        return;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == Main.TaskStatus.PENDING || task.getStatus() == Main.TaskStatus.RUNNING) {
                task.status = Main.TaskStatus.CANCELED;
                return true;
            }
            return false;
        }

        private String safeFileName(String desired, String extension) {
            StringBuilder safe = new StringBuilder();
            for (char c : desired.toLowerCase(Locale.ROOT).toCharArray()) {
                if (((c >= 'a' && c <= 'z') || (c >= '0' && c <= '9') || c == '.' || c == '_' || c == '-' || c == '!')) {
                    safe.append(c);
                } else {
                    safe.append('_');
                }
            }
            String safeFileName = safe.toString().replaceAll("_+", "_"); // Replace repeated underscores with one underscore.
            if (!safeFileName.endsWith("." + extension)) {
                safeFileName += "." + extension;
            }
            return safeFileName;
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

        public Task(TaskStatus status, String outputName, Format format, int progress) {
            this.status = status;
            this.outputName = outputName;
            this.format = format;
            this.progress = progress;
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
        MP4,
        WEBM
    }

    public enum TaskStatus {
        PENDING,
        RUNNING,
        COMPLETED,
        CANCELED
    }
}