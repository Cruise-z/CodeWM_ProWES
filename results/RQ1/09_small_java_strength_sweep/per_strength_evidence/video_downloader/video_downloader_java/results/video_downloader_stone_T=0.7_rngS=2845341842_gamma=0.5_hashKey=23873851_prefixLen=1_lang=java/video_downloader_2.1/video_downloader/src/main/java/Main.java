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
            int suffix = 0;
            while (true) {
                boolean collision = false;
                for (Task task : tasks) {
                    if (task.getOutputName().equals(newTask.getOutputName())) {
                        collision = true;
                        break;
                    }
                }
                if (!collision) {
                    break;
                }
                suffix++;
                newTask.outputName = generateCollisionName(safeName, suffix);
            }

            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
                tasks.get(activeIndex).progress += 25;
                if (tasks.get(activeIndex).progress >= 100) {
                    tasks.get(activeIndex).status = TaskStatus.COMPLETED;
                    activeIndex = -1;
                }
            } else {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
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

        private String normalizeOutputName(String desiredOutputName, Format format) {
            String name = desiredOutputName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            int dotIndex = name.lastIndexOf('.');
            if (dotIndex != -1) {
                name = name.substring(0, dotIndex);
            }
            return name + "." + format.name().toLowerCase(Locale.ROOT);
        }

        private String generateCollisionName(String baseName, int suffix) {
            int dotIndex = baseName.lastIndexOf('.');
            if (dotIndex != -1) {
                String nameWithoutExtension = baseName.substring(0, dotIndex);
                String extension = baseName.substring(dotIndex);
                return nameWithoutExtension + "_" + suffix + extension;
            }
            return baseName + "_" + suffix;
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
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}