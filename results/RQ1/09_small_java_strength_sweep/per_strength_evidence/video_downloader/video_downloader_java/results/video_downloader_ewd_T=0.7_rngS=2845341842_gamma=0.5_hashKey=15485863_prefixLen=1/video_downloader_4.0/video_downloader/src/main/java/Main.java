import java.net.URI;
import java.net.URISyntaxException;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // Main entry point - does nothing and exits without IO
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
            while (true) {
                if (!isDuplicateName(safeOutputName)) {
                    Task newTask = new Task(request, safeOutputName, TaskStatus.PENDING);
                    tasks.add(newTask);
                    return newTask;
                }
                safeOutputName = addCollisionSuffix(safeOutputName, request.getFormat());
            }
        }

        private boolean isDuplicateName(String name) {
            for (Task task : tasks) {
                if (task.getOutputName().equals(name)) {
                    return true;
                }
            }
            return false;
        }

        private String addCollisionSuffix(String name, Format format) {
            int underscoreIndex = name.lastIndexOf('_');
            int numberIndex = name.lastIndexOf('.');  // find last dot for extension
            int collisionNumber = 1;

            if (underscoreIndex > -1 && numberIndex > underscoreIndex) {
                String suffix = name.substring(underscoreIndex + 1, numberIndex);
                try {
                    collisionNumber = Integer.parseInt(suffix) + 1;
                } catch (NumberFormatException e) {
                    // Ignore and use default suffix
                }
                name = name.substring(0, underscoreIndex) + "_" + collisionNumber + name.substring(numberIndex);
            } else {
                name = name.substring(0, numberIndex) + "_1" + name.substring(numberIndex);
            }

            return name;
        }

        private String normalizeOutputName(String name, Format format) {
            name = name.toLowerCase(Locale.ROOT);
            name = name.replaceAll("[^a-z0-9._-]+", "_");
            int lastDotIndex = name.lastIndexOf('.');

            if (lastDotIndex == -1) {
                name += '.' + format.name().toLowerCase(Locale.ROOT);
            } else {
                name = name.substring(0, lastDotIndex) + '.' + format.name().toLowerCase(Locale.ROOT);
            }

            return name;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).start();
                        activeIndex = i;
                        break;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING && !activeTask.isCanceled()) {
                    if (activeTask.increaseProgress()) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (activeIndex >= 0 && task == tasks.get(activeIndex)) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

    }

    public static class DownloadRequest {
        private String url;
        private Format format;
        private String desiredOutputName;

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
        private String outputName;
        private boolean canceled;

        public Task(DownloadRequest request, String safeOutputName, TaskStatus status) {
            this.outputName = safeOutputName;
            this.status = status;
            this.progress = 0;
            this.canceled = false;
        }

        private void setStatus(TaskStatus status) {
            this.status = status;
        }

        private boolean isCanceled() {
            return canceled;
        }

        private boolean increaseProgress() {
            switch (progress) {
                case 0:
                case 25:
                case 50:
                case 75:
                    progress += 25;
                    return false;
                case 100:
                default:
                    return true;
            }
        }

        private void start() {
            setStatus(TaskStatus.RUNNING);
            progress = 0;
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
        MP4,
        WEBM;
    }

    public enum TaskStatus {
        PENDING,
        RUNNING,
        COMPLETED,
        CANCELED;
    }

}