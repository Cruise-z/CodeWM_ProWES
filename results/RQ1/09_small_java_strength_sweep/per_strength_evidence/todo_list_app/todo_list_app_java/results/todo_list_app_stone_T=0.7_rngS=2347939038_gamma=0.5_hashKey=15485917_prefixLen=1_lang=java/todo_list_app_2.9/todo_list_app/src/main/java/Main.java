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
            Task updatedTask = validator.validateAndNormalizeTask(task, newTitle, newPriority, newDueIso, newTags);
            repository.update(updatedTask);
        }

        public static void delete(int id) {
            repository.delete(id);
        }

        public static void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id)
                                  .orElseThrow(() -> new IllegalArgumentException("Task with id " + id + " not found"));
            task.completed = completed;
            repository.update(task);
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

            return repository.all().stream()
                              .filter(filter)
                              .sorted(sorter)
                              .map(TaskView::new)
                              .collect(Collectors.toList());
        }

        public static String summarize(List<TaskView> tasks) {
            return tasks.stream()
                        .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                                                       taskView.id,
                                                       taskView.title,
                                                       taskView.priority,
                                                       Optional.ofNullable(taskView.dueIso).orElse(""),
                                                       taskView.completed,
                                                       taskView.tagsCsv))
                        .collect(Collectors.joining("\n"));
        }
    }

    private static class Task {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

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

    private static class TaskView {
        public final int id;
        public final String title;
        public final boolean completed;
        public final int priority;
        public final String dueIso;
        public final String tagsCsv;

        public TaskView(Task task) {
            this.id = task.getId();
            this.title = task.getTitle();
            this.completed = task.isCompleted();
            this.priority = task.getPriority();
            this.dueIso = Optional.ofNullable(task.getDueDate())
                                 .map(d -> d.format(DateTimeFormatter.ISO_LOCAL_DATE))
                                 .orElse("");
            this.tagsCsv = String.join(",", task.getTags());
        }
    }

    private interface Repository {
        void reset();
        int create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
        void delete(int id);
        List<Task> all();
    }

    private static class InMemoryRepository implements Repository {
        private Map<Integer, Task> store = new HashMap<>();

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

    private static class IdGenerator {
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    private static class Validator {
        private static final int MIN_PRIORITY = 1;
        private static final int MAX_PRIORITY = 5;
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        public Task validateAndNormalizeTask(Task existingTask, String title, Integer priority, String dueIso, String... tags) {
            String trimmedTitle = Objects.requireNonNullElse(title.trim(), "");
            if (trimmedTitle.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }

            int finalPriority = priority != null ? priority : (existingTask != null ? existingTask.priority : MIN_PRIORITY);
            validatePriority(finalPriority);

            LocalDate finalDueDate = parseDateOrNull(dueIso);

            SortedSet<String> finalTags = normalizeTags(tags);
            
            int finalId = existingTask != null ? existingTask.id : idGenerator.nextId();

            return new Task(finalId, trimmedTitle, existingTask != null ? existingTask.completed : false, finalPriority, finalDueDate, finalTags);
        }

        public void validatePriority(int priority) {
            if (priority < MIN_PRIORITY || priority > MAX_PRIORITY) {
                throw new IllegalArgumentException("Priority must be between " + MIN_PRIORITY + " and " + MAX_PRIORITY);
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Date must be in ISO format yyyy-MM-dd", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                         .map(String::trim)
                         .map(String::toLowerCase)
                         .filter(s -> !s.isEmpty())
                         .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    private static class Filters {
        public static Predicate<Task> byCompleted(Boolean flag) {
            return flag == null ? task -> true : task.isCompleted() == flag;
        }

        public static Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return task -> true;
            }
            String normalizedTag = tag.trim().toLowerCase();
            return task -> task.getTags().contains(normalizedTag);
        }

        public static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return task -> {
                int priority = task.getPriority();
                boolean withinMin = minP == null || priority >= minP;
                boolean withinMax = maxP == null || priority <= maxP;
                return withinMin && withinMax;
            };
        }

        public static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                LocalDate due = task.getDueDate();
                boolean beforeCondition = before == null || (due != null && !due.isAfter(before));
                boolean afterCondition = after == null || (due != null && !due.isBefore(after));
                return beforeCondition && afterCondition;
            };
        }
    }

    private static class Sorters {
        public static Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task task) -> Optional.ofNullable(task.getDueDate()).map(d -> -1).orElse(1)) // nulls last
                             .thenComparing(Task::getDueDate)
                             .thenComparingInt(task -> -task.getPriority())
                             .thenComparingInt(Task::getId);
        }
    }
}