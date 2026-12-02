import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // No IO or external services; does not leave persistent state affecting tests.
    }

    public static boolean isValidUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        String regex = "^(https?)://([^/]+)";
        Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(url);
        return matcher.find();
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
            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task newTask = new Task(normalizedOutputName, request.getFormat());
            for (int i = 0; ; ++i) {
                boolean conflict = false;
                for (Task task : tasks) {
                    if (task.getOutputName().equals(normalizedOutputName)) {
                        conflict = true;
                        break;
                    }
                }
                if (!conflict) {
                    tasks.add(newTask);
                    return newTask;
                }
                normalizedOutputName = incrementOutputNameSuffix(normalizedOutputName);
            }
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.CANCELED) {
                activeIndex = -1;
            }
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); ++i) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).setStatus(TaskStatus.RUNNING);
                        tasks.get(i).setProgress(0);
                        activeIndex = i;
                        return;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getProgress() < 100) {
                    int newProgress = Math.min(activeTask.getProgress() + 25, 100);
                    activeTask.setProgress(newProgress);
                    if (newProgress == 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (activeIndex != -1 && tasks.get(activeIndex).equals(task)) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String incrementOutputNameSuffix(String name) {
            int suffixStart = name.lastIndexOf('_');
            int extensionStart = name.lastIndexOf('.');
            if (suffixStart != -1 && suffixStart < extensionStart) {
                try {
                    int number = Integer.parseInt(name.substring(suffixStart + 1, extensionStart));
                    return name.substring(0, suffixStart + 1) + (number + 1) + name.substring(extensionStart);
                } catch (NumberFormatException e) {
                    // Continue to default behavior
                }
            }
            return name.substring(0, extensionStart) + "_1" + name.substring(extensionStart);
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
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    private static String normalizeOutputName(String name, Format format) {
        if (name == null || name.isEmpty()) {
            name = "download";
        }
        name = name.toLowerCase(Locale.ROOT);
        name = name.replaceAll("[^a-z0-9._-]+", "_");
        String extension = "." + format.name().toLowerCase(Locale.ROOT);
        if (!name.endsWith(extension)) {
            name += extension;
        }
        return name;
    }
}