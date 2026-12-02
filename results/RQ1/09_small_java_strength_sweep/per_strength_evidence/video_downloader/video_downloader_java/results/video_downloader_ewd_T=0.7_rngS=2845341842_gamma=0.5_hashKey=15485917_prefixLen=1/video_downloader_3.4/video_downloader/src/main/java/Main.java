import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // No-op main entry point
    }

    public static boolean isValidUrl(String url) {
        if (url == null || !url.matches("^(http|https):\\/\\/(?!$)[^\\s]+")) {
            return false;
        }
        return true;
    }

    public static class DownloadRequest {
        private String url;
        private Format format;
        private String desiredOutputName;

        public DownloadRequest(String url, Format format, String desiredOutputName) {
            if (!isValidUrl(url)) {
                throw new IllegalArgumentException("Invalid URL");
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
        private String outputName;
        private Format format;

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

        void setStatus(TaskStatus status) {
            this.status = status;
        }

        void setProgress(int progress) {
            this.progress = progress;
        }

        void advanceProgress() {
            if (status == TaskStatus.RUNNING) {
                switch (progress) {
                    case 0:
                        progress = 25;
                        break;
                    case 25:
                        progress = 50;
                        break;
                    case 50:
                        progress = 75;
                        break;
                    case 75:
                        progress = 100;
                        status = TaskStatus.COMPLETED;
                        break;
                }
            }
        }

        void cancel() {
            if (status == TaskStatus.PENDING || status == TaskStatus.RUNNING) {
                status = TaskStatus.CANCELED;
            }
        }
    }

    public static class Downloader {
        private List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            this.tasks = new ArrayList<>();
            this.activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            String safeOutputName = generateSafeOutputName(request.getDesiredOutputName(), request.getFormat());

            Task task = new Task(safeOutputName, request.getFormat());
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).setStatus(TaskStatus.RUNNING);
                        activeIndex = i;
                        tasks.get(activeIndex).advanceProgress();
                        return;
                    }
                }
            } else {
                Task task = tasks.get(activeIndex);
                if (task.getStatus() != TaskStatus.CANCELED) {
                    task.advanceProgress();

                    if (task.getStatus() == TaskStatus.COMPLETED) {
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.cancel();
                if (activeIndex >= 0 && tasks.get(activeIndex) == task) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String generateSafeOutputName(String desiredOutputName, Format format) {
            String safeName = desiredOutputName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);

            if (!safeName.endsWith("." + format.name().toLowerCase(Locale.ROOT))) {
                safeName += "." + format.name().toLowerCase(Locale.ROOT);
            }

            String baseName = safeName.substring(0, safeName.lastIndexOf("."));
            String extension = safeName.substring(safeName.lastIndexOf("."));
            String uniqueName = baseName;
            int counter = 0;

            while (true) {
                boolean collision = false;
                for (Task task : tasks) {
                    if (task.getOutputName().equalsIgnoreCase(uniqueName + extension)) {
                        collision = true;
                        break;
                    }
                }
                if (!collision) {
                    return uniqueName + extension;
                }
                uniqueName = baseName + "_" + (++counter);
            }
        }
    }

    public static enum Format {
        MP4, WEBM;
    }

    public static enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED;
    }
}