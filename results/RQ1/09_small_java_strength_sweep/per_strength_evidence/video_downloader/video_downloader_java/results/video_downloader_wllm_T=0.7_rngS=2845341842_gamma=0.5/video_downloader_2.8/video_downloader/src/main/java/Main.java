import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        // No IO or external services; just returns normally
    }

    public static boolean isValidUrl(String url) {
        // URL validation: http/https with nonempty host
        String[] schemes = {"http://", "https://"};
        for (String scheme : schemes) {
            if (url.startsWith(scheme)) {
                String remaining = url.substring(scheme.length());
                int index = remaining.indexOf('/');
                if (index == -1) {
                    return !remaining.isEmpty();
                } else {
                    return !remaining.substring(0, index).isEmpty();
                }
            }
        }
        return false;
    }

    public static class Downloader {
        private final List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            tasks = new ArrayList<>();
            activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }
            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat().toString().toLowerCase(Locale.ROOT));
            Task task = new Task(request, safeOutputName);
            for (Task t : tasks) {
                if (t.getOutputName().equals(safeOutputName)) {
                    safeOutputName = safeOutputName.replaceFirst("(\\.[^.]+)$", "_1$1");
                    task.setOutputName(safeOutputName);
                    break;
                }
            }
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
                Task task = tasks.get(activeIndex);
                if (task.getProgress() < 100) {
                    task.setProgress(task.getProgress() + 25);
                }
                if (task.getProgress() == 100) {
                    task.setStatus(TaskStatus.COMPLETED);
                    activeIndex = -1;
                }
            } else {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).setStatus(TaskStatus.RUNNING);
                        tasks.get(i).setProgress(0);
                        activeIndex = i;
                        break;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                return true;
            }
            return false;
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
        private final DownloadRequest request;
        private String outputName;

        public Task(DownloadRequest request, String safeOutputName) {
            this.request = request;
            this.outputName = safeOutputName;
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

        private void setStatus(TaskStatus status) {
            if (this.status == TaskStatus.COMPLETED || this.status == TaskStatus.CANCELED) {
                return;
            }
            this.status = status;
        }

        private void setProgress(int progress) {
            if (this.status == TaskStatus.COMPLETED || this.status == TaskStatus.CANCELED) {
                return;
            }
            this.progress = Math.min(progress, 100);
        }

        private void setOutputName(String outputName) {
            this.outputName = outputName;
        }
    }

    public static class Format {
        private final String name;

        private Format(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }

        public static final Format MP4 = new Format("MP4");
        public static final Format WEBM = new Format("WEBM");
    }

    public static class TaskStatus {
        private final String name;

        private TaskStatus(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }

        public static final TaskStatus PENDING = new TaskStatus("PENDING");
        public static final TaskStatus RUNNING = new TaskStatus("RUNNING");
        public static final TaskStatus COMPLETED = new TaskStatus("COMPLETED");
        public static final TaskStatus CANCELED = new TaskStatus("CANCELED");
    }

    private static String normalizeOutputName(String desiredName, String formatExtension) {
        String safeName = desiredName.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
        return safeName.replaceAll("\\.[^.]+$", "") + "." + formatExtension;
    }
}