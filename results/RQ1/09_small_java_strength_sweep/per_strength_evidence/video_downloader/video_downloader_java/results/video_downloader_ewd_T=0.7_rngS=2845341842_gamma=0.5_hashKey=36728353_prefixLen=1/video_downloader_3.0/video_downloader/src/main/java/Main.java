import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {}

    public static boolean isValidUrl(String url) {
        String regex = "^https?://[^\\s$.?#].[^\\s]*$";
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

            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(normalizedOutputName, request.getFormat());

            // Handle collisions
            String finalOutputName = normalizedOutputName;
            int suffix = 0;
            while (taskExistsWithOutputName(finalOutputName)) {
                suffix++;
                finalOutputName = String.format("%s_%d.%s",
                        normalizedOutputName.substring(0, normalizedOutputName.lastIndexOf('.')),
                        suffix, request.getFormat().toString().toLowerCase(Locale.ROOT));
            }
            task.setOutputName(finalOutputName);

            tasks.add(task);
            return task;
        }

        private boolean taskExistsWithOutputName(String outputName) {
            for (Task task : tasks) {
                if (task.getOutputName().equals(outputName)) {
                    return true;
                }
            }
            return false;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.CANCELED) {
                activeIndex = -1;
            }

            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).setStatus(TaskStatus.RUNNING);
                        tasks.get(i).setProgress(0);
                        activeIndex = i;
                        return;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    if (activeTask.getProgress() < 100) {
                        activeTask.setProgress(activeTask.getProgress() + 25);
                    }
                    if (activeTask.getProgress() >= 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (task.getProgress() > 0) { // If the task was RUNNING
                    task.setProgress(task.getProgress()); // Freezes the progress
                }
                if (task.getProgress() == 0) { // If the task was PENDING
                    task.setProgress(0);
                }
                if (task.getProgress() == 0 && activeIndex != -1 && tasks.get(activeIndex).equals(task)) {
                    activeIndex = -1; // Ensure no running tasks are left behind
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

        public void setOutputName(String outputName) {
            this.outputName = outputName;
        }

    }

    public static enum Format {
        MP4, WEBM
    }

    public static enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    private static String normalizeOutputName(String name, Format format) {
        String normalized = name.toLowerCase(Locale.ROOT);
        normalized = normalized.replaceAll("[^a-z0-9._-]", "_");
        String extension = "." + format.toString().toLowerCase(Locale.ROOT);
        if (!normalized.endsWith(extension)) {
            if (normalized.contains(".")) {
                int lastDot = normalized.lastIndexOf('.');
                normalized = normalized.substring(0, lastDot + 1) + format.toString().toLowerCase(Locale.ROOT);
            } else {
                normalized += extension;
            }
        }
        return normalized;
    }

}