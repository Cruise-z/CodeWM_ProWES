import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // No IO or external service usage; simply exits normally
    }

    public static boolean isValidUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        url = url.toLowerCase(Locale.ROOT);
        return (url.startsWith("http://") || url.startsWith("https://"))
                && url.contains("//")
                && url.substring(url.indexOf("//") + 2).contains(".");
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
                throw new IllegalArgumentException("Invalid URL");
            }
            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());

            Task task = new Task(TaskStatus.PENDING, 0, safeOutputName, request.getFormat());
            if (!isNameUnique(task)) {
                safeOutputName = handleNameCollision(safeOutputName);
                task.setOutputName(safeOutputName);
            }
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() != TaskStatus.RUNNING) {
                activeIndex = -1;
            }
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        activeIndex = i;
                        tasks.get(activeIndex).setStatus(TaskStatus.RUNNING);
                        tasks.get(activeIndex).setProgress(0);
                        break;
                    }
                }
            } else {
                Task task = tasks.get(activeIndex);
                if (task.getStatus() == TaskStatus.RUNNING) {
                    if (task.getProgress() < 100) {
                        task.setProgress(task.getProgress() + 25);
                    }
                    if (task.getProgress() >= 100) {
                        task.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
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

        private boolean isNameUnique(Task task) {
            for (Task t : tasks) {
                if (!t.equals(task) && t.getOutputName().equals(task.getOutputName())) {
                    return false;
                }
            }
            return true;
        }

        private String handleNameCollision(String baseName) {
            String[] parts = baseName.split("\\.");
            String namePart = parts[0];
            String extensionPart = (parts.length > 1) ? parts[1] : "";
            String suffix = "_1";

            String proposedName = namePart + suffix + ((extensionPart != null && !extensionPart.isEmpty()) ? "." + extensionPart : "");
            int counter = 1;
            while (isNameUsed(proposedName)) {
                counter++;
                proposedName = namePart + "_" + counter + ((extensionPart != null && !extensionPart.isEmpty()) ? "." + extensionPart : "");
            }
            return proposedName;
        }

        private boolean isNameUsed(String proposedName) {
            for (Task task : tasks) {
                if (task.getOutputName().equals(proposedName)) {
                    return true;
                }
            }
            return false;
        }

        private String normalizeOutputName(String desiredOutputName, Format format) {
            if (desiredOutputName == null) {
                desiredOutputName = "";
            }
            desiredOutputName = desiredOutputName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);

            if (!desiredOutputName.endsWith(format.name().toLowerCase(Locale.ROOT))) {
                desiredOutputName += "." + format.name().toLowerCase(Locale.ROOT);
            }
            return desiredOutputName;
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
        private String outputName;
        private Format format;

        public Task(TaskStatus status, int progress, String outputName, Format format) {
            this.status = status;
            this.progress = progress;
            this.outputName = outputName;
            this.format = format;
        }

        public TaskStatus getStatus() {
            return status;
        }

        public void setStatus(TaskStatus status) {
            if (status != TaskStatus.CANCELED || this.status == TaskStatus.RUNNING) {
                this.status = status;
            }
        }

        public int getProgress() {
            return progress;
        }

        public void setProgress(int progress) {
            if (status != TaskStatus.CANCELED) {
                this.progress = progress;
            }
        }

        public String getOutputName() {
            return outputName;
        }

        public void setOutputName(String outputName) {
            if (!isCompleted()) {
                this.outputName = outputName;
            }
        }

        public Format getFormat() {
            return format;
        }

        private boolean isCompleted() {
            return status == TaskStatus.COMPLETED || status == TaskStatus.CANCELED;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Task)) {
                return false;
            }
            Task other = (Task) obj;
            return outputName.equals(other.outputName);
        }

        @Override
        public int hashCode() {
            return outputName.hashCode();
        }

    }

    public static enum Format {
        MP4, WEBM;
    }

    public static enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED;
    }
}