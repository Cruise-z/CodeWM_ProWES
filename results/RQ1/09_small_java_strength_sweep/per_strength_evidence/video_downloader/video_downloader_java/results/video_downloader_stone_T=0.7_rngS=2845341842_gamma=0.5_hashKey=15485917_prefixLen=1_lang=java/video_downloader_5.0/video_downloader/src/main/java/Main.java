import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // No-op: starts and returns without IO or external dependencies
    }

    public static boolean isValidUrl(String url) {
        if (url == null || !url.matches("^(http|https)://([^\\s:/]+).*")) {
            return false;
        }
        return true;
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

    public static class DownloadTask {
        private String outputName;
        private Format format;
        private TaskStatus status;
        private int progress;

        public DownloadTask(Format format, String outputName) {
            this.outputName = outputName;
            this.format = format;
            this.status = TaskStatus.PENDING;
            this.progress = 0;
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

        public TaskStatus getStatus() {
            return status;
        }

        public int getProgress() {
            return progress;
        }
    }

    public static class Downloader {
        private List<DownloadTask> tasks;
        private int activeIndex;

        public Downloader() {
            this.tasks = new ArrayList<>();
            this.activeIndex = -1;
        }

        public DownloadTask enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }
            String outputName = safeFilename(request.getDesiredOutputName(), request.getFormat());
            DownloadTask task = new DownloadTask(request.getFormat(), outputName);
            tasks.add(task);
            return task;
        }

        public void tick() {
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
                DownloadTask task = tasks.get(activeIndex);
                if (task.getStatus() == TaskStatus.RUNNING) {
                    if (task.getProgress() < 100) {
                        task.setProgress(task.getProgress() + 25);
                        if (task.getProgress() == 100) {
                            task.setStatus(TaskStatus.COMPLETED);
                            activeIndex = -1;
                        }
                    }
                }
            }
        }

        public boolean cancel(DownloadTask task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (task.getStatus() == TaskStatus.RUNNING) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String safeFilename(String originalName, Format format) {
            String safeBaseName = originalName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
            String extension = "." + format.name().toLowerCase(Locale.ROOT);

            String safeName = safeBaseName + extension;
            int suffix = 0;
            while (true) {
                boolean collision = false;
                for (DownloadTask task : tasks) {
                    if (safeName.equals(task.getOutputName())) {
                        suffix++;
                        safeName = safeBaseName + "_" + suffix + extension;
                        collision = true;
                        break;
                    }
                }
                if (!collision) {
                    break;
                }
            }
            return safeName;
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}