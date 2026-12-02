import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        // No operation needed as per requirement.
    }

    public static boolean isValidUrl(String url) {
        Pattern urlPattern = Pattern.compile("^(http|https):\\/\\/(?!$).*");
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

            String outputName = normalizeOutputName(request);
            Task task = new Task(outputName, request.getFormat());

            // Handle naming collisions
            String finalOutputName = outputName;
            long duplicateCount = tasks.stream()
                                      .map(Task::getOutputName)
                                      .filter(finalOutputName::equals)
                                      .count();
            if (duplicateCount > 0) {
                int suffix = (int) duplicateCount;
                while (true) {
                    String candidateName = insertSuffixBeforeExtension(outputName, suffix++);
                    if (tasks.stream()
                              .map(Task::getOutputName)
                              .noneMatch(candidateName::equals)) {
                        finalOutputName = candidateName;
                        break;
                    }
                }
            }

            task.setOutputName(finalOutputName);
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
                int currentProgress = tasks.get(activeIndex).getProgress();
                if (currentProgress < 100) {
                    tasks.get(activeIndex).setProgress(currentProgress + 25);
                }
                if (tasks.get(activeIndex).getProgress() >= 100) {
                    tasks.get(activeIndex).setStatus(TaskStatus.COMPLETED);
                    activeIndex = -1;
                }
            } else {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        activeIndex = i;
                        tasks.get(activeIndex).setStatus(TaskStatus.RUNNING);
                        tasks.get(activeIndex).setProgress(0);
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

        private String normalizeOutputName(DownloadRequest request) {
            String desiredOutputName = request.getDesiredOutputName();
            String extension = request.getFormat().toString().toLowerCase(Locale.ROOT);
            String namePart = desiredOutputName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            return namePart + "." + extension;
        }

        private String insertSuffixBeforeExtension(String outputName, int suffix) {
            int lastDotIndex = outputName.lastIndexOf('.');
            if (lastDotIndex > 0) {
                return outputName.substring(0, lastDotIndex) + "_" + suffix + outputName.substring(lastDotIndex);
            }
            return outputName + "_" + suffix;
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

        public void setOutputName(String outputName) {
            this.outputName = outputName;
        }

        public void setStatus(TaskStatus status) {
            this.status = status;
        }

        public void setProgress(int progress) {
            if (status != TaskStatus.CANCELED) {
                this.progress = progress;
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