import java.util.ArrayList;
import java.util.List;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Locale;
import java.text.Normalizer;

public class Main {

    public static void main(String[] args) {
        // Main entry point, does nothing except returning normally.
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

            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getOutputName().equals(safeOutputName)) {
                    safeOutputName = insertCollisionSuffix(safeOutputName);
                    task.setOutputName(safeOutputName);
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
                        break;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.CANCELED) {
                    activeIndex = -1;
                } else if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    int newProgress = activeTask.getProgress() + 25;
                    if (newProgress <= 100) {
                        activeTask.setProgress(newProgress);
                        if (newProgress == 100) {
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
                if (task.getStatus() == TaskStatus.RUNNING) {
                    task.freezeProgress();
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String desiredOutputName, Format format) {
            String safeName = Normalizer.normalize(desiredOutputName, Normalizer.Form.NFD)
                                             .replaceAll("[^a-z0-9._-]", "_")
                                             .toLowerCase(Locale.ROOT);
            int lastDotIndex = safeName.lastIndexOf('.');
            if (lastDotIndex != -1) {
                safeName = safeName.substring(0, lastDotIndex) + "." + format.name().toLowerCase(Locale.ROOT);
            } else {
                safeName += "." + format.name().toLowerCase(Locale.ROOT);
            }
            return safeName;
        }

        private String insertCollisionSuffix(String outputName) {
            int lastDotIndex = outputName.lastIndexOf('.');
            String namePart = outputName.substring(0, lastDotIndex);
            String extension = outputName.substring(lastDotIndex);
            return namePart + "_1" + extension;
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

        public void freezeProgress() {
            // Progress is frozen, no need to do anything
        }

        public String getOutputName() {
            return outputName;
        }

        public void setOutputName(String outputName) {
            // This should be used with caution, only when necessary (e.g., collision handling)
            // Normally, the output name should be immutable
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}