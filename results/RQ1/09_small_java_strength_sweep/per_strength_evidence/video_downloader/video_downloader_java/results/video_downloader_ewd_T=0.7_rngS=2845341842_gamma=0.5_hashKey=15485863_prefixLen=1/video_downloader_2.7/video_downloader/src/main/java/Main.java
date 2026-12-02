import java.util.ArrayList;
import java.util.List;
import java.net.URI;
import java.net.URISyntaxException;

public class Main {
    public static void main(String[] args) {
        // Entry point for the application, no IO or external services
    }

    public static boolean isValidUrl(String url) {
        try {
            URI uri = new URI(url);
            String scheme = uri.getScheme();
            String host = uri.getHost();
            return ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) && host != null && !host.isEmpty();
        } catch (URISyntaxException e) {
            return false;
        }
    }

    public static class Downloader {
        private List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            tasks = new ArrayList<>();
            activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }
            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task newTask = new Task(request.getUrl(), safeOutputName, request.getFormat());
            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getOutputName().equals(safeOutputName)) {
                    safeOutputName = addCollisionSuffix(safeOutputName);
                    newTask.setOutputName(safeOutputName);
                }
            }
            tasks.add(newTask);
            return newTask;
        }

        private String normalizeOutputName(String desiredOutputName, Format format) {
            desiredOutputName = desiredOutputName.toLowerCase(java.util.Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
            int lastDotIndex = desiredOutputName.lastIndexOf('.');
            if (lastDotIndex != -1) {
                desiredOutputName = desiredOutputName.substring(0, lastDotIndex) + "." + format.name().toLowerCase();
            } else {
                desiredOutputName += "." + format.name().toLowerCase();
            }
            return desiredOutputName;
        }

        private String addCollisionSuffix(String outputName) {
            int lastDotIndex = outputName.lastIndexOf('.');
            String baseName = outputName.substring(0, lastDotIndex);
            String extension = outputName.substring(lastDotIndex);
            int suffix = 1;
            while (true) {
                String candidateName = baseName + "_" + suffix + extension;
                if (tasks.stream().noneMatch(task -> task.getOutputName().equals(candidateName))) {
                    return candidateName;
                }
                suffix++;
            }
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
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    int currentProgress = activeTask.getProgress();
                    if (currentProgress < 100) {
                        activeTask.setProgress(currentProgress + 25 > 100 ? 100 : currentProgress + 25);
                        if (activeTask.getProgress() == 100) {
                            activeTask.setStatus(TaskStatus.COMPLETED);
                            activeIndex = -1;
                        }
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (activeIndex >= 0 && tasks.get(activeIndex) == task) {
                    activeIndex = -1;
                }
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
        private final String outputName;
        private final Format format;

        public Task(String url, String outputName, Format format) {
            this.status = TaskStatus.PENDING;
            this.progress = 0;
            this.outputName = outputName;
            this.format = format;
        }

        public TaskStatus getStatus() {
            return status;
        }

        public void setStatus(TaskStatus status) {
            this.status = status;
        }

        public int getProgress() {
            return progress;
        }

        public void setProgress(int progress) {
            this.progress = progress;
        }

        public String getOutputName() {
            return outputName;
        }

        public void setOutputName(String outputName) {
            throw new UnsupportedOperationException("Cannot change output name");
        }

        public Format getFormat() {
            return format;
        }

        public void setFormat(Format format) {
            throw new UnsupportedOperationException("Cannot change format");
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}