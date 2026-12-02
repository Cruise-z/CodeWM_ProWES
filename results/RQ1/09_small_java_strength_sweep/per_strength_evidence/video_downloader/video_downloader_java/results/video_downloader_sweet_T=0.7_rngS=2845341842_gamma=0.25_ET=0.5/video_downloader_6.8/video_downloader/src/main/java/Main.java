
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This entry point exists to ensure that the main method adheres to the expected form,
        // but there is no additional work to complete as per the problem constraints.
    }

    public static boolean isValidUrl(String url) {
        // URL scheme must be HTTP or HTTPS with a non-empty host.
        String httpRegex = "^(http|https)://[\\w.-]+(?:/[\\w.-]*)*$";
        return url.matches(httpRegex);
    }

    public static class Downloader {
        private static final int TICKS_FOR_COMPLETION = 4;
        private static final int PROGRESS_INCREMENT = 25;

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

            String safeFileName = safeFileName(request.getDesiredOutputName(), request.getFormat().toString().toLowerCase());
            Task task = new Task(Main.TaskStatus.PENDING, safeFileName, request.getFormat(), 0);
            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getOutputName().equals(safeFileName)) {
                    String suffix = "_1." + request.getFormat().toString().toLowerCase();
                    String suffixIndex = safeFileName.lastIndexOf(".");
                    String suffixPath = safeFileName.substring(0, suffixIndex) + suffix;
                    String suffixPathIncremental = suffixPath;
                    int incrementCounter = 1;
                    while (true) {
                        boolean collision = false;
                        for (Task otherTask : tasks) {
                            if (otherTask.getOutputName().equals(suffixPathIncremental)) {
                                collision = true;
                                break;
                            }
                        }
                        if (!collision) {
                            safeFileName = suffixPathIncremental;
                            break;
                        }
                        incrementCounter++;
                        suffixPathIncremental = safeFileName.substring(0, suffixIndex) + "_" + incrementCounter + "." + request.getFormat().toString().toLowerCase();
                    }
                }
            }
            task.setOutputName(safeFileName);
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1) {
                Task task = tasks.get(activeIndex);
                if (task.getStatus() == TaskStatus.RUNNING) {
                    task.setProgress(task.getProgress() + PROGRESS_INCREMENT);
                    if (task.getProgress() >= 100) {
                        task.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                } else if (task.getStatus() == TaskStatus.CANCELED) {
                    // No progress on canceled tasks
                }
            } else {
                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);
                    if (task.getStatus() == TaskStatus.PENDING) {
                        task.setStatus(TaskStatus.RUNNING);
                        activeIndex = i;
                        return;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                // If a task was RUNNING, we should remove the running task indicator since no progress on these.
                if (getActiveTask() == task) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private Task getActiveTask() {
            for (Task task : tasks) {
                if (task.getStatus() == TaskStatus.RUNNING) {
                    return task;
                }
            }
            return null;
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

        public Task(TaskStatus status, String outputName, Format format, int progress) {
            this.status = status;
            this.outputName = outputName;
            this.format = format;
            this.progress = progress;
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

        // Package-private for use from Downloader::enqueue
        void setStatus(TaskStatus status) {
            this.status = status;
        }

        // Package-private for use from Downloader::tick, Downloader::cancel
        void setProgress(int progress) {
            this.progress = Math.min(progress, 100);
        }

        // Package-private for use from Downloader::enqueue
        void setOutputName(String outputName) {
            this.outputName = outputName;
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

    private static String safeFileName(String desired, String suffix) {
        String safe = desired.toLowerCase(Locale.ROOT);
        safe = safe.replaceAll("[^a-z0-9._-]", "_");
        return safe.replaceFirst("(\\\\.(.*))?$", "_" + suffix);
    }
}