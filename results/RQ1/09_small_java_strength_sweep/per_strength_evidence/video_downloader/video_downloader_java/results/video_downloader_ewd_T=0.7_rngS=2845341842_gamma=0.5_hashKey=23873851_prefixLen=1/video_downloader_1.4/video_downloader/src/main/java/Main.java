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
            int suffixCounter = 0;
            String baseName = safeName.substring(0, safeName.lastIndexOf('.'));
            String extension = safeName.substring(safeName.lastIndexOf('.'));
            String candidateName = safeName;

            while (taskExists(candidateName)) {
                candidateName = baseName + "_" + (++suffixCounter) + extension;
            }

            newTask.outputName = candidateName;
            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).status == TaskStatus.PENDING) {
                        activeIndex = i;
                        tasks.get(activeIndex).status = TaskStatus.RUNNING;
                        tasks.get(activeIndex).progress = 0;
                        break;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.status == TaskStatus.RUNNING) {
                    if (activeTask.progress < 100) {
                        activeTask.progress += 25;
                        if (activeTask.progress > 100) {
                            activeTask.progress = 100;
                        }
                    }
                    if (activeTask.progress == 100) {
                        activeTask.status = TaskStatus.COMPLETED;
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.status == TaskStatus.PENDING || task.status == TaskStatus.RUNNING) {
                task.status = TaskStatus.CANCELED;
                return true;
            }
            return false;
        }

        private boolean taskExists(String name) {
            for (Task task : tasks) {
                if (task.outputName.equals(name)) {
                    return true;
                }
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
        public enum TaskStatus {
            PENDING, RUNNING, COMPLETED, CANCELED
        }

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

    private static String normalizeOutputName(String name, Format format) {
        String safeName = name.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
        String extension = format.name().toLowerCase(Locale.ROOT);
        if (!safeName.endsWith("." + extension)) {
            safeName += "." + extension;
        }
        return safeName;
    }
}