
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This method should remain empty and should not perform any IO or external service calls.
    }

    public static boolean isValidUrl(String url) {
        // Validate URL scheme and host as per A10 rules.
        String[] schemes = {"http:", "https:"};
        for (String scheme : schemes) {
            if (url.startsWith(scheme)) {
                String remaining = url.substring(scheme.length());
                if (!remaining.isEmpty() && remaining.contains("//")) {
                    remaining = remaining.split("//")[1];
                    int endIndex = remaining.indexOf('/');
                    if (endIndex != -1) {
                        remaining = remaining.substring(0, endIndex);
                    }
                    return !remaining.trim().isEmpty();
                }
            }
        }
        return false;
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
            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat().toString().toLowerCase(Locale.ROOT));
            Task task = new Task(Main.TaskStatus.PENDING, safeOutputName, request.getFormat());
            for (Task t : tasks) {
                if (t.getOutputName().equals(safeOutputName)) {
                    int suffixIndex = safeOutputName.lastIndexOf('_');
                    if (suffixIndex != -1 && Character.isDigit(safeOutputName.charAt(suffixIndex + 1))) {
                        String baseName = safeOutputName.substring(0, suffixIndex);
                        String ext = safeOutputName.substring(suffixIndex);
                        safeOutputName = baseName + "_" + (Integer.parseInt(ext.substring(1)) + 1) + ext;
                    } else {
                        safeOutputName = safeOutputName.substring(0, safeOutputName.lastIndexOf('.')) + "_1" + safeOutputName.substring(safeOutputName.lastIndexOf('.'));
                    }
                }
            }
            task.setOutputName(safeOutputName);
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1) {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == Main.TaskStatus.RUNNING) {
                    if (activeTask.getProgress() < 100) {
                        activeTask.setProgress(activeTask.getProgress() + 25);
                        if (activeTask.getProgress() == 100) {
                            activeTask.setStatus(Main.TaskStatus.COMPLETED);
                            activeIndex = -1;
                        }
                    }
                }
            } else {
                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);
                    if (task.getStatus() == Main.TaskStatus.PENDING) {
                        task.setStatus(Main.TaskStatus.RUNNING);
                        task.setProgress(0);
                        activeIndex = i;
                        break;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == Main.TaskStatus.PENDING || task.getStatus() == Main.TaskStatus.RUNNING) {
                task.setStatus(Main.TaskStatus.CANCELED);
                if (task == tasks.get(activeIndex)) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String desiredName, String format) {
            desiredName = desiredName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            if (!desiredName.endsWith("." + format)) {
                if (desiredName.contains(".")) {
                    desiredName = desiredName.substring(0, desiredName.lastIndexOf('.')) + "." + format;
                } else {
                    desiredName += "." + format;
                }
            }
            return desiredName;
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

        public Task(TaskStatus status, String outputName, Format format) {
            this.status = status;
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
}