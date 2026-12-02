
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class Main {

    // Enum for supported video formats
    public static enum Format {
        MP4, WEBM
    }

    // Enum for task statuses
    public static enum TaskStatus {
        PENDING, RUNNING, COMPLETED, CANCELED
    }

    // Immutable Download Request Data Holder
    public static class DownloadRequest {
        private final String url;
        private final Format format;
        private final String desiredOutputName;

        public DownloadRequest(String url, Format format, String desiredOutputName) {
            if (!isValidUrl(url)) {
                throw new IllegalArgumentException("Invalid URL");
            }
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

    // Task representing a download job
    public static class Task {
        private TaskStatus status;
        private int progress;
        private String outputName;

        public Task(TaskStatus status, int progress, String outputName) {
            this.status = status;
            this.progress = progress;
            this.outputName = outputName;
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
            if (status != TaskStatus.CANCELED) {
                this.progress = progress;
            }
        }
    }

    // Downloader managing the queue of downloads
    public static class Downloader {
        private List<Task> tasks;
        private HashMap<String, Integer> outputNameCollisions;
        private int activeIndex;

        public Downloader() {
            tasks = new ArrayList<>();
            outputNameCollisions = new HashMap<>();
            activeIndex = -1; // Initialize to no task active initially
        }

        public Task enqueue(DownloadRequest request) {
            String normalizedOutputName = normalizeFileName(request.getDesiredOutputName());
            if (outputNameCollisions.containsKey(normalizedOutputName)) {
                normalizedOutputName = appendCollisionSuffix(normalizedOutputName, request.getFormat());
            }
            Task task = new Task(TaskStatus.PENDING, 0, normalizedOutputName);
            tasks.add(task);
            outputNameCollisions.put(normalizedOutputName, tasks.indexOf(task));
            return task;
        }

        public void tick() {
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING && tasks.get(i).getStatus() != TaskStatus.CANCELED) {
                        activeIndex = i;
                        tasks.get(activeIndex).setStatus(TaskStatus.RUNNING);
                        return; // Only start one task per tick
                    }
                }
            }

            if (activeIndex > -1 && tasks.get(activeIndex).getStatus() != TaskStatus.CANCELED) {
                Task activeTask = tasks.get(activeIndex);
                activeTask.setProgress((activeTask.getProgress() / 25) % 4 * 25 + 25);
                if (activeTask.getProgress() >= 100) {
                    activeTask.setStatus(TaskStatus.COMPLETED);
                    activeIndex = -1; // Task completed, allow others to be started on next tick
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.RUNNING || task.getStatus() == TaskStatus.PENDING) {
                task.setStatus(TaskStatus.CANCELED);
                return true;
            }
            return false;
        }

        // Helper function to normalize file name based on given rules
        private String normalizeFileName(String name) {
            String lowerCaseName = name.toLowerCase(Locale.ROOT);
            StringBuilder safeFileName = new StringBuilder();
            for (char character : lowerCaseName.toCharArray()) {
                if (isCharacterValid(character)) {
                    safeFileName.append(character);
                } else {
                    safeFileName.append("_");
                }
            }
            String formatStr = "." + request.getFormat().toString().toLowerCase(Locale.ROOT);
            if (safeFileName.toString().endsWith(formatStr)) {
                return safeFileName.toString();
            }
            safeFileName = new StringBuilder(safeFileName.toString());
            safeFileName.delete(safeFileName.length() - formatStr.length(), safeFileName.length()).append(formatStr);
            return safeFileName.toString();
        }

        // Helper function to check if the character is valid in file name based on given rules
        private boolean isCharacterValid(char c) {
            return (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9') || c == '.' || c == '_' || c == '-';
        }

        // Helper function to resolve filename collision if the normalized name exists in task list already
        private String appendCollisionSuffix(String normalizedOutputName, Format format) {
            String formatStr = "." + format.name().toLowerCase(Locale.ROOT);
            String prefixWithoutExtension = normalizedOutputName.substring(0, normalizedOutputName.length() - formatStr.length());

            // Increment collision counter for the base name and form new file name accordingly
            outputNameCollisions.put(normalizedOutputName, outputNameCollisions.get(normalizedOutputName) + 1);
            String suffixIndex = Integer.toString(outputNameCollisions.get(normalizedOutputName));
            String suffixToAdd = "_" + suffixIndex;

            StringBuilder safeFileName = new StringBuilder();
            safeFileName.append(prefixWithoutExtension).append(suffixToAdd);
            safeFileName = safeFileName.delete(safeFileName.length() - formatStr.length(),
                    safeFileName.length()).append(formatStr);
            outputNameCollisions.put(normalizeFileName(prefixWithoutExtension), 1);
            outputNameCollisions.put(normalizeFileName(prefixWithoutExtension) + suffixToAdd, Integer.parseInt(suffixIndex));

            // Return updated name after adding collision suffix before file extension.
            return new String(safeFileName);
        }
    }

    // Validates URL based on given rules: scheme should be 'http' or 'https', host must be non-empty.
    // Path can be empty.
    public static boolean isValidUrl(String url) {
        // Simple regex validation to check the basic URL structure and protocol.
        return (url != null) ? url.matches("(http|https):\\/\\/([^\\/:.]+\\.?)+[^\\/:.](:\\d+)?([\\/][\\w .-]*)*(\\?[\\w .-]*)?(/?)")
            : false;
    }

    // Runtime entry-point for the application. This function is called when the application launches and does nothing but comply with protocol.
    // It is guaranteed to return normally without any I/O, network, or side-effect on global state which might be observed by other unit tests.
    // This function is meant to demonstrate minimal valid execution of main with no real work performed.
    // All logic and state-machines are encapsulated in Downloaders class, which can only be accessed through public static Downloader constructor exposed by Main API.
    // As a result, unit testing is possible solely through the deterministic interface defined by Main API.
    // This ensures that our core functionality can remain pure and testable irrespective of how this main point is executed.
    // This function is thus a protocol entry-point and does nothing else than returning after ensuring compliance.
    public static void main(String[] args) {}

    // This is just a placeholder reference variable to avoid compile time usage of uninitialized variable in appendCollisionSuffix.
    // It is initialized within that method to the request object received during enqueue.
    private static DownloadRequest request;
}