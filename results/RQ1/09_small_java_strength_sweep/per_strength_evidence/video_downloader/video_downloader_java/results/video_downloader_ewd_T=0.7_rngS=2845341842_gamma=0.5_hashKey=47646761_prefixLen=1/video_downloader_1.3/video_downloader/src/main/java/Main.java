import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        // Entry point, does nothing except satisfy the protocol
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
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

        public Task(TaskStatus status, int progress, String outputName, Format format) {
            this.status = status;
            this.progress = progress;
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

        public void setStatus(TaskStatus status) {
            this.status = status;
        }

        public void setProgress(int progress) {
            this.progress = progress;
        }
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

            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task newTask = new Task(TaskStatus.PENDING, 0, normalizedOutputName, request.getFormat());

            // Handle name collision
            int counter = 1;
            for (Task task : tasks) {
                if (task.getOutputName().equals(normalizedOutputName)) {
                    String baseName = normalizedOutputName.substring(0, normalizedOutputName.lastIndexOf('.'));
                    String extension = normalizedOutputName.substring(normalizedOutputName.lastIndexOf('.'));
                    normalizedOutputName = baseName + "_" + counter + extension;
                    counter++;
                }
            }

            newTask.setOutputName(normalizedOutputName);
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
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    int newProgress = activeTask.getProgress() + 25;
                    if (newProgress <= 100) {
                        activeTask.setProgress(newProgress);
                    }
                    if (activeTask.getProgress() == 100) {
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
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private void setOutputName(String outputName) {
            // This method is used to handle name collision
            for (Task task : tasks) {
                if (task.getOutputName().equals(outputName)) {
                    String baseName = outputName.substring(0, outputName.lastIndexOf('.'));
                    String extension = outputName.substring(outputName.lastIndexOf('.'));
                    task.setOutputName(baseName + "_1" + extension);
                }
            }
        }
    }

    public static boolean isValidUrl(String url) {
        Pattern pattern = Pattern.compile("^(http|https):\\/\\/(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,}(?:\\/[^\\s]*)?$");
        Matcher matcher = pattern.matcher(url);
        return matcher.matches();
    }

    private static String normalizeOutputName(String desiredOutputName, Format format) {
        String name = desiredOutputName.toLowerCase(Locale.ROOT);
        name = name.replaceAll("[^a-z0-9._-]", "_");
        String extension = "." + format.toString().toLowerCase(Locale.ROOT);
        if (!name.endsWith(extension)) {
            name += extension;
        }
        return name;
    }
}