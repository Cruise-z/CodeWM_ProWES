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
        String regex = "https?://[a-zA-Z0-9.-]+(:\\d+)?(/.*)?";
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
            String desiredName = safeFileName(request.getDesiredOutputName(), request.getFormat().name());
            Task newTask = new Task(desiredName, request.getFormat());
            for (Task task : tasks) {
                if (task.getOutputName().equals(desiredName)) {
                    String collisionName = handleCollision(tasks, desiredName);
                    newTask = new Task(collisionName, request.getFormat());
                    break;
                }
            }
            newTask.setStatus(TaskStatus.PENDING);
            newTask.setProgress(0);
            tasks.add(newTask);
            return newTask;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.CANCELED) {
                tasks.get(activeIndex).setProgress(tasks.get(activeIndex).getProgress());
            } else if (activeIndex == -1) {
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
                    tasks.get(activeIndex).setProgress(newProgress);
                    if (newProgress == 100) {
                        tasks.get(activeIndex).setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                task.setProgress(task.getProgress());
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String handleCollision(List<Task> tasks, String desiredName) {
            int duplicateCounter = 1;
            String collisionName = "";
            while (true) {
                collisionName = desiredName.replace("." + Format.MP4.toString(), "_" + duplicateCounter + "." + Format.MP4.toString())
                                          .replace("." + Format.WEBM.toString(), "_" + duplicateCounter + "." + Format.WEBM.toString());
                boolean isUnique = true;
                for (Task task : tasks) {
                    if (task.getOutputName().equals(collisionName)) {
                        isUnique = false;
                        break;
                    }
                }
                if (isUnique) {
                    break;
                }
                duplicateCounter++;
            }
            return collisionName;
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
        private String outputName;
        private Format format;
        private TaskStatus status;
        private int progress;

        public Task(String outputName, Format format) {
            this.outputName = outputName;
            this.format = format;
            this.status = TaskStatus.PENDING;
            this.progress = 0;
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

    public static enum Format {
        MP4,
        WEBM
    }

    public static enum TaskStatus {
        PENDING,
        RUNNING,
        COMPLETED,
        CANCELED
    }

    private static String safeFileName(String name, String format) {
        String safe = name.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
        return safe.replaceAll("\\.[^.]*$", "") + "." + format.toLowerCase(Locale.ROOT);
    }
}