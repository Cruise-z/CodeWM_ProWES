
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
                throw new IllegalArgumentException("Invalid URL: " + request.getUrl());
            }
            String normalizedOutputName = generateNormalizedFileName(request.getDesiredOutputName(), request.getFormat().toString().toLowerCase(Locale.ROOT));

            Task newTask = new Task(request.getFormat(), normalizedOutputName);
            tasks.add(newTask);
            return newTask;
        }

        private String generateNormalizedFileName(String desiredOutputName, String formatExtension) {
            StringBuilder safeFileNameBuilder = new StringBuilder();
            for (char c : desiredOutputName.toLowerCase(Locale.ROOT).toCharArray()) {
                if ((c >= 'a' && c <= 'z') || (c >= '0' && c <= '9') || c == '.' || c == '_' || c == '-' || c == '.') {
                    safeFileNameBuilder.append(c);
                } else {
                    safeFileNameBuilder.append('_');
                }
            }
            safeFileNameBuilder.setLength(safeFileNameBuilder.length() - safeFileNameBuilder.reverse().indexOf('.'));
            safeFileNameBuilder.reverse();

            if (safeFileNameBuilder.indexOf(".") == -1 || !safeFileNameBuilder.substring(safeFileNameBuilder.indexOf(".") + 1)
                                                                 .equals(formatExtension)) {
                safeFileNameBuilder.append(".").append(formatExtension);
            }
            int counter = 0;
            String baseName = safeFileNameBuilder.toString();
            while (!addOutputFileName(baseName)) {
                baseName = safeFileNameBuilder.substring(0, safeFileNameBuilder.indexOf("."))
                               + "_" + (++counter) + "."
                               + formatExtension;
            }
            return baseName;
        }

        private synchronized boolean addOutputFileName(String fileName) {
            if (!outputNames.contains(fileName)) {
                outputNames.add(fileName);
                return true;
            }
            return false;
        }

        public void tick() {
            if (activeIndex == -1 || tasks.get(activeIndex).getStatus() == TaskStatus.COMPLETED ||
                tasks.get(activeIndex).getStatus() == TaskStatus.CANCELED) {
                for (int i = 0; i < tasks.size(); ++i) {
                    Task t = tasks.get(i);
                    if (t.getStatus() == TaskStatus.PENDING) {
                        t.start();
                        this.activeIndex = i;
                        return;
                    }
                }
            }
            if (activeIndex != -1) {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    activeTask.incrementProgress();
                    if (activeTask.getProgress() == 100) {
                        this.activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (tasks.contains(task)) {
                return task.cancel();
            }
            return false;
        }
    }

    public static boolean isValidUrl(String url) {
        try {
            URI uri = new URI(url);
            if ((uri.getScheme().equalsIgnoreCase("http") || uri.getScheme().equalsIgnoreCase("https"))
                && uri.getHost() != null && uri.getHost().length() > 0) {
                return true;
            }
            return false;
        } catch (URISyntaxException e) {
            return false;
        }
    }

    public static void main(String[] args) {
        // Entry point to ensure proper startup and shutdown of the program.
        Downloader downloader = new Downloader();
        DownloadRequest request1 = new DownloadRequest("http://example.com", Format.MP4, "Demo_File");
        DownloadRequest request2 = new DownloadRequest("https://example.com/path/to/resource", Format.WEBM, "Demo_File");

        Task task1 = downloader.enqueue(request1);
        Task task2 = downloader.enqueue(request2);

        for (int i = 0; i < 6; i++) {  // Simulate six ticks
            if (i == 2) downloader.cancel(task1);  // Cancel the task1 at the 3rd tick
            downloader.tick();
        }
    }
}