
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        // Entry point that does nothing significant for testing purposes
    }

    public static boolean isValidUrl(String url) {
        Pattern pattern = Pattern.compile("^(http|https)://([^/]+)(/.*)?$");
        Matcher matcher = pattern.matcher(url);
        return matcher.matches() && !matcher.group(2).isEmpty();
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
            Task task = new Task(safeOutputName, request.getFormat());
            for (Task t : tasks) {
                if (t.getOutputName().equals(safeOutputName)) {
                    int suffix = 1;
                    String candidateName = safeOutputName.substring(0, safeOutputName.lastIndexOf('.')) + "_" + suffix +
                            safeOutputName.substring(safeOutputName.lastIndexOf('.'));
                    while (taskExists(candidateName)) {
                        suffix++;
                        candidateName = safeOutputName.substring(0, safeOutputName.lastIndexOf('.')) + "_" + suffix +
                                safeOutputName.substring(safeOutputName.lastIndexOf('.'));
                    }
                    safeOutputName = candidateName;
                    break;
                }
            }
            task.setOutputName(safeOutputName);
            tasks.add(task);
            return task;
        }

        private boolean taskExists(String safeOutputName) {
            for (Task task : tasks) {
                if (task.getOutputName().equals(safeOutputName)) {
                    return true;
                }
            }
            return false;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.COMPLETED) {
                activeIndex = -1;
            }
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
                Task currentTask = tasks.get(activeIndex);
                if (currentTask.getStatus() == TaskStatus.RUNNING) {
                    currentTask.setProgress(Math.min(currentTask.getProgress() + 25, 100));
                    if (currentTask.getProgress() == 100) {
                        currentTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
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

        private void setStatus(TaskStatus status) {
            this.status = status;
        }

        private void setProgress(int progress) {
            this.progress = progress;
        }

        private void setOutputName(String outputName) {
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

    private static String normalizeOutputName(String desiredName, Format format) {
        String safeName = desiredName.toLowerCase(Locale.ROOT);
        safeName = safeName.replaceAll("[^a-z0-9._-]", "_");
        String extension = "." + format.toString().toLowerCase(Locale.ROOT);
        if (!safeName.endsWith(extension)) {
            safeName += extension;
        }
        return safeName;
    }
}