import java.util.*;
import java.util.regex.*;

public class Main {

    public static void main(String[] args) {
        // Starts and returns normally without IO or external services
    }

    public static boolean isValidUrl(String url) {
        if (url == null || url.trim().isEmpty()) {
            return false;
        }
        String regex = "https?:\\/\\/(?!$)[^?]+";
        Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(url.trim());
        return matcher.find();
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
            String normalizedName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            for (int i = 0; ; i++) {
                String candidate = (i == 0) ? normalizedName : insertSuffix(normalizedName, "_" + i);
                boolean conflict = false;
                for (Task task : tasks) {
                    if (task.getOutputName().equals(candidate)) {
                        conflict = true;
                        break;
                    }
                }
                if (!conflict) {
                    Task newTask = new Task(request.getUrl(), candidate, request.getFormat());
                    tasks.add(newTask);
                    return newTask;
                }
            }
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).status = TaskStatus.RUNNING;
                        tasks.get(i).progress = 0;
                        activeIndex = i;
                        return;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.CANCELED) {
                    activeIndex = -1;
                } else {
                    int newProgress = activeTask.progress + 25;
                    if (newProgress <= 100) {
                        activeTask.progress = newProgress;
                    }
                    if (activeTask.progress == 100) {
                        activeTask.status = TaskStatus.COMPLETED;
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.CANCELED ||
                task.getStatus() == TaskStatus.COMPLETED) {
                return false;
            }
            if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                activeIndex = -1;
            }
            task.status = TaskStatus.CANCELED;
            return true;
        }

        private String normalizeOutputName(String name, Format format) {
            if (name == null || name.trim().isEmpty()) {
                return format.toString().toLowerCase();
            }
            String normalName = name.toLowerCase()
                                  .replaceAll("[^a-z0-9._-]+", "_");
            if (!Pattern.compile("[^.]+$").matcher(normalName).matches()) {
                normalName += "." + format.toString().toLowerCase();
            } else {
                String prefix = name.substring(0, normalName.length() - format.toString().length() - 1);
                String existingExt = name.substring(prefix.length() + 1).toLowerCase();
                if (!format.name().toLowerCase().equals(existingExt)) {
                    normalName = prefix + "." + format.toString().toLowerCase();
                }
            }
            return normalName;
        }

        private String insertSuffix(String name, String suffix) {
            int extPos = name.lastIndexOf('.');
            if (extPos == -1) {
                return name + suffix;
            }
            return name.substring(0, extPos) + suffix + name.substring(extPos);
        }
    }

    public static class DownloadRequest {
        private final String url;
        private final Format format;
        private final String desiredOutputName;

        public DownloadRequest(String url, Format format, String desiredOutputName) {
            this.url = url;
            this.format = format;
            this.desiredOutputName = (desiredOutputName == null) ? "" : desiredOutputName;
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
        private String status;
        private int progress;
        private final String outputName;
        private final String url;
        private final Format format;

        public Task(String url, String outputName, Format format) {
            this.url = url;
            this.format = format;
            this.status = TaskStatus.PENDING.toString();
            this.progress = 0;
            this.outputName = outputName;
        }

        public TaskStatus getStatus() {
            return TaskStatus.valueOf(status);
        }

        public int getProgress() {
            return progress;
        }

        public String getOutputName() {
            return outputName;
        }
    }

    public static enum Format {
        MP4, WEBM
    }

    public static enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}