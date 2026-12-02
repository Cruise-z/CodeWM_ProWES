import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static class API {
        private final Repository repository = new InMemoryRepository();
        private final IdGenerator idGenerator = new IdGenerator();
        private final Validator validator = new Validator();

        public void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            Task task = validator.validateAndNormalizeTask(null, title, priority, dueIso, tags);
            int id = idGenerator.nextId();
            task.setId(id);
            repository.create(task);
            return id;
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Task not found"));
            Task updatedTask = validator.validateAndNormalizeTask(task, newTitle, newPriority, newDueIso, newTags);
            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Task not found"));
            task.setCompleted(completed);
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, 
                                  String dueBeforeIso, String dueAfterIso, String sortSpec) {
            LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);
            
            Predicate<Task> predicate = Filters.byCompleted(completed)
                                                .and(Filters.byTag(tag))
                                                .and(Filters.byPriorityRange(minPriority, maxPriority))
                                                .and(Filters.byDueBounds(dueBefore, dueAfter));

            Comparator<Task> comparator = Sorters.defaultComparator(sortSpec);
            
            return repository.all().stream()
                              .filter(predicate)
                              .sorted(comparator)
                              .map(TaskView::fromTask)
                              .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                        .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                                                        taskView.id,
                                                        taskView.title,
                                                        taskView.priority,
                                                        taskView.dueIso == null ? "" : taskView.dueIso,
                                                        taskView.completed,
                                                        taskView.tagsCsv))
                        .collect(Collectors.joining("\n"));
        }
    }

    public static class Task {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public boolean isCompleted() { return completed; }
        public void setCompleted(boolean completed) { this.completed = completed; }
        public int getPriority() { return priority; }
        public void setPriority(int priority) { this.priority = priority; }
        public LocalDate getDueDate() { return dueDate; }
        public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
        public Set<String> getTags() { return tags; }
        public void setTags(Set<String> tags) { this.tags = tags; }
    }

    public static class TaskView {
        public final int id;
        public final String title;
        public final boolean completed;
        public final int priority;
        public final String dueIso;
        public final String tagsCsv;

        private TaskView(int id, String title, boolean completed, int priority, LocalDate dueIso, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso == null ? null : dueIso.format(DateTimeFormatter.ISO_LOCAL_DATE);
            this.tagsCsv = String.join(",", tags);
        }

        public static TaskView fromTask(Task task) {
            return new TaskView(task.getId(), task.getTitle(), task.isCompleted(), 
                                task.getPriority(), task.getDueDate(), task.getTags());
        }
    }

    public interface Repository {
        void reset();
        void create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
        void delete(int id);
        List<Task> all();
    }

    public static class InMemoryRepository implements Repository {
        private Map<Integer, Task> store = new HashMap<>();

        @Override
        public void reset() {
            store.clear();
        }

        @Override
        public void create(Task t) {
            store.put(t.getId(), t);
        }

        @Override
        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public void update(Task t) {
            store.replace(t.getId(), t);
        }

        @Override
        public void delete(int id) {
            store.remove(id);
        }

        @Override
        public List<Task> all() {
            return new ArrayList<>(store.values());
        }
    }

    public static class IdGenerator {
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    public static class Validator {
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE;

        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title.trim();
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, formatter);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format, expected ISO format (yyyy-MM-dd)");
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return Collections.emptySortedSet();
            }
            SortedSet<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) {
                normalizedTags.add(tag.trim().toLowerCase());
            }
            return normalizedTags;
        }

        public Task validateAndNormalizeTask(Task existingTask, String title, Integer priority, 
                                            String dueIso, String... tags) {
            Task task = existingTask == null ? new Task() : existingTask;
            if (title != null) {
                task.setTitle(normalizeTitle(title));
            }
            if (priority != null) {
                validatePriority(priority);
                task.setPriority(priority);
            }
            if (dueIso != null) {
                task.setDueDate(parseDateOrNull(dueIso));
            }
            if (tags != null) {
                task.setTags(normalizeTags(tags));
            }
            return task;
        }
    }

    public static class Filters {
        public static Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return task -> true;
            }
            return task -> flag == task.isCompleted();
        }

        public static Predicate<Task> byTag(String tag) {
            if (tag == null || tag.isEmpty()) {
                return task -> true;
            }
            String normalizedTag = tag.strip().toLowerCase();
            return task -> task.getTags().contains(normalizedTag);
        }

        public static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return task -> true;
            }
            minP = minP == null ? Integer.MIN_VALUE : minP;
            maxP = maxP == null ? Integer.MAX_VALUE : maxP;
            return task -> task.getPriority() >= minP && task.getPriority() <= maxP;
        }

        public static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return task -> true;
            }
            LocalDate finalBefore = before == null ? LocalDate.MAX : before;
            LocalDate finalAfter = after == null ? LocalDate.MIN : after;
            return task -> {
                LocalDate taskDue = task.getDueDate() == null ? LocalDate.MAX : task.getDueDate();
                return taskDue <= finalBefore && taskDue >= finalAfter;
            };
        }
    }

    public static class Sorters {
        public static Comparator<Task> defaultComparator(String sortSpec) {
            if (sortSpec != null && !sortSpec.trim().isEmpty()) {
                // Handle custom sortSpec if needed
            }
            return Comparator.comparing((Task t) -> t.getDueDate(), Comparator.nullsLast(Comparator.naturalOrder()))
                             .thenComparingInt(t -> -t.getPriority())
                             .thenComparingInt(t -> t.getId());
        }
    }

    public static void main(String[] args) {
    }
}