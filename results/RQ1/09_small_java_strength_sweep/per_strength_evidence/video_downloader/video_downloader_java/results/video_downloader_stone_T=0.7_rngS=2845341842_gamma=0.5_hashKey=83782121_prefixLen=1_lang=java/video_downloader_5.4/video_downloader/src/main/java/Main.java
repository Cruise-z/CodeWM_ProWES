import java.util.*;
import java.util.regex.*;

public class Main {

    public static void main(String[] args) {
        // Starts and returns normally without IO or external services
    }

    public static boolean isValidUrl(String url) {
        if (url == null) {
            return false;
        }
        String regex = "https?:/(?:/([^/?#]+)[/?#]*)";
        Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(url);
        return matcher.find() && matcher.group(1) != null && !matcher.group(1).isEmpty();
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

            String desiredName = request.getDesiredOutputName();
            String desiredExtension = "." + request.getFormat().name().toLowerCase();
            String normalizedName = safeFileName(desiredName, desiredExtension);
            Task newTask = new Task(normalizedName, request.getFormat());

            // Handle naming collision
            int duplicateIndex = -1;
            for (int i = 0; i < tasks.size(); ++i) {
                if (tasks.get(i).getOutputName().equals(normalizedName)) {
                    duplicateIndex = i;
                }
            }
            if (duplicateIndex != -1) {
                normalizedName = safeFileName(desiredName + "_1", desiredExtension);
            }

            newTask.setOutputName(normalizedName);
            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex >= 0 && tasks.get(activeIndex).getStatus() == TaskStatus.CANCELED) {
                activeIndex = -1;
            }

            if (activeIndex < 0) {
                for (int i = 0; i < tasks.size(); ++i) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).setStatus(TaskStatus.RUNNING);
                        tasks.get(i).setProgress(0);
                        activeIndex = i;
                        break;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getProgress() < 100) {
                    int newProgress = (activeTask.getProgress() / 25 + 1) * 25;
                    tasks.get(activeIndex).setProgress(Math.min(100, newProgress));
                    if (newProgress == 100) {
                        tasks.get(activeIndex).setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (activeIndex >= 0 && tasks.get(activeIndex).equals(task)) {
                    tasks.get(activeIndex).setProgress(tasks.get(activeIndex).getProgress());
                    tasks.get(activeIndex).setProgress(100); // freeze at current progress
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String safeFileName(String name, String extension) {
            String normalName = name.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]+", "_");
            return normalName + extension;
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
            this.format = format;
            this.outputName = "";
            this.setOutputName(outputName); // Normalize output name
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

        public void setOutputName(String name) {
            this.outputName = name.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]+", "_");
        }

        public Format getFormat() {
            return format;
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}