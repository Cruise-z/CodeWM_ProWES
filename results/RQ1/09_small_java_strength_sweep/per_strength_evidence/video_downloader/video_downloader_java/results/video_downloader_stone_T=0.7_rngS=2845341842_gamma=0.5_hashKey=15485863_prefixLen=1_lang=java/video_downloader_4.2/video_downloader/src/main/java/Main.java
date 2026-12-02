import java.net.URI;
import java.net.URISyntaxException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // Main entry point, intentionally left empty to meet the requirement of no IO.
    }

    public static boolean isValidUrl(String url) {
        try {
            URI uri = new URI(url);
            return ("http".equalsIgnoreCase(uri.getScheme()) || "https".equalsIgnoreCase(uri.getScheme()))
                    && uri.getHost() != null && !uri.getHost().isEmpty();
        } catch (URISyntaxException e) {
            return false;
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
                throw new IllegalArgumentException("Invalid URL: " + request.getUrl());
            }

            String safeName = sanitizeFilename(request.getDesiredOutputName()) + "."
                    + request.getFormat().toString().toLowerCase(Locale.ROOT);

            int suffix = 0;
            while (true) {
                boolean nameExists = tasks.stream()
                        .anyMatch(task -> task.getOutputName().equals(safeName));
                if (!nameExists) {
                    break;
                }
                suffix++;
                safeName = sanitizeFilename(request.getDesiredOutputName()) + "_" + suffix + "."
                        + request.getFormat().toString().toLowerCase(Locale.ROOT);
            }

            Task newTask = new Task(safeName, request.getFormat());
            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).start();
                        activeIndex = i;
                        return;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    activeTask.tick();
                    if (activeTask.getStatus() == TaskStatus.COMPLETED) {
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.cancel();
                return true;
            }
            return false;
        }

        private String sanitizeFilename(String name) {
            String nfdNormalizedString = Normalizer.normalize(name, Normalizer.Form.NFD);
            StringBuilder safeNameBuilder = new StringBuilder();
            for (char c : nfdNormalizedString.toCharArray()) {
                if (Character.UnicodeBlock.of(c) != Character.UnicodeBlock.COMBINING_DIACRITICAL_MARKS
                        && c >= 0x20 && c <= 0xFFFD) {
                    if (!Character.toString(c).matches("[a-z0-9._-]")) {
                        safeNameBuilder.append('_');
                    } else {
                        safeNameBuilder.append(c);
                    }
                }
            }
            return safeNameBuilder.toString().toLowerCase(Locale.ROOT);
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
            this.outputName = outputName;
            this.format = format;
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

        public void tick() {
            if (status == TaskStatus.RUNNING) {
                if (progress < 100) {
                    progress += 25;
                }
                if (progress >= 100) {
                    status = TaskStatus.COMPLETED;
                }
            }
        }

        public void start() {
            if (status == TaskStatus.PENDING) {
                this.status = TaskStatus.RUNNING;
                this.progress = 0;
            }
        }

        public void cancel() {
            if (status == TaskStatus.RUNNING || status == TaskStatus.PENDING) {
                this.status = TaskStatus.CANCELED;
            }
        }
    }

    public enum Format {
        MP4,
        WEBM
    }

    public enum TaskStatus {
        PENDING,
        RUNNING,
        COMPLETED,
        CANCELED
    }
}