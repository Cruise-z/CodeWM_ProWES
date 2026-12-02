import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        // No operation needed, as per requirement
    }

    public static boolean isValidUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        Pattern urlPattern = Pattern.compile("^(http|https):\\/\\/(?!$)([^\\s]+)(\\/[^\\s]*)?$");
        return urlPattern.matcher(url).matches();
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

            String outputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(outputName, request.getFormat());

            if (isNameCollided(outputName)) {
                int suffix = 1;
                String baseName = outputName.substring(0, outputName.lastIndexOf('.'));
                String extension = outputName.substring(outputName.lastIndexOf('.'));
                while (isNameCollided(baseName + "_" + suffix + extension)) {
                    suffix++;
                }
                task.setOutputName(baseName + "_" + suffix + extension);
            }

            tasks.add(task);
            return task;
        }

        private boolean isNameCollided(String outputName) {
            for (Task task : tasks) {
                if (task.getOutputName().equals(outputName)) {
                    return true;
                }
            }
            return false;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
                return;
            }

            for (int i = 0; i < tasks.size(); i++) {
                Task task = tasks.get(i);
                if (task.getStatus() == TaskStatus.PENDING) {
                    task.setStatus(TaskStatus.RUNNING);
                    task.setProgress(0);
                    activeIndex = i;
                    return;
                }
            }

            if (activeIndex != -1) {
                Task task = tasks.get(activeIndex);
                if (task.getProgress() < 100) {
                    int newProgress = task.getProgress() + 25;
                    if (newProgress > 100) {
                        newProgress = 100;
                    }
                    task.setProgress(newProgress);

                    if (newProgress == 100) {
                        task.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (activeIndex != -1 && tasks.get(activeIndex).equals(task)) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String desiredOutputName, Format format) {
            if (desiredOutputName == null || desiredOutputName.isEmpty()) {
                throw new IllegalArgumentException("Desired output name cannot be null or empty");
            }

            String name = desiredOutputName.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");

            if (name.startsWith(".")) {
                name = "_" + name.substring(1);
            }

            if (name.length() > 255) {
                name = name.substring(0, 255);
            }

            String extension = format.name().toLowerCase(Locale.ROOT);
            if (name.endsWith("." + extension)) {
                return name;
            } else {
                return name + "." + extension;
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
            this.outputName = outputName;
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}