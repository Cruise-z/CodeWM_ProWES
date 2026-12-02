import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        // No operation needed as per the requirements
    }

    public static boolean isValidUrl(String url) {
        Pattern urlPattern = Pattern.compile("^(http|https)://[^\\s/$.?#].[^\\s]*$");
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

            String desiredOutputName = request.getDesiredOutputName().toLowerCase(Locale.ROOT);
            desiredOutputName = desiredOutputName.replaceAll("[^a-z0-9._-]", "_");

            String extension = request.getFormat().toString().toLowerCase(Locale.ROOT);
            desiredOutputName = desiredOutputName + "." + extension;

            String finalOutputName = desiredOutputName;
            int suffixCounter = 0;
            while (true) {
                boolean nameCollision = tasks.stream()
                        .anyMatch(task -> task.getOutputName().equals(finalOutputName));
                if (nameCollision) {
                    suffixCounter++;
                    finalOutputName = desiredOutputName.substring(0, desiredOutputName.lastIndexOf('.')) +
                            "_" + suffixCounter + "." + extension;
                } else {
                    break;
                }
            }

            Task task = new Task(TaskStatus.PENDING, 0, finalOutputName, request.getFormat());
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).setStatus(TaskStatus.RUNNING);
                        activeIndex = i;
                        tasks.get(i).setProgress(0);
                        return;
                    }
                }
            } else {
                Task task = tasks.get(activeIndex);
                if (task.getStatus() == TaskStatus.RUNNING) {
                    int currentProgress = task.getProgress();
                    if (currentProgress < 100) {
                        currentProgress += 25;
                        if (currentProgress > 100) {
                            currentProgress = 100;
                        }
                        task.setProgress(currentProgress);
                    }
                    if (task.getProgress() == 100) {
                        task.setStatus(TaskStatus.COMPLETED);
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

        public Format getFormat() {
            return format;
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