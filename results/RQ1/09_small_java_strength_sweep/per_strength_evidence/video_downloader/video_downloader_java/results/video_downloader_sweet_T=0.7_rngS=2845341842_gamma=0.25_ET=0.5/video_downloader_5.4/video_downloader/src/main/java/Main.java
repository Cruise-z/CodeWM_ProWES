
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This entry point exists to ensure that the main method adheres to the expected form,
        // but there is no additional work to perform in this scenario.
    }

    public static boolean isValidUrl(String url) {
        // URL validation accepts only http/https with nonempty host.
        return url.matches("^(http|https)://[a-zA-Z0-9.-]+(?:[a-zA-Z0-9.-]*[a-zA-Z0-9])?(?::\\d+)?(/.*)?$");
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
            Task task = new Task(normalizedOutputName, request.getFormat());
            for (Task existingTask : tasks) {
                if (existingTask.getOutputName().equals(normalizedOutputName)) {
                    String suffix = "_1" + "." + request.getFormat().toString().toLowerCase(Locale.ROOT);
                    String suffixOutputName = normalizedOutputName.replace("." + request.getFormat().toString().toLowerCase(Locale.ROOT), suffix);
                    task.outputName = suffixOutputName;
                    break;
                }
            }
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.CANCELED) {
                // If the active task is canceled, we should try to start a new task instead.
                activeIndex = -1;
            }
            if (activeIndex == -1) {
                // No active task, find the first pending task and start it.
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).progress = 0;
                        tasks.get(i).status = TaskStatus.RUNNING;
                        activeIndex = i;
                        return;
                    }
                }
            } else {
                // Increase the progress of the running task.
                Task task = tasks.get(activeIndex);
                if (task.progress < 100) {
                    task.progress += 25;
                    if (task.progress == 100) {
                        task.status = TaskStatus.COMPLETED;
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.status = TaskStatus.CANCELED;
                // If the canceled task was active, we should try to start a new task instead.
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String desiredOutputName, Format format) {
            StringBuilder safeName = new StringBuilder();
            for (char c : desiredOutputName.toCharArray()) {
                if (Character.isLetterOrDigit(c) || c == '.' || c == '_' || c == '-' || c == '.') {
                    safeName.append(c);
                } else {
                    safeName.append('_');
                }
            }
            String nameWithoutExtension = safeName.toString().replaceAll("\\.[^.]+$", ""); // Remove any extension
            return nameWithoutExtension.toLowerCase(Locale.ROOT) + "." + format.toString().toLowerCase(Locale.ROOT);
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