import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        // Entry point that returns normally without IO or external services.
    }

    public static boolean isValidUrl(String url) {
        try {
            URI uri = new URI(url);
            String scheme = uri.getScheme();
            String host = uri.getHost();
            return ("http".equals(scheme) || "https".equals(scheme)) && host != null && !host.isEmpty();
        } catch (URISyntaxException e) {
            return false;
        }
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
            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(safeOutputName, request.getFormat());
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).setStatus(TaskStatus.RUNNING);
                        tasks.get(i).setProgress(0);
                        activeIndex = i;
                        break;
                    }
                }
            } else {
                Task task = tasks.get(activeIndex);
                if (task.getStatus() == TaskStatus.RUNNING) {
                    int progress = task.getProgress();
                    if (progress < 100) {
                        progress += 25;
                        task.setProgress(progress);
                        if (progress >= 100) {
                            task.setStatus(TaskStatus.COMPLETED);
                            activeIndex = -1;
                        }
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (task.getProgress() < 100) {
                    task.setProgress(task.getProgress()); // Freeze progress
                }
                if (task.equals(tasks.get(activeIndex))) {
                    activeIndex = -1; // Clear active index if the canceled task was active
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String desiredName, Format format) {
            String safeName = desiredName.toLowerCase(Locale.ROOT);
            safeName = safeName.replaceAll("[^a-z0-9._-]", "_");
            String extension = "." + format.toString().toLowerCase(Locale.ROOT);
            String baseName = safeName.endsWith(extension) ? safeName.substring(0, safeName.length() - extension.length()) : safeName;
            String normalizedName = baseName + extension;

            Map<String, Integer> nameCounts = new HashMap<>();
            for (Task task : tasks) {
                String existingName = task.getOutputName();
                String existingBaseName = existingName.substring(0, existingName.lastIndexOf('.'));
                String existingExtension = existingName.substring(existingName.lastIndexOf('.'));
                String existingNormalizedName = existingBaseName + existingExtension.toLowerCase(Locale.ROOT);
                nameCounts.put(existingNormalizedName, nameCounts.getOrDefault(existingNormalizedName, 0) + 1);
            }

            if (nameCounts.containsKey(normalizedName)) {
                int count = nameCounts.get(normalizedName);
                normalizedName = baseName + "_" + count + extension;
            }

            return normalizedName;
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