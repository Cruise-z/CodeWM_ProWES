import java.util.*;
import java.util.regex.*;

public class Main {

    public static void main(String[] args) {
        // Starts and exits without any I/O or effects
    }

    public static boolean isValidUrl(String url) {
        if (url == null) {
            return false;
        }
        String regex = "https?:/(?:/([^/?#]+)[/?#]*)";
        Pattern p = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
        Matcher m = p.matcher(url.trim());
        return m.matches() && !m.group(1).isEmpty();
    }

    public static class Downloader {
        private List<Task> tasks;
        private int activeIndex;

        public Downloader() {
            tasks = new ArrayList<>();
            activeIndex = -1;
        }

        public Task enqueue(DownloadRequest request) {
            if (!isValidUrl(request.getUrl())) {
                throw new IllegalArgumentException("Invalid URL");
            }
            String desiredName = safeFileName(request);
            for (int i = 0; ; ++i) {
                boolean conflict = false;
                String candidate = (i == 0) ? desiredName : insertNumberSuffix(desiredName, "_" + i + ".");
                for (Task task : tasks) {
                    if (task.getOutputName().equals(candidate)) {
                        conflict = true;
                        break;
                    }
                }
                if (!conflict) {
                    Task newTask = new Task(request, candidate);
                    tasks.add(newTask);
                    return newTask;
                }
            }
        }

        public void tick() {
            if (activeIndex >= 0 && tasks.get(activeIndex).getStatus() == TaskStatus.CANCELED) {
                activeIndex = -1;
            }
            if (activeIndex == -1) {
                for (int i = 0; i < tasks.size(); ++i) {
                    if (tasks.get(i).getStatus() == TaskStatus.PENDING) {
                        tasks.get(i).status = TaskStatus.RUNNING;
                        tasks.get(i).progress = 0;
                        tasks.get(i).outputName = tasks.get(i).getOutputName() + "." + tasks.get(i).getOutputExtension();
                        tasks.get(i).outputName = tasks.get(i).outputName.replace("..", ".");
                        this.activeIndex = i;
                        return;
                    }
                }
            } else {
                tasks.get(this.activeIndex).advanceProgress();
                if (tasks.get(this.activeIndex).getStatus() == TaskStatus.COMPLETED) {
                    this.activeIndex = -1;
                }
            }
        }

        public boolean cancel(Task task) {
            if (task.status == TaskStatus.CANCELED || task.status == TaskStatus.COMPLETED) {
                return false;
            }
            if (this.activeIndex >= 0 && tasks.get(this.activeIndex) == task) {
                this.activeIndex = -1;
            }
            if (tasks.contains(task)) {
                task.status = TaskStatus.CANCELED;
                return true;
            }
            return false;
        }

        private String safeFileName(DownloadRequest request) {
            String desiredName = request.getDesiredOutputName() != null ?
                                 request.getDesiredOutputName() :
                                 "";
            String cleanedName = Pattern.compile("[^a-z0-9._-]", Pattern.CASE_INSENSITIVE)
                                      .matcher(
                                          Pattern.compile("[.](?=(.*[.]))")
                                                 .matcher(
                                                     desiredName.replaceAll("\\s+", "").toLowerCase(
                                                            java.util.Locale.ROOT))
                                                  .replaceAll("")
                                         )
                                     .replaceAll("_")
                                      + "." +  taskExtByRequest(request);
            return cleanedName;
        }

        private String taskExtByRequest(DownloadRequest request) {
           if (request.getFormat().equals(Format.MP4)) {
               return "mp4";
           } else if (request.getFormat().equals(Format.WEBM)) {
               return "webm";  
            }
            return "";
       }

        private String insertNumberSuffix(String fileName, String numSuff) {
            int extDot = fileName.indexOf(".");
            if (extDot > 0) {
               return fileName.substring(0, extDot) + numSuff + fileName.substring(extDot);
            }
            return fileName + numSuff;
       }
    }

    public static class DownloadRequest {
        private String url;
        private Format format;
        private String desiredName;

        public DownloadRequest(String url, Format format, String desiredName) {
           this.url = url;
           this.format = format;
           this.desiredName = (desiredName != null) ?
                              desiredName :
                               "default";
        }

        public String getUrl() {
           return url;
       }

        public Format getFormat() {
           return format;
       }

        public String getDesiredOutputName() {
           return desiredName;
       }
    }

    public static class Task {
        private Format     format;
        private String     originalName;
        private String     desiredName;
        private String     outputExtension;
        private String     desiredExtension;
        private String     desiredFileName;
        private String     safeFileName;
        private String     finalFileName;
        private String     intermediateName;
        private String     desiredNameWithExtension;
    
        public TaskStatus status;
        public int        progress;
    
        public Task(DownloadRequest request, String desiredName) {
           this.format = request.getFormat();
           this.desiredName = (desiredName != null) ?
                              desiredName :
                               "default";
           this.desiredExtension = request.getFormat().name()
                                           .toLowerCase(java.util.Locale.ROOT); 
           this.desiredNameWithExtension = this.desiredName + "." + this.desiredExtension;
           this.safeFileName = safeFileName(request);
        
           this.status = TaskStatus.PENDING;
           this.progress = 0;
           this.desiredFileName = safeFileName(request);
       }

        public TaskStatus getStatus() {
           return status;
       }

        public int getProgress() {
           return progress;
       }

        public String getOutputName() {
           return safeFileName;
       }

        private void advanceProgress() {
           if (this.status == TaskStatus.CANCELED) {
               return;
           }
           if (this.progress < 100) {
               this.status = TaskStatus.RUNNING;
           }
           if (this.progress == 100) {
               this.status = TaskStatus.COMPLETED;
           }
           this.progress += 25;
           if (this.progress > 100) {
               this.status = TaskStatus.COMPLETED;
           }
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