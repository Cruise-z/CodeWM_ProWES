import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        // No operation needed
    }

    public static boolean isValidUrl(String url) {
        String[] parts = url.split("://", 2);
        if (parts.length != 2 || !(parts[0].equals("http") || parts[0].equals("https"))) {
            return false;
        }
        String hostAndPath = parts[1];
        int slashIndex = hostAndPath.indexOf('/');
        String host = slashIndex > 0 ? hostAndPath.substring(0, slashIndex) : hostAndPath;
        return !host.isEmpty();
    }

    public static class Downloader {
        private final List<Task> tasks;
        private final Task.Status activeIndex;

        public Downloader() {
            this.tasks = new ArrayList<>();
            this.activeIndex = null;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }

            String outputName = generateSafeOutputName(request.getFormat(), request.getDesiredOutputName());
            Task task = new Task(outputName, request.getFormat());
            tasks.add(task);
            return task;
        }

        public void tick() {
            if (activeIndex == null) {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == Task.Status.PENDING && tasks.get(i).getStatus() != Task.Status.CANCELED) {
                        tasks.get(i).start();
                        break;
                    }
                }
            } else {
                for (int i = 0; i < tasks.size(); i++) {
                    if (tasks.get(i).getStatus() == Task.Status.RUNNING) {
                        if (tasks.get(i).progress < 100) {
                            tasks.get(i).progress += 25;
                        } else {
                            tasks.get(i).complete();
                        }
                        break;
                    }
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.status == Task.Status.PENDING || task.status == Task.Status.RUNNING) {
                task.cancel();
                return true;
            }
            return false;
        }

        private String generateSafeOutputName(Format format, String desiredOutputName) {
            String safeName = Normalizer.normalize(desiredOutputName, Normalizer.Form.NFD)
                    .replaceAll("[^a-z0-9._-]", "_")
                    .toLowerCase(Locale.ROOT);
            String extension = format == Format.MP4 ? "mp4" : "webm";

            String candidateName = safeName + "." + extension;
            int suffixCounter = 0;
            while (true) {
                int count = 0;
                for (Task t : tasks) {
                    if (t.outputName.equals(candidateName)) {
                        count++;
                    }
                }
                if (count == 0) {
                    return candidateName;
                }
                candidateName = safeName + "_" + (++suffixCounter) + "." + extension;
            }
        }

        public static enum Format {
            MP4,
            WEBM
        }

        public static enum Status {
            PENDING,
            RUNNING,
            COMPLETED,
            CANCELED
        }

        public static class Task {
            private Status status;
            private int progress;
            private final String outputName;

            public Task(String outputName, Format format) {
                this.status = Status.PENDING;
                this.progress = 0;
                this.outputName = outputName;
            }

            public void start() {
                this.status = Status.RUNNING;
            }

            public void progress(int progress) {
                this.progress = progress;
            }

            public void cancel() {
                this.status = Status.CANCELED;
            }

            public void complete() {
                this.status = Status.COMPLETED;
            }

            public Status getStatus() {
                return status;
            }

            public int getProgress() {
                return progress;
            }

            public String getOutputName() {
                return outputName;
            }
        }
    }

    public static class DownloadRequest {
        private final String url;
        private final Downloader.Format format;
        private final String desiredOutputName;

        public DownloadRequest(String url, Downloader.Format format, String desiredOutputName) {
            this.url = url;
            this.format = format;
            this.desiredOutputName = desiredOutputName;
        }

        public String getUrl() {
            return url;
        }

        public Downloader.Format getFormat() {
            return format;
        }

        public String getDesiredOutputName() {
            return desiredOutputName;
        }
    }

}