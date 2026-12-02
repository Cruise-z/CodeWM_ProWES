import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        // No IO or external service usage
    }

    public static boolean isValidUrl(String url) {
        Pattern urlPattern = Pattern.compile("^(http|https):\\/\\/(?!$)[^\\s]+");
        return urlPattern.matcher(url).matches();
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

            String safeName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task newTask = new Task(safeName, request.getFormat());

            // Handle naming collisions
            int suffix = 1;
            while (taskExistsWithOutputName(newTask.getOutputName())) {
                newTask.outputName = insertSuffixBeforeExtension(newTask.getOutputName(), suffix++);
            }

            tasks.add(newTask);
            return newTask;
        }

        private boolean taskExistsWithOutputName(String outputName) {
            for (Task task : tasks) {
                if (task.getOutputName().equals(outputName)) {
                    return true;
                }
            }
            return false;
        }

        private String insertSuffixBeforeExtension(String name, int suffix) {
            int dotIndex = name.lastIndexOf('.');
            if (dotIndex == -1) {
                return name + "_" + suffix;
            } else {
                String baseName = name.substring(0, dotIndex);
                String extension = name.substring(dotIndex);
                return baseName + "_" + suffix + extension;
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
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    activeTask.progress += 25;
                    if (activeTask.progress >= 100) {
                        activeTask.progress = 100;
                        activeTask.status = TaskStatus.COMPLETED;
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.status = TaskStatus.CANCELED;
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                    activeIndex = -1; // Clear active task if canceled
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

        private TaskStatus status;
        private int progress;
        private String outputName;
        private Format format;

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

    private static String normalizeOutputName(String desiredOutputName, Format format) {
        String safeName = desiredOutputName.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9._-]", "_")
                .replaceAll("\\.+$", ""); // Remove trailing dots if any
        return safeName + "." + format.name().toLowerCase(Locale.ROOT);
    }
}