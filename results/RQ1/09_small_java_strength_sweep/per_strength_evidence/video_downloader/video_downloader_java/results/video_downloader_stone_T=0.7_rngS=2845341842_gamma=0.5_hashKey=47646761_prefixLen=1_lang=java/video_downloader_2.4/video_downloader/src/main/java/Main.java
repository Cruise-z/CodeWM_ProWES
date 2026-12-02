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
        private final Set<String> usedOutputNames;

        public Downloader() {
            this.tasks = new ArrayList<>();
            this.activeIndex = -1;
            this.usedOutputNames = new HashSet<>();
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL: " + request.getUrl());
            }

            String outputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            if (usedOutputNames.contains(outputName)) {
                outputName = generateUniqueOutputName(outputName);
            }

            Task task = new Task(outputName, request.getFormat());
            tasks.add(task);
            usedOutputNames.add(outputName);
            return task;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == TaskStatus.RUNNING) {
                int progress = tasks.get(activeIndex).getProgress();
                if (progress < 100) {
                    tasks.get(activeIndex).setProgress(progress + 25);
                    if (tasks.get(activeIndex).getProgress() == 100) {
                        tasks.get(activeIndex).setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            } else {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).setStatus(TaskStatus.RUNNING);
                        tasks.get(i).setProgress(0);
                        activeIndex = i;
                        break;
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

        private String normalizeOutputName(String desiredOutputName, Format format) {
            String name = desiredOutputName.toLowerCase(Locale.ROOT)
                                           .replaceAll("[^a-z0-9._-]", "_");
            int lastDotIndex = name.lastIndexOf('.');
            if (lastDotIndex != -1) {
                name = name.substring(0, lastDotIndex);
            }
            return name + "." + format.name().toLowerCase(Locale.ROOT);
        }

        private String generateUniqueOutputName(String baseName) {
            String name = baseName;
            int counter = 1;
            while (usedOutputNames.contains(name)) {
                int lastDotIndex = baseName.lastIndexOf('.');
                if (lastDotIndex != -1) {
                    name = baseName.substring(0, lastDotIndex) + "_" + counter + baseName.substring(lastDotIndex);
                } else {
                    name = baseName + "_" + counter;
                }
                counter++;
            }
            return name;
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

        public Task(String outputName, Format format) {
            this.outputName = Objects.requireNonNull(outputName);
            this.format = Objects.requireNonNull(format);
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
            if (status != TaskStatus.CANCELED) {
                this.progress = Math.min(progress, 100);
            }
        }

        public String getOutputName() {
            return outputName;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Task task = (Task) o;
            return outputName.equals(task.outputName) && format == task.format;
        }

        @Override
        public int hashCode() {
            return Objects.hash(outputName, format);
        }
    }

    public enum Format {
        MP4,
        WEBM
    }

    public enum TaskStatus {
        PENDING,
        RUNNING,
        COMPLETED,
        CANCELED
    }
}