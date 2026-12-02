import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Main {

    // Enum for supported video formats
    public enum Format {
        MP4, WEBM
    }

    // Enum for task status
    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    // Task class representing a download task
    public static class Task {
        private TaskStatus status;
        private int progress;
        private String outputName;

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

    // DownloadRequest class representing a download request
    public static class DownloadRequest {
        private String url;
        private Format format;
        private String desiredOutputName;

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

    // Downloader class managing the download tasks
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
                nameCount.put(taskNameWithoutExtension, nameCount.getOrDefault(taskNameWithoutExtension, 0) + 1);
            }

            String finalOutputName = safeOutputName;
            if (nameCount.containsKey(safeOutputName.replace("." + request.getFormat().toString().toLowerCase(), "")) && nameCount.get(safeOutputName.replace("." + request.getFormat().toString().toLowerCase(), "")) > 0) {
                finalOutputName = safeOutputName.replace("." + request.getFormat().toString().toLowerCase(),
                        "_" + nameCount.get(safeOutputName.replace("." + request.getFormat().toString().toLowerCase(), "")) + "." + request.getFormat().toString().toLowerCase());
            }

            newTask.setOutputName(finalOutputName);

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
                        break;
                    }
                }
            } else {
                Task currentTask = tasks.get(activeIndex);
                if (currentTask.getStatus() != TaskStatus.CANCELED) {
                    int newProgress = Math.min(currentTask.getProgress() + 25, 100);
                    currentTask.setProgress(newProgress);
                    if (newProgress == 100) {
                        currentTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1; // Clear active index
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

        private void setOutputName(Task task, String outputName) {
            task.setOutputName(outputName);
        }
    }

    // Entry point of the application
    public static void main(String[] args) {
        // Intentionally left empty to fulfill the protocol requirement
    }

    // URL validation method
    public static boolean isValidUrl(String url) {
        return url.matches("(http|https)://[\\w.-]+(?:/[\\w.-]*)?");
    }

    // Helper method to normalize the output file name
    private static String normalizeOutputName(String name, Format format) {
        StringBuilder safeName = new StringBuilder();
        for (char c : name.toLowerCase(Locale.ROOT).toCharArray()) {
            if (Character.isLetterOrDigit(c) || c == '.' || c == '_' || c == '-') {
                safeName.append(c);
            } else {
                safeName.append('_');
            }
        }
        // Ensure the extension is in lowercase and matches the format
        return safeName.toString().replaceAll("\\.[^.]*$", "") + "." + format.toString().toLowerCase(Locale.ROOT);
    }
}