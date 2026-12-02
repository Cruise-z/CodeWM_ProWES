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
        String regex = "https?://[a-zA-Z0-9.-]+(:[0-9]+)?(/.*)?";
        Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(url);
        return matcher.matches();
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

            String safeOutputName = generateSafeOutputName(request);
            Task newTask = new Task(safeOutputName, request.getFormat());
            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);
                    if (task.getStatus() == TaskStatus.PENDING) {
                        task.setStatus(TaskStatus.RUNNING);
                        task.setProgress(0);
                        activeIndex = i;
                        return;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() != TaskStatus.CANCELED) {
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
                    task.setProgress(100); // freeze at current progress if RUNNING
                    activeIndex = -1; // clear active slot
                }
                return true;
            }
            return false;
        }

        private String generateSafeOutputName(DownloadRequest request) {
            String desiredName = request.getDesiredOutputName().toLowerCase(Locale.ROOT);
            desiredName = desiredName.replaceAll("[^a-z0-9._-]", "_");
            desiredName += "." + request.getFormat().name().toLowerCase(Locale.ROOT);

            for (int i = 0; ; i++) {
                String candidateName = (i == 0) ? desiredName : insertSuffix(desiredName, "_" + i);
                boolean isUnique = true;
                for (Task task : tasks) {
                    if (task.getOutputName().equals(candidateName)) {
                        isUnique = false;
                        break;
                    }
                }
                if (isUnique) {
                    return candidateName;
                }
            }
        }

        private String insertSuffix(String name, String suffix) {
            int extensionStart = name.lastIndexOf('.');
            if (extensionStart != -1) {
                return name.substring(0, extensionStart) + suffix + name.substring(extensionStart);
            } else {
                return name + suffix;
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

        public int getProgress() {
            return progress;
        }

        public String getOutputName() {
            return outputName;
        }

        public Format getFormat() {
            return format;
        }

        public void setStatus(TaskStatus status) {
            this.status = status;
        }

        public void setProgress(int progress) {
            this.progress = progress;
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}