import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {}

    public static boolean isValidUrl(String url) {
        String regex = "^https?://[^\\s/]+(/.*)?$";
        return Pattern.matches(regex, url);
    }

    public static class Downloader {
        private List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            this.tasks = new ArrayList<>();
            this.activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }

            String outputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(outputName, request.getFormat());

            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getOutputName().equals(outputName)) {
                    outputName = handleCollision(outputName);
                    break;
                }
            }

            task.setOutputName(outputName);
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
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    if (activeTask.getProgress() < 100) {
                        activeTask.setProgress(activeTask.getProgress() + 25);
                    }
                    if (activeTask.getProgress() == 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (task.getProgress() > 0) {
                    task.setProgress(task.getProgress());
                }
                if (task.getProgress() == 0) {
                    for (int i = 0; i < tasks.size(); i++) {
                        if (tasks.get(i).equals(task)) {
                            activeIndex = -1;
                        }
                    }
                }
                return true;
            }
            return false;
        }

        private String handleCollision(String outputName) {
            String baseName = outputName.substring(0, outputName.lastIndexOf('.'));
            String extension = outputName.substring(outputName.lastIndexOf('.') + 1);
            for (int i = 1; ; i++) {
                String newOutputName = baseName + "_" + i + "." + extension;
                boolean collision = false;
                for (Task task : tasks) {
                    if (task.getOutputName().equals(newOutputName)) {
                        collision = true;
                        break;
                    }
                }
                if (!collision) {
                    return newOutputName;
                }
            }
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

        public void setStatus(TaskStatus status) {
            this.status = status;
        }

        public void setProgress(int progress) {
            this.progress = progress;
        }

        public void setOutputName(String outputName) {
            this.outputName = outputName;
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    private static String normalizeOutputName(String name, Format format) {
        String normalized = name.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_") + "." + format.toString().toLowerCase(Locale.ROOT);
        return normalized;
    }
}