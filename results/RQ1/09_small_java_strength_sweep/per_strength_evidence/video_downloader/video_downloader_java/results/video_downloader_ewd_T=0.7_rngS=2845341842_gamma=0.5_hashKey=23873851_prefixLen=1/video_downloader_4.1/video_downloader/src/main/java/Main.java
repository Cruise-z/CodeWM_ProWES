import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        // No operation needed as per requirement.
    }

    public static boolean isValidUrl(String url) {
        Pattern urlPattern = Pattern.compile("^(http|https):\\/\\/(?!$).*\\S+$");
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
                throw new IllegalArgumentException("Invalid URL");
            }

            String outputName = generateSafeOutputName(request);
            Task task = new Task(outputName, request.getFormat());
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        activeIndex = i;
                        tasks.get(activeIndex).start();
                        break;
                    }
                }
            } else {
                Task task = tasks.get(activeIndex);
                if (task.getStatus() == TaskStatus.RUNNING) {
                    task.progress();
                    if (task.getProgress() >= 100) {
                        task.complete();
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.cancel();
                return true;
            }
            return false;
        }

        private String generateSafeOutputName(DownloadRequest request) {
            String desiredOutputName = request.getDesiredOutputName().toLowerCase(Locale.ROOT);
            desiredOutputName = desiredOutputName.replaceAll("[^a-z0-9._-]", "_");

            String extension = request.getFormat().toString().toLowerCase(Locale.ROOT);
            desiredOutputName = desiredOutputName.replaceAll("\\.[^.]*$", "") + "." + extension;
            String finalOutputName = desiredOutputName;

            int suffixCounter = 0;
            while (true) {
                boolean collision = false;
                for (Task otherTask : tasks) {
                    if (otherTask.getOutputName().equals(finalOutputName)) {
                        collision = true;
                        suffixCounter++;
                        finalOutputName = desiredOutputName.substring(0, desiredOutputName.lastIndexOf('.')) 
                                          + "_" + suffixCounter + "." + extension;
                        break;
                    }
                }
                if (!collision) {
                    break;
                }
            }

            return finalOutputName;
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
        private final String outputName;
        private final Format format;
        private TaskStatus status;
        private int progress;

        public Task(String outputName, Format format) {
            this.outputName = outputName;
            this.format = format;
            this.status = TaskStatus.PENDING;
            this.progress = 0;
        }

        public void start() {
            if (status == TaskStatus.PENDING) {
                status = TaskStatus.RUNNING;
            }
        }

        public void progress() {
            if (status == TaskStatus.RUNNING && progress < 100) {
                this.progress += 25;
            }
        }

        public void cancel() {
            if (status == TaskStatus.PENDING || status == TaskStatus.RUNNING) {
                status = TaskStatus.CANCELED;
            }
        }

        public void complete() {
            if (status == TaskStatus.RUNNING && progress >= 100) {
                status = TaskStatus.COMPLETED;
            }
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