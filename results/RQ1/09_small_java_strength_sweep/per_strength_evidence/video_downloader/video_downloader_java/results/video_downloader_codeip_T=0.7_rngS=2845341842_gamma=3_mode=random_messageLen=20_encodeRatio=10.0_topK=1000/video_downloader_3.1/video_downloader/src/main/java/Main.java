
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
            Map<String, Integer> nameCount = new HashMap<>();
            for (Task task : tasks) {
                String taskNameWithoutExtension = task.getOutputName().replace("." + request.getFormat().toString().toLowerCase(), "");
                String countSuffix = "";
                if (taskNameWithoutExtension.endsWith("_1")) {
                    taskNameWithoutExtension = taskNameWithoutExtension.substring(0, taskNameWithoutExtension.length() - 2);
                    countSuffix = "_1";
                }
                nameCount.put(taskNameWithoutExtension, nameCount.getOrDefault(taskNameWithoutExtension, 0) + 1);
            }

            if (nameCount.containsKey(safeOutputName.replace("." + request.getFormat().toString().toLowerCase(), ""))) {
                int count = nameCount.get(safeOutputName.replace("." + request.getFormat().toString().toLowerCase(), ""));
                newTask = new Task(TaskStatus.PENDING, 0, safeOutputName.replace("." + request.getFormat().toString().toLowerCase(),
                        "_" + count + "." + request.getFormat().toString().toLowerCase()));
            }

            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex == -1) { // No task is actively running
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        activeIndex = i;
                        tasks.get(activeIndex).setStatus(TaskStatus.RUNNING);
                        tasks.get(activeIndex).setProgress(0);
                        break;
                    }
                }
            } else { // A task is actively running
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() != TaskStatus.CANCELED) {
                    int newProgress = Math.min(100, activeTask.getProgress() + 25);
                    activeTask.setProgress(newProgress);
                    if (newProgress == 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1; // Clear the active index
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

    // Check if the URL is valid
    public static boolean isValidUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        String lowerCaseUrl = url.toLowerCase();
        return (lowerCaseUrl.startsWith("http://") || lowerCaseUrl.startsWith("https://"))
                && lowerCaseUrl.contains("//")
                && lowerCaseUrl.substring(lowerCaseUrl.indexOf("//") + 2).contains(".");
    }

    // Normalize the output file name
    private static String normalizeOutputName(String desiredOutputName, Format format) {
        String safeFileName = desiredOutputName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
        return safeFileName + "." + format.toString().toLowerCase();
    }

    // Main entry point
    public static void main(String[] args) {
        // This is the main entry point, which currently does nothing but start and exit normally.
    }
}