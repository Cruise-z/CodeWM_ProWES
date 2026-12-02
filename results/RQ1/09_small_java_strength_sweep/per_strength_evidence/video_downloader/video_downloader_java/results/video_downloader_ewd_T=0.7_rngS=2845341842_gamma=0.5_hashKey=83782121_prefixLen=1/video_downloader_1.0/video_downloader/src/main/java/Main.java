import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        // Main entry point, starts and returns normally without IO or external services
    }

    public static boolean isValidUrl(String url) {
        // Validates URL to ensure scheme is 'http' or 'https' and host is non-empty
        if (url == null || url.isEmpty()) {
            return false;
        }
        String regex = "^(http|https)://[^\\s/$.?#].[^\\s]*$";
        Pattern pattern = Pattern.compile(regex);
        return pattern.matcher(url).matches();
    }

    public static class Downloader {
        private List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            // Constructs a fresh in-memory downloader queue with no tasks and no shared global state
            tasks = new ArrayList<>();
            activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            // Validates URL, creates a PENDING task with safe, normalized output name
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }
            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task newTask = new Task(normalizedOutputName, request.getFormat());
            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            // Advances the queue deterministically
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
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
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
            // If task status is PENDING or RUNNING, sets status to CANCELED and freezes progress
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (activeIndex == tasks.indexOf(task)) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String desiredName, Format format) {
            // Normalizes output name to lowercase, replaces unsafe characters, and handles collisions
            String safeName = desiredName.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]+", "_");
            if (!safeName.endsWith("." + format.name().toLowerCase())) {
                safeName += "." + format.name().toLowerCase();
            }
            String baseName = safeName.substring(0, safeName.lastIndexOf('.'));
            String extension = safeName.substring(safeName.lastIndexOf('.'));
            String candidateName = baseName + extension;
            int suffix = 1;
            while (true) {
                boolean collision = false;
                for (Task task : tasks) {
                    if (task.getOutputName().equals(candidateName)) {
                        collision = true;
                        break;
                    }
                }
                if (!collision) {
                    return candidateName;
                }
                candidateName = baseName + "_" + suffix + extension;
                suffix++;
            }
        }
    }

    public static class DownloadRequest {
        private String url;
        private Format format;
        private String desiredOutputName;

        public DownloadRequest(String url, Format format, String desiredOutputName) {
            // Immutable request data holder for enqueue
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
            // Task constructor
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
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}