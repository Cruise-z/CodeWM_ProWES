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
            Task newTask = new Task(safeOutputName, request.getFormat());

            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getOutputName().equals(safeOutputName)) {
                    safeOutputName = generateUniqueFileName(safeOutputName, tasks);
                    break;
                }
            }

            newTask.setOutputName(safeOutputName);
            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).start();
                        activeIndex = i;
                        return;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    activeTask.tick();
                    if (activeTask.getStatus() == TaskStatus.COMPLETED) {
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (task == tasks.get(activeIndex)) {
                    activeIndex = -1;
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
                safeName = safeName.substring(0, lastDotIndex) + "." + format.toString().toLowerCase(Locale.ROOT);
            } else {
                safeName += "." + format.toString().toLowerCase(Locale.ROOT);
            }
            return safeName;
        }

        private String generateUniqueFileName(String baseName, List<Task> tasks) {
            int suffix = 1;
            String proposedName = insertSuffix(baseName, suffix);
            while (taskExistsWithOutputName(proposedName, tasks)) {
                suffix++;
                proposedName = insertSuffix(baseName, suffix);
            }
            return proposedName;
        }

        private String insertSuffix(String baseName, int suffix) {
            int lastDotIndex = baseName.lastIndexOf('.');
            if (lastDotIndex != -1) {
                return baseName.substring(0, lastDotIndex) + "_" + suffix + baseName.substring(lastDotIndex);
            } else {
                return baseName + "_" + suffix;
            }
        }

        private boolean taskExistsWithOutputName(String outputName, List<Task> tasks) {
            for (Task task : tasks) {
                if (task.getOutputName().equals(outputName)) {
                    return true;
                }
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

        public void setOutputName(String outputName) {
            this.outputName = outputName;
        }

        public void setStatus(TaskStatus status) {
            this.status = status;
        }

        public void tick() {
            if (status == TaskStatus.RUNNING) {
                if (progress < 100) {
                    progress += 25;
                    if (progress > 100) {
                        progress = 100;
                        status = TaskStatus.COMPLETED;
                    }
                }
            }
        }

        public void start() {
            if (status == TaskStatus.PENDING) {
                status = TaskStatus.RUNNING;
                progress = 0;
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