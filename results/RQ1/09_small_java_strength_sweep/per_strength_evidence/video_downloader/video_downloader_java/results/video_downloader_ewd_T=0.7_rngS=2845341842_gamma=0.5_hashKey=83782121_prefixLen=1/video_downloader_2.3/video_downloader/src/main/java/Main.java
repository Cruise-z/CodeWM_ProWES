import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        // No IO or external services; does not leave persistent state affecting tests.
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
            Task newTask = new Task(normalizedOutputName, request.getFormat());

            // Handle naming collision
            if (isNameCollision(newTask.getOutputName())) {
                String baseName = newTask.getOutputName().substring(0, newTask.getOutputName().lastIndexOf('.'));
                String extension = newTask.getOutputName().substring(newTask.getOutputName().lastIndexOf('.'));
                for (int i = 1; ; i++) {
                    String candidateName = baseName + "_" + i + extension;
                    if (!isNameCollision(candidateName)) {
                        newTask = new Task(candidateName, request.getFormat());
                        break;
                    }
                }
            }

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
                        return;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() != TaskStatus.CANCELED) {
                    int newProgress = activeTask.getProgress() + 25;
                    if (newProgress > 100) {
                        newProgress = 100;
                    }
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
                if (activeIndex != -1 && tasks.get(activeIndex) == task) {
                    tasks.get(activeIndex).setProgress(tasks.get(activeIndex).getProgress()); // Freeze progress
                    activeIndex = -1; // Allow next task to start
                }
                return true;
            }
            return false;
        }

        private boolean isNameCollision(String name) {
            for (Task task : tasks) {
                if (task.getOutputName().equals(name)) {
                    return true;
                }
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

        public Task(String outputName, Format format) {
            this.status = TaskStatus.PENDING;
            this.progress = 0;
            this.outputName = outputName;
            this.format = format;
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

        public Format getFormat() {
            return format;
        }

        public void setStatus(TaskStatus status) {
            this.status = status;
        }

        public void setProgress(int progress) {
            this.progress = progress;
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    public static boolean isValidUrl(String url) {
        if (url == null) {
            return false;
        }
        String regex = "^(http|https)://[^\\s/$.?#].[^\\s]*$";
        Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
        return pattern.matcher(url).matches();
    }

    private static String normalizeOutputName(String desiredOutputName, Format format) {
        String cleanedName = desiredOutputName.replaceAll("[^a-z0-9._-]", "_").toLowerCase(Locale.ROOT);
        String extension = format.toString().toLowerCase(Locale.ROOT);
        if (!cleanedName.endsWith("." + extension)) {
            if (cleanedName.contains(".")) {
                cleanedName = cleanedName.substring(0, cleanedName.lastIndexOf('.')) + "." + extension;
            } else {
                cleanedName += "." + extension;
            }
        }
        return cleanedName;
    }
}