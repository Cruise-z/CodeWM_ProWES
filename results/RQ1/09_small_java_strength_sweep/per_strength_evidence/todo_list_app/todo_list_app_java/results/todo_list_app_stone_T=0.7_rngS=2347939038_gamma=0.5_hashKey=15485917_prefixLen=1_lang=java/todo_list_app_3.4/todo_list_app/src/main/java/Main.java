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
        private static final InMemoryRepository repository = new InMemoryRepository();
        private static final IdGenerator idGenerator = new IdGenerator();
        private static final Validator validator = new Validator();

        public static void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public static int create(String title, int priority, String dueIso, String... tags) {
            Task task = new Task(
                idGenerator.nextId(),
                validator.normalizeTitle(title),
                false,
                validator.validatePriority(priority),
                validator.parseDateOrNull(dueIso),
                validator.normalizeTags(tags)
            );
            return repository.create(task);
        }

        public static void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Task not found"));
            if (newTitle != null) {
                task.title = validator.normalizeTitle(newTitle);
            }
            if (newPriority != null) {
                task.priority = validator.validatePriority(newPriority);
            }
            if (newDueIso != null) {
                task.dueDate = validator.parseDateOrNull(newDueIso);
            }
            if (newTags != null) {
                task.tags = validator.normalizeTags(newTags);
            }
            repository.update(task);
        }

        public static void delete(int id) {
            repository.delete(id);
        }

        public static void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Task not found"));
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
            if (sortSpec != null && !sortSpec.trim().isEmpty()) {
                sorter = Sorters.comparatorFromString(sortSpec);
            }

            return repository.all()
                              .stream()
                              .filter(filter)
                              .sorted(sorter)
                              .map(TaskView::fromTask)
                              .collect(Collectors.toList());
        }

        public static String summarize(List<TaskView> tasks) {
            return tasks.stream()
                        .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                                                        taskView.id,
                                                        taskView.title,
                                                        taskView.priority,
                                                        taskView.dueIso != null ? taskView.dueIso : "",
                                                        taskView.completed,
                                                        taskView.tagsCsv))
                        .collect(Collectors.joining("\n"));
        }
    }

    static class Task {
        private final int id;
        private String title;
        private boolean completed;
        private final int priority;
        private final LocalDate dueDate;
        private final Set<String> tags;

        Task(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueDate = dueDate;
            this.tags = tags;
        }

        int getId() {
            return id;
        }

        String getTitle() {
            return title;
        }

        boolean isCompleted() {
            return completed;
        }

        int getPriority() {
            return priority;
        }

        LocalDate getDueDate() {
            return dueDate;
        }

        Set<String> getTags() {
            return tags;
        }
    }

    static class TaskView {
        final int id;
        final String title;
        final boolean completed;
        final int priority;
        final String dueIso;
        final String tagsCsv;

        TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }

        static TaskView fromTask(Task task) {
            String dueIso = task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : null;
            String tagsCsv = String.join(",", task.getTags());
            return new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(), dueIso, tagsCsv);
        }
    }

    static interface Repository {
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

    static class IdGenerator {
        private int next = 1;

        void reset() {
            next = 1;
        }

        int nextId() {
            return next++;
        }
    }

    static class Validator {
        String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title.strip();
        }

        int validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
            return priority;
        }

        LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format, expected ISO YYYY-MM-DD");
            }
        }

        SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                       .map(String::trim)
                       .map(String::toLowerCase)
                       .filter(s -> !s.isEmpty())
                       .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    static class Filters {
        static Predicate<Task> byCompleted(Boolean flag) {
            return flag == null ? task -> true : task.isCompleted() == flag;
        }

        static Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return task -> true;
            }
            String normalizedTag = tag.strip().toLowerCase();
            return task -> task.getTags().contains(normalizedTag);
        }

        static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null) {
                minP = 0;
            }
            if (maxP == null) {
                maxP = 6;
            }
            return task -> task.getPriority() >= minP && task.getPriority() <= maxP;
        }

        static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null) {
                before = LocalDate.MAX;
            }
            if (after == null) {
                after = LocalDate.MIN;
            }
            return task -> (task.getDueDate() != null && task.getDueDate().isAfter(after) && task.getDueDate().isBefore(before))
                         || (before == LocalDate.MAX && after == LocalDate.MIN);
        }
    }

    static class Sorters {
        static Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task task) -> Optional.ofNullable(task.getDueDate()).orElse(LocalDate.MAX))
                             .thenComparingInt(task -> -task.getPriority())
                             .thenComparingInt(Task::getId);
        }

        static Comparator<Task> comparatorFromString(String sortSpec) {
            // Custom sorting implementation based on sortSpec string
            // This implementation assumes simple comma-separated field specifiers
            // Example: sortSpec = "due,priority,id"
            String[] fields = sortSpec.split(",");
            Comparator<Task> comparator = null;
            for (String field : fields) {
                switch (field.trim().toLowerCase()) {
                    case "due":
                        comparator = comparator == null ? defaultComparator() : comparator.thenComparing(Sorters::compareDueDates);
                        break;
                    case "priority":
                        comparator = comparator == null ? Comparator.comparingInt(task -> -task.getPriority()) : comparator.thenComparingInt(task -> -task.getPriority());
                        break;
                    case "id":
                        comparator = comparator == null ? Comparator.comparingInt(Task::getId) : comparator.thenComparingInt(Task::getId);
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown sort field: " + field);
                }
            }
            return comparator != null ? comparator : defaultComparator();
        }

        private static int compareDueDates(Task t1, Task t2) {
            LocalDate date1 = t1.getDueDate() != null ? t1.getDueDate() : LocalDate.MAX;
            LocalDate date2 = t2.getDueDate() != null ? t2.getDueDate() : LocalDate.MAX;
            return date1.compareTo(date2);
        }
    }
}