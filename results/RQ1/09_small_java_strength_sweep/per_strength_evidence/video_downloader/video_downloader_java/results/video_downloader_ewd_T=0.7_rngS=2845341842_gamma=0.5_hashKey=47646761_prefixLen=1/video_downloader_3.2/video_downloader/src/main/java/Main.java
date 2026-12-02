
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

        void start() {
            if (status == TaskStatus.PENDING) {
                this.status = TaskStatus.RUNNING;
                this.progress = 0;
            }
        }

        void incrementProgress() {
            if (status == TaskStatus.RUNNING) {
                this.progress = Math.min(100, this.progress + 25);
                if (this.progress == 100) {
                    this.status = TaskStatus.COMPLETED;
                }
            }
        }

        boolean cancel() {
            if (status == TaskStatus.PENDING || status == TaskStatus.RUNNING) {
                this.status = TaskStatus.CANCELED;
                return true;
            }
            return false;
        }
    }

    public static class Downloader {
        private final List<Task> tasks;
        private final HashSet<String> outputNames;
        private int activeIndex;

        public Downloader() {
            this.tasks = new ArrayList<>();
            this.outputNames = new HashSet<>();
            this.activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }
            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task newTask = new Task(request.getFormat(), normalizedOutputName);
            tasks.add(newTask);
            return newTask;
        }

        private String normalizeOutputName(String desiredName, Format format) {
            StringBuilder safeName = new StringBuilder();
            safeName.append(desiredName.toLowerCase(Locale.ROOT)
                                 .replaceAll("[^a-z0-9._-]", "_"));
            int extensionDotIndex = safeName.lastIndexOf(".");
            if (extensionDotIndex != -1) {
                safeName.delete(extensionDotIndex, safeName.length());
            }
            safeName.append(".").append(format.toString().toLowerCase(Locale.ROOT));

            if (outputNames.contains(safeName.toString())) {
                int counter = 1;
                String tempName = safeName.toString();
                safeName = new StringBuilder();
                int extensionDotIdxWithCounter = tempName.lastIndexOf(".");
                safeName.append(tempName.substring(0, extensionDotIdxWithCounter))
                        .append("_")
                        .append(counter)
                        .append(tempName.substring(extensionDotIdxWithCounter));
                while (outputNames.contains(safeName.toString())) {
                    counter++;
                    safeName = new StringBuilder();
                    safeName.append(tempName.substring(0, extensionDotIdxWithCounter))
                            .append("_")
                            .append(counter)
                            .append(tempName.substring(extensionDotIdxWithCounter));
                }
            }
            outputNames.add(safeName.toString());
            return safeName.toString();
        }

        public void tick() {
            if (activeIndex == -1 || tasks.get(activeIndex).getStatus() == TaskStatus.COMPLETED ||
                tasks.get(activeIndex).getStatus() == TaskStatus.CANCELED) {
                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);
                    if (task.getStatus() == TaskStatus.PENDING) {
                        task.start();
                        activeIndex = i;
                        return;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                activeTask.incrementProgress();
            }
        }

        public boolean cancel(Task task) {
            if (task.cancel()) {
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                    activeIndex = -1; // reset active index if canceled task was being processed
                }
                return true;
            }
            return false;
        }
    }

    public static boolean isValidUrl(String url) {
        try {
            URI uri = new URI(url);
            return (uri.getScheme().equals("http") || uri.getScheme().equals("https")) && uri.getHost() != null && !uri.getHost().isEmpty();
        } catch (URISyntaxException e) {
            return false;
        }
    }

    public static void main(String[] args) {
        // Entry point; nothing to do as per the specification
    }
}