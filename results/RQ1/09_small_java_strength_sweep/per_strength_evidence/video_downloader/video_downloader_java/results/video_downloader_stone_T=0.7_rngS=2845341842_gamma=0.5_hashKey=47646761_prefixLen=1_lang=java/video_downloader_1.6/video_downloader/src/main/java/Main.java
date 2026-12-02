import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        // Entry point, does nothing except returning normally
    }

    public static boolean isValidUrl(String url) {
        Pattern pattern = Pattern.compile("^(http|https):\\/\\/(?!$)[^\\s]+");
        Matcher matcher = pattern.matcher(url);
        return matcher.matches();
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

            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(TaskStatus.PENDING, safeOutputName, request.getFormat());

            // Handle naming collisions
            for (int i = 1; ; i++) {
                boolean collision = false;
                for (Task t : tasks) {
                    if (t.getOutputName().equals(task.getOutputName())) {
                        collision = true;
                        break;
                    }
                }
                if (!collision) {
                    break;
                }
                task.outputName = insertCollisionSuffix(task.outputName);
            }

            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).status == TaskStatus.RUNNING) {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.progress < 100) {
                    activeTask.progress += 25;
                } else {
                    activeTask.status = TaskStatus.COMPLETED;
                    activeIndex = -1;
                }
            } else {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).status == TaskStatus.PENDING) {
                        tasks.get(i).status = TaskStatus.RUNNING;
                        activeIndex = i;
                        break;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.status == TaskStatus.PENDING || task.status == TaskStatus.RUNNING) {
                task.status = TaskStatus.CANCELED;
                if (activeIndex == tasks.indexOf(task)) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String desiredName, Format format) {
            String name = desiredName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            String extension = format.toString().toLowerCase(Locale.ROOT);
            int dotIndex = name.lastIndexOf('.');
            if (dotIndex != -1) {
                name = name.substring(0, dotIndex);
            }
            return name + "." + extension;
        }

        private String insertCollisionSuffix(String name) {
            int dotIndex = name.lastIndexOf('.');
            String baseName = name.substring(0, dotIndex);
            String extension = name.substring(dotIndex);
            return baseName + "_1" + extension;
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

        public Task(TaskStatus status, String outputName, Format format) {
            this.status = status;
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