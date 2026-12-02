import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        // Entry point that does nothing but return
    }

    public static boolean isValidUrl(String url) {
        try {
            URI uri = new URI(url);
            return (uri.getScheme().equals("http") || uri.getScheme().equals("https")) && !uri.getHost().isEmpty();
        } catch (URISyntaxException e) {
            return false;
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
                throw new IllegalArgumentException("Invalid URL: " + request.getUrl());
            }

            String normalizedOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat().toString().toLowerCase(Locale.ROOT));

            Task newTask = new Task(normalizedOutputName, request.getFormat(), TaskStatus.PENDING, 0);
            tasks.add(newTask);

            return newTask;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getProgress() < 100) {
                    activeTask.setProgress(activeTask.getProgress() + 25);
                    if (activeTask.getProgress() == 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            } else {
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

        private String normalizeOutputName(String desiredName, String format) {
            String unsafeCharacterRegex = "[^a-z0-9._-]";
            String normalizedName = desiredName.toLowerCase(Locale.ROOT).replaceAll(unsafeCharacterRegex, "_");
            String nameWithoutExtension = normalizedName.substring(0, normalizedName.lastIndexOf('.')) + "_";
            String extension = format;

            String result = normalizedName + "." + extension;
            Set<String> existingNames = new HashSet<>();
            for (Task task : tasks) {
                existingNames.add(task.getOutputName());
            }

            int counter = 1;
            while (existingNames.contains(result)) {
                result = nameWithoutExtension + "_" + counter + "." + extension;
                counter++;
            }

            return result;
        }
    }

    public static class DownloadRequest {
        private final String url;
        private final Format format;
        private final String desiredOutputName;

        public DownloadRequest(String url, Format format, String desiredOutputName) {
            this.url = Objects.requireNonNull(url);
            this.format = Objects.requireNonNull(format);
            this.desiredOutputName = Objects.requireNonNull(desiredOutputName);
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

        public Task(String outputName, Format format, TaskStatus status, int progress) {
            this.outputName = Objects.requireNonNull(outputName);
            this.format = Objects.requireNonNull(format);
            this.status = Objects.requireNonNull(status);
            this.progress = progress;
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
            this.progress = Math.min(progress, 100);
        }
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }
}