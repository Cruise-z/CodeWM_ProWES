
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This entry point does nothing for tests, to ensure no persistent global state is affected.
    }

    public static boolean isValidUrl(String url) {
        String urlLower = url.toLowerCase(Locale.ROOT);
        return (urlLower.startsWith("http://") || urlLower.startsWith("https://")) && urlLower.indexOf('/', 7) > 7;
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
            Task task = new Task(normalizedOutputName, request.getFormat());

            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getOutputName().equals(normalizedOutputName)) {
                    String suffix = "_1." + request.getFormat().toString().toLowerCase(Locale.ROOT);
                    String baseName = normalizedOutputName.substring(0, normalizedOutputName.lastIndexOf('.'));
                    String candidateName = baseName + suffix;
                    while (isNameTaken(candidateName)) {
                        candidateName = incrementCollisionSuffix(candidateName);
                    }
                    task.setOutputName(candidateName);
                    break;
                }
            }

            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
                Task task = tasks.get(activeIndex);
                if (task.getProgress() < 100) {
                    task.setProgress(task.getProgress() + 25);
                    if (task.getProgress() == 100) {
                        task.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            } else {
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
                return true;
            }
            return false;
        }

        private boolean isNameTaken(String name) {
            for (Task task : tasks) {
                if (task.getOutputName().equals(name)) {
                    return true;
                }
            }
            return false;
        }

        private String incrementCollisionSuffix(String name) {
            int underscoreIndex = name.lastIndexOf('_');
            int extensionIndex = name.lastIndexOf('.');
            if (underscoreIndex != -1 && extensionIndex != -1) {
                String suffix = name.substring(underscoreIndex + 1, extensionIndex);
                try {
                    int num = Integer.parseInt(suffix);
                    return name.substring(0, underscoreIndex + 1) + (num + 1) + name.substring(extensionIndex);
                } catch (NumberFormatException e) {
                    // If parsing fails, we append a 1 as the suffix
                    return name.substring(0, name.lastIndexOf('.')) + "_1" + name.substring(extensionIndex);
                }
            }
            return name.substring(0, name.lastIndexOf('.')) + "_1" + name.substring(name.lastIndexOf('.'));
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
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    private static String normalizeOutputName(String desiredOutputName, Format format) {
        String safeName = desiredOutputName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
        String extension = "." + format.toString().toLowerCase(Locale.ROOT);
        if (!safeName.endsWith(extension)) {
            safeName += extension;
        }
        return safeName;
    }
}