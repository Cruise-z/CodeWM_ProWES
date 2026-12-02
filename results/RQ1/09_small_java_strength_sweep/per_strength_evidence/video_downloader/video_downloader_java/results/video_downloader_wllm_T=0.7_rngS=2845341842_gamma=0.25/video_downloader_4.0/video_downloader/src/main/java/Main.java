
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This entry point does nothing for tests, to ensure no persistent global state is affected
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
            for (Task task : tasks) {
                if (task.getOutputName().equals(safeOutputName)) {
                    String originalExtension = safeOutputName.substring(safeOutputName.lastIndexOf('.')) + "_1";
                    String baseName = safeOutputName.substring(0, safeOutputName.lastIndexOf('.'));
                    safeOutputName = baseName + "_" + originalExtension;
                    break;
                }
            }
            Task task = new Task(safeOutputName, request.getFormat(), TaskStatus.PENDING);
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
                Task task = tasks.get(activeIndex);
                if (task.getProgress() < 100) {
                    task.setProgress(task.getProgress() + 25);
                    if (task.getProgress() == 100) {
                        task.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            } else if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);
                    if (task.getStatus() == TaskStatus.PENDING) {
                        task.setStatus(TaskStatus.RUNNING);
                        task.setProgress(0);
                        activeIndex = i;
                        break;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String normalizeOutputName(String desiredOutputName, Format format) {
            StringBuilder safeName = new StringBuilder();
            for (char c : desiredOutputName.toLowerCase(Locale.ROOT).toCharArray()) {
                if (isUnsafeCharacter(c)) {
                    safeName.append('_');
                } else {
                    safeName.append(c);
                }
            }
            String safeBaseName = safeName.toString();
            return safeBaseName + "." + format.name().toLowerCase(Locale.ROOT);
        }

        private boolean isUnsafeCharacter(char c) {
            return !Character.isLetterOrDigit(c) && c != '_' && c != '.' && c != '-';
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

        public Task(String outputName, Format format, TaskStatus status) {
            this.outputName = outputName;
            this.format = format;
            this.status = status;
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

        public void setStatus(TaskStatus status) {
            this.status = status;
        }

        public void setProgress(int progress) {
            this.progress = progress;
        }
    }

    public static class Format {
        public static final Format MP4 = new Format("MP4");
        public static final Format WEBM = new Format("WEBM");

        private final String name;

        private Format(String name) {
            this.name = name;
        }

        public String name() {
            return name;
        }
    }

    public static class TaskStatus {
        public static final TaskStatus PENDING = new TaskStatus("PENDING");
        public static final TaskStatus RUNNING = new TaskStatus("RUNNING");
        public static final TaskStatus COMPLETED = new TaskStatus("COMPLETED");
        public static final TaskStatus CANCELED = new TaskStatus("CANCELED");

        private final String name;

        private TaskStatus(String name) {
            this.name = name;
        }

        public String name() {
            return name;
        }
    }

    public static boolean isValidUrl(String url) {
        String lowerCaseUrl = url.toLowerCase(Locale.ROOT);
        return (lowerCaseUrl.startsWith("http://") || lowerCaseUrl.startsWith("https://")) &&
               lowerCaseUrl.contains("//") &&
               lowerCaseUrl.split("//")[1].contains(".") &&
               !lowerCaseUrl.split("//")[1].split("/")[0].isEmpty();
    }
}