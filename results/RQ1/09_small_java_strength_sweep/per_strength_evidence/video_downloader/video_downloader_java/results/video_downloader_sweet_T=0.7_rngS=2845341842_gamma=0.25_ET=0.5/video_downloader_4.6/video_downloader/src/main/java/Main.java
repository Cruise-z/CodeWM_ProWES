
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This entry point exists to ensure that the main method adheres to the expected form,
        // but there is no additional work to perform in this scenario.
    }

    public static boolean isValidUrl(String url) {
        // URL validation checks for http and https schemes with a non-empty host.
        String lowerCaseUrl = url.toLowerCase(Locale.ROOT);
        return (lowerCaseUrl.startsWith("http://") || lowerCaseUrl.startsWith("https://")) &&
               lowerCaseUrl.contains("//") &&
               (!lowerCaseUrl.substring(lowerCaseUrl.indexOf("//") + 2).startsWith("/"));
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
            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getOutputName().equals(safeOutputName)) {
                    String suffix = "_1." + request.getFormat().toString().toLowerCase(Locale.ROOT);
                    String incrementedSuffix = safeOutputName.substring(0, safeOutputName.lastIndexOf('.')) + suffix;
                    task.setOutputName(incrementedSuffix);
                    break;
                }
            }
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.CANCELED) {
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
                Task task = tasks.get(activeIndex);
                if (task.getProgress() < 100) {
                    task.setProgress(task.getProgress() + 25);
                    if (task.getProgress() >= 100) {
                        task.setStatus(TaskStatus.COMPLETED);
                        task.setProgress(100);
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                    activeIndex = -1;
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
            StringBuilder newName = new StringBuilder();
            for (char c : outputName.toCharArray()) {
                if (Character.isLetterOrDigit(c) || c == '.' || c == '_' || c == '-' || c == '.') {
                    newName.append(c);
                } else {
                    newName.append('_');
                }
            }
            newName = new StringBuilder(newName.toString().toLowerCase(Locale.ROOT));
            newName.setCharAt(newName.lastIndexOf('.'), '.' + format.toString().toLowerCase(Locale.ROOT));
            this.outputName = newName.toString();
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
        String safeName = desiredName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
        String extension = "." + format.toString().toLowerCase(Locale.ROOT);
        String nameWithoutExtension = safeName.substring(0, safeName.lastIndexOf('.'));
        return nameWithoutExtension + extension;
    }
}