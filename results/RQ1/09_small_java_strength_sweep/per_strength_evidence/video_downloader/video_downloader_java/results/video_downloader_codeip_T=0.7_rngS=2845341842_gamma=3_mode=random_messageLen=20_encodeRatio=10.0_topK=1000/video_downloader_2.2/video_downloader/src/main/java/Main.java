import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        // Main entry point, does nothing but start and exit normally
    }

    public static boolean isValidUrl(String url) {
        // Validates URL for http or https scheme with non-empty host
        return url.matches("^(http|https)://[^/]+(/.*)?$");
    }

    public static class Downloader {
        private List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            tasks = new ArrayList<>();
            activeIndex = -1; // No active task initially
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }

            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(TaskStatus.PENDING, safeOutputName, request.getFormat());
            tasks.add(task);
            return task;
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
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    int progress = activeTask.getProgress();
                    if (progress < 100) {
                        activeTask.setProgress(progress + 25);
                    }
                    if (activeTask.getProgress() == 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1; // Clear active slot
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

        private String normalizeOutputName(String name, Format format) {
            String lowerCaseName = name.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
            String extension = "." + format.name().toLowerCase(Locale.ROOT);
            String baseName = lowerCaseName.endsWith(extension) ? 
                              lowerCaseName.substring(0, lowerCaseName.length() - extension.length()) : lowerCaseName;

            String candidateName = baseName + extension;
            Map<String, Integer> nameCountMap = new HashMap<>();

            for (Task existingTask : tasks) {
                String existingName = existingTask.getOutputName();
                String existingBaseName = existingName.substring(0, existingName.length() - extension.length());
                nameCountMap.put(existingBaseName, nameCountMap.getOrDefault(existingBaseName, 0) + 1);
            }

            if (nameCountMap.containsKey(baseName)) {
                int count = nameCountMap.get(baseName);
                candidateName = baseName + "_" + count + extension;
            }

            return candidateName;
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

        public void setStatus(TaskStatus status) {
            this.status = status;
        }

        public void setProgress(int progress) {
            if (this.status != TaskStatus.CANCELED) {
                this.progress = progress;
            }
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}