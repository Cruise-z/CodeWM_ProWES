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
                newTask.setOutputName(addSuffixToFileName(newTask.getOutputName(), suffix));
            }

            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        activeIndex = i;
                        tasks.get(i).setStatus(TaskStatus.RUNNING);
                        tasks.get(i).setProgress(0);
                        return;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() != TaskStatus.CANCELED) {
                    int newProgress = activeTask.getProgress() + 25;
                    if (newProgress <= 100) {
                        activeTask.setProgress(newProgress);
                        if (newProgress == 100) {
                            activeTask.setStatus(TaskStatus.COMPLETED);
                            activeIndex = -1;
                        }
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String desiredOutputName, Format format) {
            String safeName = desiredOutputName.toLowerCase(Locale.ROOT);
            safeName = safeName.replaceAll("[^a-z0-9._-]", "_");
            return safeName + "." + format.name().toLowerCase(Locale.ROOT);
        }

        private String addSuffixToFileName(String fileName, int suffix) {
            int lastDotIndex = fileName.lastIndexOf('.');
            String namePart = fileName.substring(0, lastDotIndex);
            String extensionPart = fileName.substring(lastDotIndex);
            return namePart + "_" + suffix + extensionPart;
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

        public void setStatus(TaskStatus status) {
            this.status = status;
        }

        public int getProgress() {
            return progress;
        }

        public void setProgress(int progress) {
            this.progress = progress;
        }

        public String getOutputName() {
            return outputName;
        }

        public void setOutputName(String outputName) {
            // This should be used cautiously and only internally
            this.outputName = outputName;
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}