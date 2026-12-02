import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // No-op, runtime entry point does nothing
    }

    public static class API {
        private static final Repository repository = new InMemoryRepository();
        private static final IdGenerator idGenerator = new IdGenerator();
        private static final Validator validator = new Validator();

        public static void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public static int create(String title, int priority, String dueIso, String... tags) {
            Task task = validator.validateAndNormalizeTask(null, title, priority, dueIso, tags);
            return repository.create(task);
        }

        public static void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = repository.findById(id)
                                  .orElseThrow(() -> new IllegalArgumentException("Task with id " + id + " not found"));
            Task updatedTask = validator.validateAndNormalizeTask(
                task, newTitle != null ? newTitle : task.getTitle(),
                newPriority != null ? newPriority : task.getPriority(),
                newDueIso != null ? newDueIso : null, newTags);
            repository.update(updatedTask);
        }

        public static void delete(int id) {
            repository.delete(id);
        }

        public static void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id)
                                  .orElseThrow(() -> new IllegalArgumentException("Task with id " + id + " not found"));
            Task updatedTask = new Task(task.getId(), task.getTitle(), completed, task.getPriority(),
                                      task.getDueDate(), task.getTags());
            repository.update(updatedTask);
        }

        public static List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag,
                                         String dueBeforeIso, String dueAfterIso, String sortSpec) {
            LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);

            Predicate<Task> filter = Filters.byCompleted(completed)
                                             .and(Filters.byTag(tag))
                                             .and(Filters.byPriorityRange(minPriority, maxPriority))
                                             .and(Filters.byDueBounds(dueBefore, dueAfter));

            Comparator<Task> sorter = Sorters.defaultComparator();
            if (sortSpec != null && !sortSpec.trim().isEmpty()) {
                // Custom sorting logic can be added here if needed
            }

            return repository.all().stream()
                             .filter(filter)
                             .sorted(sorter)
                             .map(TaskView::from)
                             .collect(Collectors.toList());
        }

        public static String summarize(List<TaskView> tasks) {
            return tasks.stream()
                        .map(taskView -> String.format("%d|%s|%d|%s|%s|%s",
                                                         taskView.id, taskView.title, taskView.priority,
                                                         taskView.dueIso, taskView.completed ? "done" : "",
                                                         taskView.tagsCsv))
                        .collect(Collectors.joining("\n"));
        }
    }

    static class Task {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final LocalDate dueDate;
        private final Set<String> tags;

        public Task(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueDate = dueDate;
            this.tags = tags;
        }

        public int getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public boolean isCompleted() {
            return completed;
        }

        public int getPriority() {
            return priority;
        }

        public LocalDate getDueDate() {
            return dueDate;
        }

        public Set<String> getTags() {
            return tags;
        }
    }

    static class TaskView {
        public final int id;
        public final String title;
        public final boolean completed;
        public final int priority;
        public final String dueIso;
        public final String tagsCsv;

        private TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }

        public static TaskView from(Task task) {
            String dueIso = task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : "";
            String tagsCsv = String.join(",", task.getTags());
            return new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(), dueIso, tagsCsv);
        }
    }

    interface Repository {
        void reset();
        int create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
        void delete(int id);
        List<Task> all();
    }

    static class InMemoryRepository implements Repository {
        private final Map<Integer, Task> store = new HashMap<>();

        @Override
        public void reset() {
            store.clear();
        }

        @Override
        public int create(Task t) {
            store.put(t.getId(), t);
            return t.getId();
        }

        @Override
        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public void update(Task t) {
            store.put(t.getId(), t);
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

    static class IdGenerator {
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    static class Validator {
        private static final int MIN_PRIORITY = 1;
        private static final int MAX_PRIORITY = 5;

        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title.strip();
        }

        public void validatePriority(int priority) {
            if (priority < MIN_PRIORITY || priority > MAX_PRIORITY) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid ISO date format: " + dueIso, e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return Collections.emptySortedSet();
            }
            return Arrays.stream(tags)
                         .map(String::trim)
                         .map(String::toLowerCase)
                         .filter(s -> !s.isEmpty())
                         .collect(Collectors.toCollection(TreeSet::new));
        }

        public Task validateAndNormalizeTask(Task existingTask, String title, int priority, String dueIso, String... tags) {
            String normalizedTitle = normalizeTitle(title);
            validatePriority(priority);
            LocalDate dueDate = parseDateOrNull(dueIso);
            SortedSet<String> normalizedTags = normalizeTags(tags);
            int id = existingTask != null ? existingTask.getId() : idGenerator.nextId();
            return new Task(id, normalizedTitle, existingTask != null ? existingTask.isCompleted() : false,
                            priority, dueDate, normalizedTags);
        }
    }

    static class Filters {
        public static Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return task -> true;
            }
            return task -> flag.equals(task.isCompleted());
        }

        public static Predicate<Task> byTag(String tag) {
            if (tag == null || tag.isEmpty()) {
                return task -> true;
            }
            String normalizedTag = tag.strip().toLowerCase();
            return task -> task.getTags().contains(normalizedTag);
        }

        public static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null) {
                minP = MIN_PRIORITY;
            }
            if (maxP == null) {
                maxP = MAX_PRIORITY;
            }
            return task -> task.getPriority() >= minP && task.getPriority() <= maxP;
        }

        public static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                LocalDate taskDueDate = task.getDueDate();
                if (before != null && (taskDueDate == null || taskDueDate.isAfter(before))) {
                    return false;
                }
                if (after != null && (taskDueDate == null || taskDueDate.isBefore(after))) {
                    return false;
                }
                return true;
            };
        }
    }

    static class Sorters {
        public static Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task task) -> task.getDueDate())
                             .thenComparing(task -> -task.getPriority())
                             .thenComparingInt(Task::getId())
                             .thenComparingBoolean(Task::isCompleted);
        }
    }
}