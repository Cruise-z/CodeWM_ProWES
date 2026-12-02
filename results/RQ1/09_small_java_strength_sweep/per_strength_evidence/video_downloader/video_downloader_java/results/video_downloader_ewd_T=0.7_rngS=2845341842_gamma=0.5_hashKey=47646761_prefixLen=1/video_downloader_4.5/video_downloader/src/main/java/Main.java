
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
            String normalizedOutputName = generateUniqueOutputName(request.getDesiredOutputName(), request.getFormat());
            Task newTask = new Task(request.getFormat(), normalizedOutputName);
            tasks.add(newTask);
            return newTask;
        }

        private String generateUniqueOutputName(String desiredOutputName, Format format) {
            // Normalize the output name
            StringBuilder safeOutputName = new StringBuilder();
            safeOutputName.append(desiredOutputName.toLowerCase(Locale.ROOT)
                                                .replaceAll("[^a-z0-9._-]+", "_"));
            safeOutputName.setLength(safeOutputName.length() - safeOutputName.lastIndexOf('.')); // Trim extension
            safeOutputName.append(".").append(format.toString().toLowerCase(Locale.ROOT));

            // Handle collisions
            int counter = 1;
            String tempOutputName = safeOutputName.toString();
            if (usedOutputNames.contains(tempOutputName)) {
                do {
                    counter++;
                    int extensionIndex = safeOutputName.lastIndexOf('.');
                    safeOutputName = safeOutputName.delete(extensionIndex, safeOutputName.length())
                                                   .append("_")
                                                   .append(counter)
                                                   .append(".")
                                                   .append(format.toString().toLowerCase(Locale.ROOT));
                    tempOutputName = safeOutputName.toString();
                } while (usedOutputNames.contains(tempOutputName));
            }
            usedOutputNames.add(tempOutputName);
            return tempOutputName;
        }

        public void tick() {
            if (activeIndex == -1 || tasks.get(activeIndex).getStatus() == TaskStatus.COMPLETED ||
                tasks.get(activeIndex).getStatus() == TaskStatus.CANCELED) {
                for (int i = 0; i < tasks.size(); ++i) {
                    Task t = tasks.get(i);
                    if (t.getStatus() == TaskStatus.PENDING) {
                        t.setRunning();
                        activeIndex = i;
                        return;
                    }
                }
            }
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
                tasks.get(activeIndex).incrementProgress();
            }
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.COMPLETED) {
                usedOutputNames.remove(tasks.get(activeIndex).getOutputName());
                activeIndex = -1;  // reset active index
            }
        }

        public boolean cancel(Task task) {
            if ((task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) &&
                task == tasks.get(activeIndex)) {
                task.setCanceled();
                usedOutputNames.remove(task.getOutputName());
                activeIndex = -1;  // reset active index
                return true;
            }
            if ((task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) &&
                task != tasks.get(activeIndex)) {
                task.setCanceled();
                return true;
            }
            return false;
        }
    }

    public static boolean isValidUrl(String url) {
        try {
            URI uri = new URI(url);
            if (!(uri.getScheme().equalsIgnoreCase("http") || uri.getScheme().equalsIgnoreCase("https"))) {
                return false;
            }
            if (uri.getHost() == null) {
                return false;
            }
            // Path is optional, so no check for uri.getPath()
            return true;
        } catch (URISyntaxException e) {
            return false;
        }
    }

    public static void main(String[] args) {
        // This method should start and return normally without performing I/O or relying on external services
    }
}