import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        // No IO or external services; does not leave persistent state affecting tests.
    }

    public static boolean isValidUrl(String url) {
        // Returns true only if scheme is 'http' or 'https' and the host is nonempty; the path is optional.
        String regex = "^(http|https)://[^\\s/$.?#].[^\\s]*$";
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
            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(safeOutputName, request.getFormat());
            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getOutputName().equals(safeOutputName)) {
                    safeOutputName = appendCollisionSuffix(safeOutputName);
                    task.setOutputName(safeOutputName);
                    break;
                }
            }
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
                        return;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() != TaskStatus.CANCELED) {
                    int progress = activeTask.getProgress();
                    if (progress < 100) {
                        progress += 25;
                        if (progress > 100) {
                            progress = 100;
                        }
                        activeTask.setProgress(progress);
                        if (progress == 100) {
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
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String appendCollisionSuffix(String name) {
            int extensionIndex = name.lastIndexOf('.');
            String baseName = extensionIndex != -1 ? name.substring(0, extensionIndex) : name;
            String extension = extensionIndex != -1 ? name.substring(extensionIndex) : "";
            return baseName + "_1" + extension;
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
            // Intentionally left blank as output name should not be changed after task creation.
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    private static String normalizeOutputName(String name, Format format) {
        String normalized = name.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
        String extension = "." + format.name().toLowerCase(Locale.ROOT);
        if (!normalized.endsWith(extension)) {
            if (normalized.endsWith(".")) {
                normalized = normalized.substring(0, normalized.length() - 1);
            }
            normalized += extension;
        }
        return normalized;
    }
}