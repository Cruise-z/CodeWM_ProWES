import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

public class Main {

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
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

        public Task(Format format, String outputName) {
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
            Task newTask = new Task(request.getFormat(), outputName);
            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex == -1 || tasks.get(activeIndex).getStatus() == TaskStatus.CANCELED) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).setStatus(TaskStatus.RUNNING);
                        tasks.get(i).setProgress(0);
                        activeIndex = i;
                        break;
                    }
                }
            } else if (tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
                Task currentTask = tasks.get(activeIndex);
                int newProgress = Math.min(currentTask.getProgress() + 25, 100);
                currentTask.setProgress(newProgress);
                if (newProgress == 100) {
                    currentTask.setStatus(TaskStatus.COMPLETED);
                    activeIndex = -1;
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                    activeIndex = -1; // Clear active index if canceled task was running
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String desiredOutputName, Format format) {
            StringBuilder safeName = new StringBuilder();
            desiredOutputName = desiredOutputName.toLowerCase(Locale.ROOT);
            for (char c : desiredOutputName.toCharArray()) {
                if ((c >= 'a' && c <= 'z') || (c >= '0' && c <= '9') || c == '_' || c == '.' || c == '-' || c == '@') {
                    safeName.append(c);
                } else {
                    safeName.append('_');
                }
            }
            if (!safeName.toString().endsWith("." + format.name().toLowerCase(Locale.ROOT))) {
                safeName.append(".").append(format.name().toLowerCase(Locale.ROOT));
            }
            String baseName = safeName.substring(0, safeName.length() - format.name().length() - 1);
            String extension = safeName.substring(safeName.length() - format.name().length() - 1);
            int suffix = 1;
            HashSet<String> existingNames = new HashSet<>();
            for (Task t : tasks) {
                existingNames.add(t.getOutputName());
            }
            String finalName = baseName + extension;
            while (existingNames.contains(finalName)) {
                finalName = baseName + "_" + suffix + extension;
                suffix++;
            }
            return finalName;
        }
    }

    public static boolean isValidUrl(String url) {
        try {
            URI uri = new URI(url);
            return ("http".equals(uri.getScheme()) || "https".equals(uri.getScheme())) && uri.getHost() != null && !uri.getHost().isEmpty();
        } catch (URISyntaxException e) {
            return false;
        }
    }

    public static void main(String[] args) {
        // Entry point; no IO or side effects
    }
}