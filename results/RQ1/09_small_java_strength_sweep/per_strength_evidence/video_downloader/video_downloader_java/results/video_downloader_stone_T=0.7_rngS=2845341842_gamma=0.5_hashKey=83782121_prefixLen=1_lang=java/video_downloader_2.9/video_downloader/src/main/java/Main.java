import java.util.*;
import java.util.regex.*;

public class Main {

    public static void main(String[] args) {
        // Starts and returns normally without IO or external services
    }

    public static boolean isValidUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        String regex = "^(https?)://([^/\\s]+)(/.*)?$";
        Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(url);
        return matcher.matches();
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
            Task newTask = new Task(normalizedOutputName, request.getFormat());

            // Handle collisions
            for (int i = 1; ; i++) {
                boolean isDuplicate = tasks.stream()
                        .anyMatch(task -> task.getOutputName().equals(newTask.getOutputName()));
                if (!isDuplicate) {
                    break;
                }
                newTask = new Task(normalizeOutputNameWithCollisionSuffix(request.getDesiredOutputName(), i, request.getFormat()), request.getFormat());
            }

            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
                if (tasks.get(activeIndex).getProgress() < 100) {
                    tasks.get(activeIndex).setProgress(tasks.get(activeIndex).getProgress() + 25);
                    if (tasks.get(activeIndex).getProgress() == 100) {
                        tasks.get(activeIndex).setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            } else {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).setStatus(TaskStatus.RUNNING);
                        tasks.get(i).setProgress(0);
                        activeIndex = i;
                        break;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (activeIndex == tasks.indexOf(task)) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String name, Format format) {
            String cleanedName = name.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
            String extension = "." + format.name().toLowerCase();
            if (cleanedName.endsWith(extension)) {
                return cleanedName;
            } else {
                return cleanedName + extension;
            }
        }

        private String normalizeOutputNameWithCollisionSuffix(String name, int suffix, Format format) {
            String cleanedName = name.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
            String extension = "." + format.name().toLowerCase();
            if (cleanedName.endsWith(extension)) {
                return cleanedName.replace(extension, "_" + suffix + extension);
            } else {
                return cleanedName + "_" + suffix + extension;
            }
        }
    }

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
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}