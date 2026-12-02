import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        // Entry point, does nothing except satisfy the protocol
    }

    public static boolean isValidUrl(String url) {
        Pattern pattern = Pattern.compile("^(http|https)://([^\\s]+)(/.*)?$");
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
                throw new IllegalArgumentException("Invalid URL: " + request.getUrl());
            }
            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(TaskStatus.PENDING, 0, safeOutputName, request.getFormat());
            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getOutputName().equals(safeOutputName)) {
                    safeOutputName = appendCollisionSuffix(safeOutputName);
                    task.setOutputName(safeOutputName);
                    break;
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
                        return;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() != TaskStatus.CANCELED) {
                    int newProgress = Math.min(100, activeTask.getProgress() + 25);
                    activeTask.setProgress(newProgress);
                    if (newProgress == 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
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

        private String appendCollisionSuffix(String outputName) {
            int extensionIndex = outputName.lastIndexOf('.');
            String nameWithoutExtension = extensionIndex != -1 ? outputName.substring(0, extensionIndex) : outputName;
            String extension = extensionIndex != -1 ? outputName.substring(extensionIndex) : "";
            return nameWithoutExtension + "_1" + extension;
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

        public Task(TaskStatus status, int progress, String outputName, Format format) {
            this.status = status;
            this.progress = progress;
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

        public String getOutputName() {
            return outputName;
        }

        public void setOutputName(String outputName) {
            // This should be protected, but for simplicity we allow it here
            this.outputName = outputName;
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    private static String normalizeOutputName(String desiredOutputName, Format format) {
        String name = desiredOutputName.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
        String extension = format.name().toLowerCase(Locale.ROOT);
        int extensionIndex = name.lastIndexOf('.');
        if (extensionIndex != -1) {
            name = name.substring(0, extensionIndex);
        }
        return name + "." + extension;
    }
}