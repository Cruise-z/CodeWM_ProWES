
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
            if (!isValidUrl(url)) {
                throw new IllegalArgumentException("Invalid URL: " + url);
            }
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

        private Task(Format format, String outputName) {
            this.format = format;
            this.outputName = outputName;
            this.status = TaskStatus.PENDING;
            this.progress = 0;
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

        private void setRunning() {
            if (status == TaskStatus.PENDING) {
                this.status = TaskStatus.RUNNING;
            }
        }

        private void incrementProgress() {
            if (status == TaskStatus.RUNNING) {
                progress += 25;
                if (progress >= 100) {
                    progress = 100;
                    status = TaskStatus.COMPLETED;
                }
            }
        }

        private void setCanceled() {
            if (status == TaskStatus.PENDING || status == TaskStatus.RUNNING) {
                this.status = TaskStatus.CANCELED;
            }
        }
    }

    public static class Downloader {
        private final List<Task> tasks;
        private final HashSet<String> usedOutputNames;
        private int activeIndex;

        public Downloader() {
            this.tasks = new ArrayList<>();
            this.usedOutputNames = new HashSet<>();
            this.activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            String normOutputName = generateUniqueOutputName(request.getDesiredOutputName(), request.getFormat());
            Task newTask = new Task(request.getFormat(), normOutputName);
            tasks.add(newTask);
            return newTask;
        }

        private String generateUniqueOutputName(String desiredName, Format format) {
            StringBuilder sb = new StringBuilder();
            for (char c : desiredName.toLowerCase(Locale.ROOT).toCharArray()) {
                if ((c >= 'a' && c <= 'z') || (c >= '0' && c <= '9') || c == '.' || c == '_' || c == '-') {
                    sb.append(c);
                } else {
                    sb.append('_');
                }
            }
            if (!sb.toString().endsWith(format.name().toLowerCase(Locale.ROOT))) {
                sb.append('.');
                sb.append(format.name().toLowerCase(Locale.ROOT));
            }
            String normOutputName = sb.toString();

            int counter = 1;
            String testOutputName = normOutputName;
            while (!usedOutputNames.add(testOutputName)) {
                int extensionIdx = normOutputName.lastIndexOf('.');
                testOutputName = normOutputName.substring(0, extensionIdx) + "_" + counter + normOutputName.substring(extensionIdx);
                counter++;
            }
            return testOutputName;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
                tasks.get(activeIndex).incrementProgress();
            } else {
                for (; activeIndex + 1 < tasks.size(); activeIndex++) {
                    Task potentialTask = tasks.get(activeIndex);
                    if (potentialTask.getStatus() == TaskStatus.PENDING) {
                        potentialTask.setRunning();
                        return;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if ((task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) && tasks.contains(task)) {
                task.setCanceled();
                return true;
            }
            return false;
        }
    }

    public static void main(String[] args) {}

    public static boolean isValidUrl(String url) {
        try {
            URI uri = new URI(url);
            if ((uri.getScheme().equalsIgnoreCase("http") || uri.getScheme().equalsIgnoreCase("https"))
                && uri.getHost() != null && !uri.getHost().isEmpty()) {
                return true;
            }
            return false;
        } catch (URISyntaxException e) {
            return false;
        }
    }
}