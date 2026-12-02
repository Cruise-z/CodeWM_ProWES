import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        // Main entry point, starts and returns normally without IO or external services.
    }

    public static boolean isValidUrl(String url) {
        // Validates URL to ensure it starts with http or https and has a non-empty host.
        if (url == null || url.isEmpty()) {
            return false;
        }
        String regex = "^(http|https)://[^\\s/$.?#].[^\\s]*$";
        Pattern pattern = Pattern.compile(regex);
        return pattern.matcher(url).matches();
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
            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(normalizedOutputName, request.getFormat());
            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getOutputName().equals(normalizedOutputName)) {
                    normalizedOutputName = appendCollisionSuffix(normalizedOutputName);
                    task.setOutputName(normalizedOutputName);
                    break;
                }
            }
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
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    if (activeTask.getProgress() < 100) {
                        activeTask.setProgress(activeTask.getProgress() + 25);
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
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String appendCollisionSuffix(String outputName) {
            int underscoreIndex = outputName.lastIndexOf('_');
            int dotIndex = outputName.lastIndexOf('.');
            if (underscoreIndex != -1 && underscoreIndex > dotIndex) {
                String prefix = outputName.substring(0, underscoreIndex);
                String suffix = outputName.substring(underscoreIndex + 1, dotIndex);
                String extension = outputName.substring(dotIndex);
                int number = Integer.parseInt(suffix) + 1;
                return prefix + "_" + number + extension;
            } else {
                String prefix = outputName.substring(0, dotIndex);
                String extension = outputName.substring(dotIndex);
                return prefix + "_1" + extension;
            }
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
            this.outputName = outputName;
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    private static String normalizeOutputName(String desiredOutputName, Format format) {
        String safeName = desiredOutputName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
        int dotIndex = safeName.lastIndexOf('.');
        if (dotIndex == -1) {
            return safeName + "." + format.name().toLowerCase(Locale.ROOT);
        } else {
            String namePart = safeName.substring(0, dotIndex);
            String extensionPart = safeName.substring(dotIndex + 1);
            return namePart + "." + format.name().toLowerCase(Locale.ROOT);
        }
    }
}