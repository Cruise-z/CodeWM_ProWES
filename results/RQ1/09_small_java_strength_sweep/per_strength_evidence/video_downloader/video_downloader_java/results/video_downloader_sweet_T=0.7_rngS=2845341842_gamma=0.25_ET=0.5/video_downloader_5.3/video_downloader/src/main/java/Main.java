
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This entry point exists to ensure that the main method adheres to the expected form,
        // but there is no additional work to perform in this scenario.
    }

    public static boolean isValidUrl(String url) {
        // URL validation checks for http and https schemes with a non-empty host component.
        String httpRegex = "^(http|https)://[a-zA-Z0-9.-]+(/[a-zA-Z0-9._@:\\-~!$&'()*+,;=]*)?$";
        return url.matches(httpRegex);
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

            String safeFileName = safeFileName(request.getDesiredOutputName(), request.getFormat().name().toLowerCase(Locale.ROOT));
            Task task = new Task(Main.TaskStatus.PENDING, safeFileName, request.getFormat(), 0);
            for (Task currentTask : tasks) {
                if (currentTask.getOutputName().equals(safeFileName)) {
                    String suffix = "_1." + request.getFormat().name().toLowerCase(Locale.ROOT);
                    String suffixFileName = safeFileName.replace("." + request.getFormat().name().toLowerCase(Locale.ROOT), suffix);
                    task.outputName = suffixFileName;
                    break;
                }
            }
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() != Main.TaskStatus.CANCELED) {
                tickRunningTask();
            } else {
                tickWaitingTasks();
            }
        }

        private void tickRunningTask() {
            Task runningTask = tasks.get(activeIndex);
            switch (runningTask.getStatus()) {
                case RUNNING:
                    if (runningTask.getProgress() < 100) {
                        runningTask.progress += 25;
                    }
                    if (runningTask.getProgress() >= 100) {
                        runningTask.status = Main.TaskStatus.COMPLETED;
                        activeIndex = -1;
                    }
                    break;
                default:
                    // No progress on COMPLETED or CANCELED tasks
                    break;
            }
        }

        private void tickWaitingTasks() {
            for (int i = 0; i < tasks.size(); i++) {
                Task task = tasks.get(i);
                if (task.getStatus() == Main.TaskStatus.PENDING) {
                    task.status = Main.TaskStatus.RUNNING;
                    task.progress = 0;
                    activeIndex = i;
                    break;
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == Main.TaskStatus.PENDING || task.getStatus() == Main.TaskStatus.RUNNING) {
                task.status = Main.TaskStatus.CANCELED;
                // If we cancel a task that is currently active, we should try starting the next task immediately
                if (activeIndex != -1 && tasks.get(activeIndex).equals(task)) {
                    tick();
                }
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

    private static String safeFileName(String desired, String format) {
        String safe = desired.toLowerCase(Locale.ROOT);
        safe = safe.replaceAll("[^a-z0-9._-]", "_");
        return safe.replaceFirst("(\\." + format + "$|$)", "_" + format);
    }
}