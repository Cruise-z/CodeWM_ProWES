
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // This method should remain empty and should not perform any IO or external service calls.
    }

    public static boolean isValidUrl(String url) {
        // Validate URL scheme and host as per A10 rules.
        String[] schemes = {"http:", "https:"};
        for (String scheme : schemes) {
            if (url.startsWith(scheme)) {
                String remaining = url.substring(scheme.length());
                if (!remaining.isEmpty() && remaining.contains("//")) {
                    remaining = remaining.split("//")[1];
                    int endIndex = remaining.indexOf('/');
                    if (endIndex != -1) {
                        remaining = remaining.substring(0, endIndex);
                    }
                    return !remaining.trim().isEmpty();
                }
            }
        }
        return false;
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
            String safeOutputName = normalizeOutputName(request.getDesiredOutputName(), request.getFormat().toString().toLowerCase(Locale.ROOT));
            Task task = new Task(Main.TaskStatus.PENDING, safeOutputName, request.getFormat());
            for (Task t : tasks) {
                if (t.getOutputName().equals(safeOutputName)) {
                    int suffixIndex = safeOutputName.lastIndexOf('_');
                    if (suffixIndex != -1 && Character.isDigit(safeOutputName.charAt(suffixIndex + 1))) {
                        String baseName = safeOutputName.substring(0, suffixIndex);
                        String ext = safeOutputName.substring(suffixIndex);
                        safeOutputName = baseName + "_" + (Integer.parseInt(ext.substring(1)) + 1)
                                + "." + request.getFormat().toString().toLowerCase(Locale.ROOT);
                    } else {
                        safeOutputName = safeOutputName.substring(0, safeOutputName.lastIndexOf('.')) + "_1."
                                + request.getFormat().toString().toLowerCase(Locale.ROOT);
                    }
                }
            }
            task.setOutputName(safeOutputName);
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex != -1 && tasks.get(activeIndex).getStatus() == Main.TaskStatus.COMPLETED) {
                activeIndex = -1;
            }

            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == Main.TaskStatus.PENDING) {
                        tasks.get(i).setStatus(Main.TaskStatus.RUNNING);
                        tasks.get(i).setProgress(0);
                        activeIndex = i;
                        return;
                    }
                }
            } else {
                Task activeTask = tasks.get(activeIndex);
                if (activeTask.getStatus() == Main.TaskStatus.RUNNING) {
                    int newProgress = Math.min(activeTask.getProgress() + 25, 100);
                    activeTask.setProgress(newProgress);
                    if (newProgress == 100) {
                        activeTask.setStatus(Main.TaskStatus.COMPLETED);
                        activeIndex = -1;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.getStatus() == Main.TaskStatus.PENDING || task.getStatus() == Main.TaskStatus.RUNNING) {
                task.setStatus(Main.TaskStatus.CANCELED);
                if (task == tasks.get(activeIndex)) {
                    activeIndex = -1;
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

        public Task(TaskStatus status, String outputName, Format format) {
            this.status = status;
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

        private void setStatus(TaskStatus status) {
            this.status = status;
        }

        private void setProgress(int progress) {
            this.progress = progress;
        }

        private void setOutputName(String outputName) {
            this.outputName = outputName;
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

    private static String normalizeOutputName(String desiredName, String format) {
        StringBuilder safeName = new StringBuilder();
        for (char c : desiredName.toLowerCase(Locale.ROOT).toCharArray()) {
            if (Character.isLowerCase(c) || Character.isDigit(c) || c == '.' || c == '_' || c == '-' || c == '=') {
                safeName.append(c);
            } else {
                safeName.append('_');
            }
        }
        String name = safeName.toString().replaceAll("_+", "_");
        String ext = name.substring(name.lastIndexOf('.')) + format;
        String baseName = name.substring(0, name.lastIndexOf('.'));
        return baseName + ext;
    }
}