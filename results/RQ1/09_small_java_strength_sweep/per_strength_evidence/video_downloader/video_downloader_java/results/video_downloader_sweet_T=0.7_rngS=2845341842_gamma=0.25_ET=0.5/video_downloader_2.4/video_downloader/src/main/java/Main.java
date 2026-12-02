import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        // No IO or external service usage
    }

    public static boolean isValidUrl(String url) {
        Pattern pattern = Pattern.compile("^(http|https)://[a-zA-Z0-9.-]+(?:\\/[a-zA-Z0-9._%+-]*)*$");
        return pattern.matcher(url).matches();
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
            Task newTask = new Task(normalizedOutputName, request.getFormat());

            for (Task task : tasks) {
                if (task.getOutputName().equals(normalizedOutputName)) {
                    String suffix = "_1";
                    int suffixIndex = 1;
                    String candidateName = normalizedOutputName;
                    while (true) {
                        int extensionIndex = candidateName.lastIndexOf('.');
                        String baseName = candidateName.substring(0, extensionIndex);
                        String extension = candidateName.substring(extensionIndex);
                        candidateName = baseName + suffix + extension;
                        boolean isUnique = true;
                        for (Task otherTask : tasks) {
                            if (otherTask.getOutputName().equals(candidateName)) {
                                isUnique = false;
                                suffixIndex++;
                                suffix = "_" + suffixIndex;
                                break;
                            }
                        }
                        if (isUnique) {
                            newTask.outputName = candidateName;
                            break;
                        }
                    }
                }
            }

            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
                Task runningTask = tasks.get(activeIndex);
                if (runningTask.getStatus() == TaskStatus.CANCELED) {
                    return;
                }

                runningTask.progress += 25;
                if (runningTask.progress >= 100) {
                    runningTask.progress = 100;
                    runningTask.status = TaskStatus.COMPLETED;
                    activeIndex = -1;
                }
            } else {
                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);
                    if (task.getStatus() == TaskStatus.PENDING) {
                        task.status = TaskStatus.RUNNING;
                        task.progress = 0;
                        activeIndex = i;
                        break;
                    }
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

        private String normalizeOutputName(String desiredOutputName, Format format) {
            String safeName = desiredOutputName.toLowerCase(Locale.ROOT);
            safeName = safeName.replaceAll("[^a-z0-9._-]", "_");
            int extensionIndex = safeName.lastIndexOf('.');
            String baseName = safeName.substring(0, extensionIndex);
            String extension = safeName.substring(extensionIndex);
            return baseName + "." + format.toString().toLowerCase(Locale.ROOT);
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

        public int getProgress() {
            return progress;
        }

        public String getOutputName() {
            return outputName;
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}