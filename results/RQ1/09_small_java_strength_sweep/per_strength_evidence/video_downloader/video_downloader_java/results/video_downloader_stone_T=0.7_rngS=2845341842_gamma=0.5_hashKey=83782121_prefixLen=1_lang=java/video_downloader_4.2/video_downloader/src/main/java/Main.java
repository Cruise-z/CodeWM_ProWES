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
            for (int i = 1; ; i++) {
                boolean conflict = false;
                for (Task task : tasks) {
                    if (desiredName.equals(task.getOutputName())) {
                        desiredName = safeFileName(request.getDesiredOutputName(), "_" + i + "." + request.getFormat().name());
                        conflict = true;
                        break;
                    }
                }
                if (!conflict) {
                    break;
                }
            }
            Task newTask = new Task(request.getUrl(), request.getFormat().name(), desiredName, TaskStatus.PENDING);
            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.CANCELED) {
                activeIndex = -1;
            }
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).setStatus(TaskStatus.RUNNING);
                        tasks.get(i).setProgress(0);
                        activeIndex = i;
                        break;
                    }
                }
            } else {
                if (tasks.get(activeIndex).getProgress() < 100) {
                    tasks.get(activeIndex).setProgress(tasks.get(activeIndex).getProgress() + 25);
                    if (tasks.get(activeIndex).getProgress() >= 100) {
                        tasks.get(activeIndex).setProgress(100);
                        tasks.get(activeIndex).setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                    tasks.get(activeIndex).setProgress(tasks.get(activeIndex).getProgress());
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String safeFileName(String input, String desiredExtension) {
            if (input == null || input.isEmpty()) {
                return desiredExtension;
            }
            String fileName = Pattern.compile("[^a-z0-9._-]", Pattern.CASE_INSENSITIVE).matcher(input).replaceAll("_")
                                      .toLowerCase(Locale.ROOT).strip();
            if (!fileName.endsWith("." + desiredExtension.toLowerCase(Locale.ROOT))) {
                fileName += "." + desiredExtension.toLowerCase(Locale.ROOT);
            }
            return fileName;
        }
    }

    public static class DownloadRequest {
        private final String url;
        private final String format;
        private final String desiredOutputName;

        public DownloadRequest(String url, Format format, String desiredOutputName) {
            this.url = url;
            this.format = format.name().toLowerCase(Locale.ROOT);
            this.desiredOutputName = desiredOutputName;
        }

        public String getUrl() {
            return url;
        }

        public String getFormat() {
            return format;
        }

        public String getDesiredOutputName() {
            return desiredOutputName;
        }
    }

    public static class Task {
        private String status;
        private int progress;
        private final String outputName;

        public Task(String url, String format, String desiredOutputName, String status) {
            this.status = status;
            this.progress = 0;
            this.outputName = safeFileName(desiredOutputName, format);
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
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

        private String safeFileName(String input, String desiredExtension) {
            if (input == null || input.isEmpty()) {
                return desiredExtension;
            }
            String fileName = Pattern.compile("[^a-z0-9._-]", Pattern.CASE_INSENSITIVE).matcher(input).replaceAll("_")
                                      .toLowerCase(Locale.ROOT).strip();
            if (!fileName.endsWith("." + desiredExtension.toLowerCase(Locale.ROOT))) {
                fileName += "." + desiredExtension.toLowerCase(Locale.ROOT);
            }
            return fileName;
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}