
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        // No IO or external services; just returns normally without affecting test state.
    }

    public static boolean isValidUrl(String url) {
        // Validate URL scheme and host
        return url.matches("^(http|https)://[a-zA-Z0-9.-]+(?:/[a-zA-Z0-9._]*)*?");
    }

    public static class Downloader {
        private final List<Task> tasks;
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
            Task task = new Task(request, safeOutputName);
            tasks.add(task);
            return task;
        }

        private String normalizeOutputName(String desiredName, Format format) {
            desiredName = desiredName.toLowerCase(Locale.ROOT);
            desiredName = desiredName.replaceAll("[^a-z0-9._-]", "_");
            desiredName = desiredName.replaceFirst("_*$", ""); // Trim trailing underscores

            String ext = "." + format.toString().toLowerCase(Locale.ROOT);
            if (desiredName.endsWith(ext)) {
                desiredName = desiredName.substring(0, desiredName.lastIndexOf(ext));
            }
            desiredName += ext;

            // Handle collision
            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getOutputName().equals(desiredName)) {
                    String[] parts = desiredName.split("\\.");
                    String namePart = parts[0];
                    String extPart = parts.length > 1 ? parts[1] : "";
                    int suffixIndex = namePart.lastIndexOf('_');

                    if (suffixIndex != -1 && Character.isDigit(namePart.charAt(suffixIndex + 1))) {
                        String numberStr = namePart.substring(suffixIndex + 1);
                        int suffixNumber;
                        try {
                            suffixNumber = Integer.parseInt(numberStr) + 1;
                        } catch (NumberFormatException e) {
                            suffixNumber = 2; // Start with 2 if parsing fails due to invalid suffix format
                        }
                        desiredName = namePart.substring(0, suffixIndex) + "_" + suffixNumber + "." + extPart;
                    } else {
                        desiredName = namePart + "_1." + extPart;
                    }

                    // Recursively check for new collisions after appending the suffix
                    return normalizeOutputName(desiredName, format);
                }
            }
            return desiredName;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getProgress() < 100) {
                    activeTask.progress += 25;
                    if (activeTask.getProgress() == 100) {
                        activeTask.status = TaskStatus.COMPLETED;
                        activeIndex = -1; // Clear active index
                    }
                }
                return;
            }
            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                    activeIndex = i;
                    Task activeTask = tasks.get(activeIndex);
                    activeTask.progress = 0;
                    activeTask.status = TaskStatus.RUNNING;
                    return;
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.status = TaskStatus.CANCELED;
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
        private final String outputName;
        private final Format format;

        public Task(DownloadRequest request, String safeOutputName) {
            this.status = TaskStatus.PENDING;
            this.progress = 0;
            this.outputName = safeOutputName;
            this.format = request.getFormat();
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
    }

    public static enum Format {
        MP4,
        WEBM
    }

    public static enum TaskStatus {
        PENDING,
        RUNNING,
        COMPLETED,
        CANCELED
    }
}