import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        // No operation needed, as per API Contract A01
    }

    public static boolean isValidUrl(String url) {
        // URL validation logic, as per API Contract A10
        Pattern pattern = Pattern.compile("^(http|https):\\/\\/(?!$)[^\\s]+(?:\\/[^\\s]*)?$");
        return pattern.matcher(url).matches();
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
            String outputName = generateSafeOutputName(request);
            Task task = new Task(outputName, request.getFormat());
            tasks.add(task);
            return task;
        }

        private String generateSafeOutputName(DownloadRequest request) {
            String name = request.getDesiredOutputName().toLowerCase(Locale.ROOT);
            name = name.replaceAll("[^a-z0-9._-]", "_");
            String extension = request.getFormat().toString().toLowerCase(Locale.ROOT);
            String baseName = name.replace("." + extension, "");
            String candidateName = baseName + "." + extension;
            int suffix = 0;
            while (true) {
                boolean collision = tasks.stream()
                                        .anyMatch(t -> t.getOutputName().equals(candidateName));
                if (collision) {
                    suffix++;
                    candidateName = baseName + "_" + suffix + "." + extension;
                } else {
                    break;
                }
            }
            return candidateName;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
                int newProgress = tasks.get(activeIndex).getProgress() + 25;
                if (newProgress <= 100) {
                    tasks.get(activeIndex).setProgress(newProgress);
                }
                if (newProgress == 100) {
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
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}