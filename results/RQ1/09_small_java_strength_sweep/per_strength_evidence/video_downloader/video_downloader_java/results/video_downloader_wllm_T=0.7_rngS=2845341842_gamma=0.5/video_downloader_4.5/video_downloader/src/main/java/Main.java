
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        // No IO or external services; just returns normally without affecting test state.
    }

    public static boolean isValidUrl(String url) {
        // Validate URL scheme and host
        return url.matches("^(http|https)://[a-zA-Z0-9.-]+(?:/[a-zA-Z0-9._]*)*?");
    }

    public static class Downloader {
        private final List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            tasks = new ArrayList<>();
            activeIndex = -1; // No active task initially
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }
            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat());
            Task task = new Task(request, safeOutputName);
            tasks.add(task);
            return task;
        }

        private String normalizeOutputName(String desiredName, Format format) {
            desiredName = desiredName.toLowerCase(Locale.ROOT);
            desiredName = desiredName.replaceAll("[^a-z0-9._-]", "_");
            desiredName = desiredName.replaceFirst("_*$", ""); // Trim trailing underscores

            StringBuilder safeName = new StringBuilder();
            if (desiredName.isEmpty()) {
                safeName.append("download"); // Use 'download' as a fallback if no name is provided
            } else {
                safeName.append(desiredName);
            }
            safeName.append('.').append(format.toString().toLowerCase(Locale.ROOT));

            for (int i = 0; ; i++) {
                if (isNameAvailable(safeName.toString())) {
                    return safeName.toString();
                }
                if (i == 0) {
                    // Replace extension and append '_1'
                    int extensionIndex = safeName.lastIndexOf('.');
                    if (extensionIndex != -1) {
                        safeName = new StringBuilder(safeName.substring(0, extensionIndex)).append("_1")
                            .append('.')
                            .append(format.toString().toLowerCase(Locale.ROOT));
                    } else {
                        safeName = new StringBuilder(safeName.toString()).append("_1");
                    }
                } else {
                    // Replace '_<num>.' pattern and increment number
                    int underscoreIndex = safeName.lastIndexOf('_');
                    int extensionIndex = safeName.lastIndexOf('.');
                    if (underscoreIndex != -1 && underscoreIndex < extensionIndex) {
                        String numberPart = safeName.substring(underscoreIndex + 1, extensionIndex);
                        safeName = new StringBuilder(safeName.substring(0, underscoreIndex + 1))
                            .append(String.valueOf(Integer.parseInt(numberPart) + 1))
                            .append('.')
                            .append(format.toString().toLowerCase(Locale.ROOT));
                    } else {
                        safeName = new StringBuilder(safeName.toString().replaceLast("_\\d+(?=\\.)", "_" + (i + 1)));
                    }
                }
            }
        }

        private boolean isNameAvailable(String safeName) {
            for (Task task : tasks) {
                if (task.getOutputName().equals(safeName)) {
                    return false;
                }
            }
            return true;
        }

        public void tick() {
            if (activeIndex != -1) {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == TaskStatus.CANCELED) {
                    activeIndex = -1; // No active task anymore
                } else if (activeTask.getStatus() == TaskStatus.PENDING) {
                    activeTask.setStatus(TaskStatus.RUNNING);
                } else if (activeTask.getStatus() == TaskStatus.RUNNING) {
                    if (activeTask.getProgress() < 100) {
                        activeTask.setProgress(Math.min(activeTask.getProgress() + 25, 100));
                    } else if (activeTask.getProgress() == 100) {
                        activeTask.setStatus(TaskStatus.COMPLETED);
                        activeIndex = -1; // No active task anymore
                    }
                }
            }
            if (activeIndex == -1) {
                // Start next pending task
                for (int i = 0; i < tasks.size(); i++) {
                    Task task = tasks.get(i);
                    if (task.getStatus() == TaskStatus.PENDING) {
                        task.setProgress(0);
                        task.setStatus(TaskStatus.RUNNING);
                        activeIndex = i;
                        break;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == TaskStatus.PENDING || task.getStatus() == TaskStatus.RUNNING) {
                task.setStatus(TaskStatus.CANCELED);
                if (task == tasks.get(activeIndex)) {
                    activeIndex = -1; // No active task anymore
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
        private final String outputName;
        private final Format format;

        private Task(DownloadRequest request, String safeOutputName) {
            this.format = request.getFormat();
            this.outputName = safeOutputName;
            this.status = TaskStatus.PENDING;
            this.progress = 0;
        }

        public TaskStatus getStatus() {
            return status;
        }

        private void setStatus(TaskStatus status) {
            this.status = status;
        }

        public int getProgress() {
            return progress;
        }

        private void setProgress(int progress) {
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
}