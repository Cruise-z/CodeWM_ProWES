
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This entry point does nothing for tests, to ensure no persistent global state is affected.
    }

    public static boolean isValidUrl(String url) {
        String lowerCaseUrl = url.toLowerCase(Locale.ROOT);
        return (lowerCaseUrl.startsWith("http://") || lowerCaseUrl.startsWith("https://")) &&
               lowerCaseUrl.substring(lowerCaseUrl.indexOf("//") + 2).contains(".");
    }

    public static class Downloader {
        private List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            tasks = new ArrayList<>();
            activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }
            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(normalizedOutputName, request.getFormat());
            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getOutputName().equals(normalizedOutputName)) {
                    String suffix = "_1" + "." + request.getFormat().toString().toLowerCase(Locale.ROOT);
                    String baseName = normalizedOutputName.substring(0, normalizedOutputName.lastIndexOf('.'));
                    String candidateName = baseName + suffix;
                    int counter = 1;
                    while (true) {
                        boolean collision = false;
                        for (Task existingTask : tasks) {
                            if (existingTask.getOutputName().equals(candidateName)) {
                                collision = true;
                                break;
                            }
                        }
                        if (!collision) {
                            task.outputName = candidateName;
                            break;
                        }
                        counter++;
                        candidateName = baseName + "_" + counter + suffix;
                    }
                }
            }
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).status != TaskStatus.CANCELED) {
                updateActiveTask();
            } else {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).status == TaskStatus.PENDING) {
                        tasks.get(i).status = TaskStatus.RUNNING;
                        tasks.get(i).progress = 0;
                        activeIndex = i;
                        return;
                    }
                }
            }
        }

        private void updateActiveTask() {
            Task activeTask = tasks.get(activeIndex);
            switch (activeTask.progress) {
                case 0:
                    activeTask.progress = 25;
                    break;
                case 25:
                    activeTask.progress = 50;
                    break;
                case 50:
                    activeTask.progress = 75;
                    break;
                case 75:
                    activeTask.progress = 100;
                    activeTask.status = TaskStatus.COMPLETED;
                    activeIndex = -1;
                    break;
            }
        }

        public boolean cancel(Task task) {
            if (task.status == TaskStatus.PENDING || task.status == TaskStatus.RUNNING) {
                task.status = TaskStatus.CANCELED;
                if (task == tasks.get(activeIndex)) {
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
        private String outputName;
        private Format format;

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

    public static enum Format {
        MP4, WEBM
    }

    public static enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    private static String normalizeOutputName(String desiredOutputName, Format format) {
        String normalized = desiredOutputName.toLowerCase(Locale.ROOT);
        normalized = normalized.replaceAll("[^a-z0-9._-]", "_");
        String extension = format.toString().toLowerCase(Locale.ROOT);
        String nameWithoutExtension = normalized.endsWith("." + extension) ?
                normalized.substring(0, normalized.length() - extension.length() - 1) :
                normalized;
        return nameWithoutExtension + "." + extension;
    }
}