import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // No IO or external services; does not leave persistent state affecting tests.
    }

    public static boolean isValidUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        url = url.toLowerCase(Locale.ROOT);
        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            return false;
        }
        String host = url.substring(url.startsWith("https://") ? 8 : 7);
        int endIndex = host.indexOf('/');
        if (endIndex != -1) {
            host = host.substring(0, endIndex);
        }
        return !host.isEmpty();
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
            String normalizedOutputName = safeNormalize(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(normalizedOutputName, request.getFormat());
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        activeIndex = i;
                        tasks.get(activeIndex).status = TaskStatus.RUNNING;
                        return;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.CANCELED) {
                    activeIndex = -1;
                } else if (activeTask.progress < 100) {
                    activeTask.progress += 25;
                    if (activeTask.progress >= 100) {
                        activeTask.progress = 100;
                        activeTask.status = TaskStatus.COMPLETED;
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.status = TaskStatus.CANCELED;
                if (task == tasks.get(activeIndex)) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String safeNormalize(String name, Format format) {
            name = Normalizer.normalize(name, Normalizer.Form.NFKD).toLowerCase(Locale.ROOT);
            name = name.replaceAll("[^a-z0-9._-]", "_");
            String baseName = name;
            String ext = "." + format.toString().toLowerCase(Locale.ROOT);
            int index = 0;
            while (true) {
                String finalName = index == 0 ? baseName + ext : baseName + "_" + index + ext;
                boolean collision = false;
                for (Task task : tasks) {
                    if (task.getOutputName().equals(finalName)) {
                        collision = true;
                        break;
                    }
                }
                if (!collision) {
                    return finalName;
                }
                index++;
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
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}