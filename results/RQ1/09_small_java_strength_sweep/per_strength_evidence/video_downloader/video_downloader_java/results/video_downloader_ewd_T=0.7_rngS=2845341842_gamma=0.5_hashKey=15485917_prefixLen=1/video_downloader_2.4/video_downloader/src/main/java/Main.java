import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // No IO or external service calls; simply exits normally.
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
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() != TaskStatus.CANCELED) {
                int progress = tasks.get(activeIndex).getProgress();
                if (progress < 100) {
                    tasks.get(activeIndex).setProgress(progress + 25);
                    if (tasks.get(activeIndex).getProgress() >= 100) {
                        tasks.get(activeIndex).setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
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
                if (activeIndex == tasks.indexOf(task)) {
                    activeIndex = -1;
                }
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

        private String handleNameCollision(String name) {
            String baseName = name.substring(0, name.lastIndexOf("."));
            String extension = name.substring(name.lastIndexOf("."));
            String newName = baseName + "_1" + extension;
            int suffix = 1;
            while (!isNameUnique(newName, extension)) {
                suffix++;
                newName = baseName + "_" + suffix + extension;
            }
            return newName;
        }

        private boolean isNameUnique(String baseName, String extension) {
            for (Task task : tasks) {
                if (task.getOutputName().matches(baseName + "(_\\d+)?\\" + extension)) {
                    return false;
                }
            }
            return true;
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
        private final Format format;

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
            this.status = status;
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
            this.outputName = outputName;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Task)) {
                return false;
            }
            Task task = (Task) obj;
            return outputName.equals(task.outputName);
        }

        @Override
        public int hashCode() {
            return outputName.hashCode();
        }
    }

    public static enum Format {
        MP4, WEBM
    }

    public static enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    private static String normalizeOutputName(String desiredOutputName, Format format) {
        if (desiredOutputName == null || desiredOutputName.isEmpty()) {
            desiredOutputName = "download";
        }
        StringBuilder safeName = new StringBuilder();
        for (char c : desiredOutputName.toLowerCase(Locale.ROOT).toCharArray()) {
            if (Character.isLowerCase(c) || Character.isDigit(c) || c == '.' || c == '_' || c == '-' || c == '.') {
                safeName.append(c);
            } else {
                safeName.append('_');
            }
        }
        String extension = "." + format.name().toLowerCase(Locale.ROOT);
        if (!safeName.toString().endsWith(extension)) {
            safeName.append(extension);
        }
        return safeName.toString();
    }
}