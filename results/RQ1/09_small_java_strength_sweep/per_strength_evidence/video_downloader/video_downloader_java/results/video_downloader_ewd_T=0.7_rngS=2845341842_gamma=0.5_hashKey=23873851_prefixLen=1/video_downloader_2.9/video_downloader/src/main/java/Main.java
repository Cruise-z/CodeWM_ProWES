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
                throw new IllegalArgumentException("Invalid URL");
            }

            String outputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(outputName, request.getFormat());

            // Handle naming collisions
            String finalOutputName = outputName;
            int suffixCounter = 0;
            while (tasks.stream().anyMatch(t -> t.getOutputName().equals(finalOutputName))) {
                suffixCounter++;
                finalOutputName = outputName.substring(0, outputName.lastIndexOf('.')) + "_" + suffixCounter + outputName.substring(outputName.lastIndexOf('.'));
            }

            task.setOutputName(finalOutputName);
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING && !tasks.get(i).isCanceled()) {
                        activeIndex = i;
                        tasks.get(activeIndex).setStatus(TaskStatus.RUNNING);
                        tasks.get(activeIndex).setProgress(0);
                        return;
                    }
                }
            } else {
                Task task = tasks.get(activeIndex);
                if (task.isCanceled()) {
                    activeIndex = -1;
                    return;
                }

                int newProgress = task.getProgress() + 25;
                task.setProgress(newProgress);

                if (newProgress >= 100) {
                    task.setProgress(100);
                    task.setStatus(TaskStatus.COMPLETED);
                    activeIndex = -1;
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

        private static String normalizeOutputName(String desiredOutputName, Format format) {
            String name = desiredOutputName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            int lastDotIndex = name.lastIndexOf('.');
            if (lastDotIndex != -1) {
                name = name.substring(0, lastDotIndex) + "." + format.toString().toLowerCase(Locale.ROOT);
            } else {
                name = name + "." + format.toString().toLowerCase(Locale.ROOT);
            }
            return name;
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

        public void setStatus(TaskStatus status) {
            this.status = status;
        }

        public void setProgress(int progress) {
            this.progress = progress;
        }

        public void setOutputName(String outputName) {
            this.outputName = outputName;
        }

        public Format getFormat() {
            return format;
        }

        public boolean isCanceled() {
            return status == TaskStatus.CANCELED;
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