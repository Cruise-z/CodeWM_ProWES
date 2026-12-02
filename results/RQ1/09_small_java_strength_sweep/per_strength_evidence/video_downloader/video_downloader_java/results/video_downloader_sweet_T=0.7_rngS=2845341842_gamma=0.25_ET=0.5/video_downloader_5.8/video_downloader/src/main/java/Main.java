
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This entry point exists to ensure that the main method adheres to the expected form,
        // but there is no additional work to perform in this scenario.
    }

    public static boolean isValidUrl(String url) {
        // URL scheme must be either http or https.
        // URL host must be non-empty.
        String httpPrefix = "http://";
        String httpsPrefix = "https://";
        if (!url.startsWith(httpPrefix) && !url.startsWith(httpsPrefix)) {
            return false;
        }
        String potentialHost = url.substring(url.lastIndexOf("//") + 2);
        return !potentialHost.isEmpty();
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
            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            for (Task task : tasks) {
                if (task.getOutputName().equals(safeOutputName)) {
                    // If a collision occurs, append "_1" before the extension
                    String nameWithoutExtension = safeOutputName.substring(0, safeOutputName.lastIndexOf('.'));
                    String extension = safeOutputName.substring(safeOutputName.lastIndexOf('.'));
                    safeOutputName = nameWithoutExtension + "_1" + extension;
                    break;
                }
            }
            Task task = new Task(Format.valueOf(request.getFormat().name()), safeOutputName);
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
                // Progress cannot increase for CANCELED tasks
                Task task = tasks.get(activeIndex);
                if (task.getProgress() < 100) {
                    task.setProgress(task.getProgress() + 25);
                    if (task.getProgress() == 100) {
                        task.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            } else {
                // Advance to the next PENDING task or continue with the already ACTIVE task
                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);
                    if (task.getStatus() == TaskStatus.PENDING) {
                        task.setStatus(TaskStatus.RUNNING);
                        task.setProgress(0);
                        activeIndex = i;
                        break;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                // If a task is canceled when it’s active, we should release the active index for new tasks
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String desired, Format format) {
            StringBuilder stringBuilder = new StringBuilder();
            for (char c : desired.toLowerCase(Locale.ROOT).toCharArray()) {
                if (Character.isLowerCase(c) || Character.isDigit(c) || c == '.' || c == '_' || c == '-' || c == '.') {
                    stringBuilder.append(c);
                } else {
                    stringBuilder.append('_');
                }
            }
            stringBuilder.setLength(stringBuilder.length() - stringBuilder.reverse().indexOf("."));
            stringBuilder.reverse();
            stringBuilder.append(".").append(format.name().toLowerCase(Locale.ROOT));
            return stringBuilder.toString();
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

        public Task(Format format, String outputName) {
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