
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This entry point does nothing for tests, to ensure no persistent global state is affected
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
            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            for (Task task : tasks) {
                if (task.getOutputName().equals(normalizedOutputName)) {
                    normalizedOutputName = incrementCollisionSuffix(normalizedOutputName);
                    break;
                }
            }
            Task task = new Task(normalizedOutputName, request.getFormat());
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
                Task task = tasks.get(activeIndex);
                if (task.getProgress() < 100) {
                    task.setProgress(task.getProgress() + 25);
                    if (task.getProgress() == 100) {
                        task.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            } else {
                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);
                    if (task.getStatus() == TaskStatus.PENDING) {
                        task.setStatus(TaskStatus.RUNNING);
                        task.setProgress(0);
                        activeIndex = i;
                        return;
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

        private String incrementCollisionSuffix(String outputName) {
            int suffixIndex = outputName.lastIndexOf("_");
            int extensionIndex = outputName.lastIndexOf(".");
            if (suffixIndex != -1 && suffixIndex > extensionIndex) {
                String suffix = outputName.substring(suffixIndex + 1, extensionIndex);
                try {
                    int number = Integer.parseInt(suffix) + 1;
                    return outputName.substring(0, suffixIndex) + "_" + number + outputName.substring(extensionIndex);
                } catch (NumberFormatException e) {
                    // Not a number, so we append _1 instead
                }
            }
            return outputName.substring(0, extensionIndex) + "_1" + outputName.substring(extensionIndex);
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

        public void setStatus(TaskStatus status) {
            this.status = status;
        }

        public void setProgress(int progress) {
            this.progress = progress;
        }
    }

    public static enum Format {
        MP4, WEBM
    }

    public static enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    public static boolean isValidUrl(String url) {
        String lowerCaseUrl = url.toLowerCase(Locale.ROOT);
        return (lowerCaseUrl.startsWith("http://") || lowerCaseUrl.startsWith("https://")) &&
               lowerCaseUrl.contains("//") &&
               lowerCaseUrl.split("//")[1].contains(".") &&
               !lowerCaseUrl.split("//")[1].split("\\.")[0].isEmpty();
    }

    private static String normalizeOutputName(String desiredOutputName, Format format) {
        String safeName = desiredOutputName.toLowerCase(Locale.ROOT)
                                           .replaceAll("[^a-z0-9._-]", "_")
                                           .replaceFirst("^_*", ""); // remove leading underscores

        String extension = "." + format.name().toLowerCase(Locale.ROOT);
        if (!safeName.endsWith(extension)) {
            safeName += extension;
        }
        return safeName;
    }
}