import java.util.*;
import java.util.regex.*;

public class Main {

    public static void main(String[] args) {
        // Starts and returns normally without IO or external services
    }

    public static boolean isValidUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        String regex = "https?://[a-zA-Z0-9.-]+(:\\d+)?(/.*)?";
        return Pattern.compile(regex).matcher(url).matches();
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
            String desiredName = safeFileName(request.getDesiredOutputName(), request.getFormat().name());
            Task newTask = new Task(desiredName, request.getFormat());
            for (Task task : tasks) {
                if (task.getOutputName().equals(desiredName)) {
                    String collisionName = handleNamingCollision(tasks, desiredName, request.getFormat().name());
                    newTask = new Task(collisionName, request.getFormat());
                    break;
                }
            }
            newTask.setStatus(TaskStatus.PENDING);
            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.CANCELED) {
                tasks.get(activeIndex).setProgress(100); // Mark as done to skip in future ticks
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
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getProgress() < 100) {
                    int newProgress = Math.min(activeTask.getProgress() + 25, 100);
                    activeTask.setProgress(newProgress);
                    if (newProgress == 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                    tasks.get(activeIndex).setProgress(tasks.get(activeIndex).getProgress()); // freeze progress
                    activeIndex = -1; // Allow another task to run
                }
                return true;
            }
            return false;
        }

        private String safeFileName(String fileName, String format) {
            String safe = fileName.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]+", "_");
            if (!safe.endsWith("." + format.toLowerCase())) {
                safe += "." + format.toLowerCase();
            }
            return safe;
        }

        private String handleNamingCollision(List<Task> tasks, String desiredName, String format) {
            String candidate = desiredName;
            int index = 1;
            while (true) {
                boolean conflict = false;
                for (Task task : tasks) {
                    if (task.getOutputName().equals(candidate)) {
                        conflict = true;
                        break;
                    }
                }
                if (!conflict) {
                    return candidate;
                }
                String fileNameWithoutExt = safeFileName(desiredName, "").replace("." + format.toLowerCase(), "");
                candidate = fileNameWithoutExt + "_" + index + "." + format.toLowerCase();
                index++;
            }
        }
    }

    public static class DownloadRequest {
        private String url;
        private Format format;
        private String desiredOutputName;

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
        private String outputName;
        private Format format;
        private TaskStatus status;
        private int progress;

        public Task(String outputName, Format format) {
            this.outputName = outputName;
            this.format = format;
            this.status = TaskStatus.PENDING;
            this.progress = 0;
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