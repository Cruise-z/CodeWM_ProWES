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
                    if (task.getStatus() == TaskStatus.PENDING) {
                        task.status = TaskStatus.RUNNING;
                        task.progress = 0;
                        activeIndex = i;
                        break;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.status != TaskStatus.CANCELED) {
                    int newProgress = Math.min(100, activeTask.getProgress() + 25);
                    activeTask.progress = newProgress;
                    if (newProgress == 100) {
                        activeTask.status = TaskStatus.COMPLETED;
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.status == TaskStatus.PENDING || task.status == TaskStatus.RUNNING) {
                task.status = TaskStatus.CANCELED;
                if (activeTask == task) {
                    activeIndex = -1;
                }
                return true;
            }
            return false;
        }

        private Task getActiveTask() {
            return (activeIndex >= 0 && activeIndex < tasks.size()) ? tasks.get(activeIndex) : null;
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
            this.status = status;
            this.outputName = Objects.requireNonNull(outputName);
            this.format = format;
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
    }

    public enum Format {
        MP4, WEBM
    }

    public enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    private static String generateSafeOutputName(String desiredName, String format) {
        StringBuilder safeBuilder = new StringBuilder();
        desiredName.chars()
                .mapToObj(c -> (char) c)
                .filter(c -> Character.toLowerCase(c) >= 'a' && Character.toLowerCase(c) <= 'z'
                    || Character.isDigit(c) || c == '.' || c == '_' || c == '-')
                .forEach(c -> safeBuilder.append(Character.toLowerCase(c)));

        String baseName = safeBuilder.toString() + "." + format;
        if (baseName.equals("." + format)) {
            baseName = "download." + format;
        }

        return ensureUniqueOutputName(baseName);
    }

    private static String ensureUniqueOutputName(String baseName) {
        int collisionCount = 0;
        Set<String> takenNames = new HashSet<>(); // Simulate a database of taken names
        String nameToTry = baseName;
        while (takenNames.contains(nameToTry)) {
            collisionCount++;
            nameToTry = insertCollisionSuffix(baseName, collisionCount);
        }
        takenNames.add(nameToTry);
        return nameToTry;
    }

    private static String insertCollisionSuffix(String baseName, int collisionCount) {
        int lastDotIndex = baseName.lastIndexOf('.');
        if (lastDotIndex != -1) {
            String nameWithoutExt = baseName.substring(0, lastDotIndex);
            String ext = baseName.substring(lastDotIndex);
            return nameWithoutExt + "_" + collisionCount + ext;
        }
        return baseName + "_" + collisionCount;
    }
}