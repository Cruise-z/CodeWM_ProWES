import java.util.*;
import java.util.regex.*;

public class Main {

    public static void main(String[] args) {
        // Starts and returns normally without IO or external services
    }

    public static boolean isValidUrl(String url) {
        if (url == null || url.isEmpty()) {
            return false;
        }
        String regex = "https?://" +          // scheme
                     "(?=(.*\\.)*[a-zA-Z])" +  // contains at least one dot and letter
                     "(?=(.*:)?//[^:/?#]+)" +  // contains host
                     ".*";
        return Pattern.compile(regex).matcher(url).matches();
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
            String normalizedOutputName = normalizeOutputName(request);
            Task newTask = new Task(normalizedOutputName, request.getFormat());
            for (int i = 0; ; i++) {
                String candidateName = (i == 0) 
                    ? normalizedOutputName 
                    : normalizedOutputName.replace("." + request.getFormat().name().toLowerCase(), "_" + i + "." + request.getFormat().name().toLowerCase());
                boolean unique = true;
                for (Task task : tasks) {
                    if (task.getOutputName().equals(candidateName)) {
                        unique = false;
                        break;
                    }
                }
                if (unique) {
                    newTask.setOutputName(candidateName);
                    break;
                }
            }
            newTask.setStatus(TaskStatus.PENDING);
            tasks.add(newTask);
            return newTask;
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
                if (tasks.get(activeIndex).getStatus() == TaskStatus.CANCELED) {
                    tasks.get(activeIndex).setProgress(tasks.get(activeIndex).getProgress());
                    findNextActiveTask();
                } else if (tasks.get(activeIndex).getProgress() < 100) {
                    tasks.get(activeIndex).setProgress(Math.min(tasks.get(activeIndex).getProgress() + 25, 100));
                    if (tasks.get(activeIndex).getProgress() == 100) {
                        tasks.get(activeIndex).setStatus(TaskStatus.COMPLETED);
                        findNextActiveTask();
                    }
                }
            }
        }

        private void findNextActiveTask() {
            for (int i = 0; i < tasks.size(); i++) {
                if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                    tasks.get(i).setStatus(TaskStatus.RUNNING);
                    tasks.get(i).setProgress(0);
                    activeIndex = i;
                    return;
                }
            }
            activeIndex = -1;
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (activeIndex >= 0 && tasks.get(activeIndex).equals(task)) {
                    findNextActiveTask();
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
        private String outputName;
        private final Format format;

        public Task(String outputName, Format format) {
            this.status = TaskStatus.PENDING;
            this.progress = 0;
            this.outputName = null;
            this.format = format;
            setOutputName(outputName); // Normalize the output name upon task creation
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
            this.outputName = normalizeOutputName(outputName, format);
        }

        private String normalizeOutputName(String name, Format format) {
            if (name == null || name.isEmpty()) {
                return "";
            }
            String regex = "[^a-z0-9._-]";
            String normalizedName = name.toLowerCase(Locale.ROOT).replaceAll(regex, "_");
            String fileExtension = format.name().toLowerCase();
            if (normalizedName.endsWith("." + fileExtension)) {
                return normalizedName;
            } else {
                return normalizedName + "." + fileExtension;
            }
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}