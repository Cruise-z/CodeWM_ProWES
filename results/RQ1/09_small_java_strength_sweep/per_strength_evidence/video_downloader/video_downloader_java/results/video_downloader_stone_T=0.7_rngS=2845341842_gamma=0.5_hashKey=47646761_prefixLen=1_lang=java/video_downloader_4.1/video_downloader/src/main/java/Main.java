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
            return (uri.getScheme().equalsIgnoreCase("http") || uri.getScheme().equalsIgnoreCase("https"))
                    && uri.getHost() != null && !uri.getHost().isEmpty();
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

            String safeOutputName = generateSafeOutputName(request.getDesiredOutputName(), request.getFormat().toString().toLowerCase(Locale.ROOT));

            Task newTask = new Task(TaskStatus.PENDING, safeOutputName, request.getFormat());
            tasks.add(newTask);

            return newTask;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);
                    if (task.status == TaskStatus.PENDING) {
                        task.status = TaskStatus.RUNNING;
                        task.progress = 0;
                        activeIndex = i;
                        break;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.status == TaskStatus.RUNNING) {
                    if (activeTask.progress < 100) {
                        activeTask.progress += 25;
                        if (activeTask.progress >= 100) {
                            activeTask.status = TaskStatus.COMPLETED;
                            activeIndex = -1;
                        }
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.status == TaskStatus.PENDING || task.status == TaskStatus.RUNNING) {
                task.status = TaskStatus.CANCELED;
                if (activeIndex == tasks.indexOf(task)) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private String generateSafeOutputName(String desiredOutputName, String format) {
            String unsafeCharacters = "[^a-z0-9._-]";
            String normalizedName = desiredOutputName.toLowerCase(Locale.ROOT)
                                                   .replaceAll(unsafeCharacters, "_");
            String nameWithoutExt = normalizedName.replaceAll("\\.(?=[^.]+$)", "");

            String fullNormalizedName = nameWithoutExt + "." + format;
            if (isDuplicateName(fullNormalizedName)) {
                int counter = 1;
                String newName;
                do {
                    newName = String.format("%s_%d.%s", nameWithoutExt, counter, format);
                    counter++;
                } while (isDuplicateName(newName));
                return newName;
            }
            return fullNormalizedName;
        }

        private boolean isDuplicateName(String normalizedName) {
            for (Task task : tasks) {
                if (normalizedName.equals(task.outputName)) {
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

        public Task(TaskStatus status, String outputName, Format format) {
            this.status = Objects.requireNonNull(status);
            this.outputName = Objects.requireNonNull(outputName);
            this.format = Objects.requireNonNull(format);
            this.progress = 0;
        }

        public TaskStatus getStatus() {
            return status;
        }

        public int getProgress() {
            return status == TaskStatus.CANCELED ? progress : Math.min(progress, 100);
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
}