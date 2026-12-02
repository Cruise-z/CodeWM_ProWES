import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {}

    public static boolean isValidUrl(String url) {
        String regex = "^https?://[^\\s/]+(/.*)?$";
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

            String outputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(outputName, request.getFormat());

            // Handle collisions
            String baseOutputName = outputName;
            String extension = "." + request.getFormat().toString().toLowerCase(Locale.ROOT);
            for (int i = 1; hasCollidingName(outputName); i++) {
                outputName = baseOutputName + "_" + i + extension;
            }

            task.setOutputName(outputName);
            tasks.add(task);
            return task;
        }

        private boolean hasCollidingName(String name) {
            for (Task task : tasks) {
                if (task.getOutputName().equals(name)) {
                    return true;
                }
            }
            return false;
        }

        public void tick() {
            if (activeIndex == -1) { // No active running task
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).setStatus(TaskStatus.RUNNING);
                        tasks.get(i).setProgress(0);
                        activeIndex = i;
                        return;
                    }
                }
            } else { // Active task exists
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.CANCELED) {
                    activeIndex = -1; // Clear the active slot
                } else if (activeTask.getProgress() < 100) {
                    if (activeTask.getProgress() == 0) {
                        activeTask.setProgress(25);
                    } else if (activeTask.getProgress() == 25) {
                        activeTask.setProgress(50);
                    } else if (activeTask.getProgress() == 50) {
                        activeTask.setProgress(75);
                    } else if (activeTask.getProgress() == 75) {
                        activeTask.setProgress(100);
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1; // Clear the active slot
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (task.getProgress() == 0 && activeIndex >= 0 && tasks.get(activeIndex) == task) {
                    activeIndex = -1; // Clear the active slot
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
        private final Format format;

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

        public Format getFormat() {
            return format;
        }

        public void setStatus(TaskStatus status) {
            this.status = status;
        }

        public void setProgress(int progress) {
            this.progress = progress;
        }

        public void setOutputName(String outputName) {
            this.outputName = outputName;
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

    private static String normalizeOutputName(String name, Format format) {
        String baseName = name.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
        String extension = "." + format.toString().toLowerCase(Locale.ROOT);
        return baseName + extension;
    }
}