
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Main {

    // Enum for supported video formats
    public static enum Format {
        MP4, WEBM
    }

    // Enum for task statuses
    public static enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    // Immutable Download Request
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

    // Task representing a download
    public static class Task {
        private TaskStatus status;
        private int progress;
        private final String outputName;

        public Task(TaskStatus status, int progress, String outputName) {
            this.status = status;
            this.progress = progress;
            this.outputName = outputName;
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
    }

    // Downloader managing the queue of downloads
    public static class Downloader {
        private List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            tasks = new ArrayList<>();
            activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }

            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task newTask = new Task(TaskStatus.PENDING, 0, safeOutputName);

            // Handle name collision
            Map<String, Integer> nameCountMap = new HashMap<>();
            for (Task task : tasks) {
                nameCountMap.put(task.getOutputName(), nameCountMap.getOrDefault(task.getOutputName(), 0) + 1);
            }
            if (nameCountMap.containsKey(safeOutputName)) {
                int count = nameCountMap.get(safeOutputName);
                newTask.setOutputName(insertSuffixBeforeExtension(safeOutputName, count));
            }

            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        activeIndex = i;
                        tasks.get(activeIndex).setStatus(TaskStatus.RUNNING);
                        tasks.get(activeIndex).setProgress(0);
                        return;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() != TaskStatus.CANCELED) {
                    int newProgress = Math.min(100, activeTask.getProgress() + 25);
                    activeTask.setProgress(newProgress);
                    if (newProgress == 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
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
    }

    // Validates a given URL
    public static boolean isValidUrl(String url) {
        return (url.startsWith("http://") || url.startsWith("https://")) && url.split("//")[1].contains(".");
    }

    // Normalizes output name according to the rules defined
    private static String normalizeOutputName(String name, Format format) {
        StringBuilder safeNameBuilder = new StringBuilder();
        for (char c : name.toLowerCase(Locale.ROOT).toCharArray()) {
            if (Character.isLetterOrDigit(c) || c == '.' || c == '_' || c == '-' || c == '=') {
                safeNameBuilder.append(c);
            } else {
                safeNameBuilder.append('_');
            }
        }
        return safeNameBuilder.toString().replace("." + format.name().toLowerCase(Locale.ROOT) + "$", "") +
               "." + format.name().toLowerCase(Locale.ROOT);
    }

    // Inserts suffix before file extension to resolve collisions
    private static String insertSuffixBeforeExtension(String name, int count) {
        String[] parts = name.split("\\.");
        return parts[0] + "_" + (count + 1) + "." + parts[1];
    }

    // Application entry point
    public static void main(String[] args) {
        // This is the main entry point, which does nothing but start normally
    }
}