import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {

    public static class API {
        private static final Repository repository = new InMemoryRepository();
        private static final IdGenerator idGenerator = new IdGenerator();
        private static final Validator validator = new Validator();
        private static final Filters filters = new Filters();
        private static final Sorters sorters = new Sorters();

        public static void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public static int create(String title, int priority, String dueIso, String... tags) {
            validator.validatePriority(priority);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            Set<String> tagSet = validator.normalizeTags(tags);
            Task task = new Task(
                    idGenerator.nextId(),
                    validator.normalizeTitle(title),
                    false,
                    priority,
                    dueDate,
                    tagSet
            );
            return repository.create(task);
        }

        public static void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found with ID: " + id));
            if (newPriority != null) {
                validator.validatePriority(newPriority);
            }
            LocalDate newDueDate = validator.parseDateOrNull(newDueIso);
            Set<String> newTagSet = validator.normalizeTags(newTags);
            Task updatedTask = new Task(
                    id,
                    newTitle != null ? validator.normalizeTitle(newTitle) : existingTask.getTitle(),
                    existingTask.isCompleted(),
                    newPriority != null ? newPriority : existingTask.getPriority(),
                    newDueDate,
                    newTagSet
            );
            repository.update(updatedTask);
        }

        public static void delete(int id) {
            repository.delete(id);
        }

        public static void setCompleted(int id, boolean completed) {
            Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found with ID: " + id));
            Task updatedTask = new Task(
                    id,
                    existingTask.getTitle(),
                    completed,
                    existingTask.getPriority(),
                    existingTask.getDueDate(),
                    existingTask.getTags()
            );
            repository.update(updatedTask);
        }

        public static List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag,
                                           String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> filter = tasksPredicate(completed, minPriority, maxPriority, tag, dueBeforeIso, dueAfterIso);
            Comparator<Task> sorter = sortSpec != null ? parseSortSpec(sortSpec) : sorters.defaultComparator();
            return repository.all().stream()
                    .filter(filter)
                    .sorted(sorter)
                    .map(Task::toView)
                    .collect(Collectors.toList());
        }

        public static String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(task -> String.format("%d|%s|%d|%s|%b|%s",
                            task.id,
                            task.title,
                            task.priority,
                            Optional.ofNullable(task.dueIso).orElse(""),
                            task.completed,
                            task.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }

        private static Predicate<Task> tasksPredicate(Boolean completed, Integer minPriority, Integer maxPriority, String tag,
                                                       String dueBeforeIso, String dueAfterIso) {
            Predicate<Task> filter = t -> true;
            if (completed != null) {
                filter = filter.and(filters.byCompleted(completed));
            }
            if (minPriority != null || maxPriority != null) {
                filter = filter.and(filters.byPriorityRange(minPriority, maxPriority));
            }
            if (tag != null) {
                filter = filter.and(filters.byTag(tag));
            }
            if (dueBeforeIso != null || dueAfterIso != null) {
                LocalDate dueBeforeDate = validator.parseDateOrNull(dueBeforeIso);
                LocalDate dueAfterDate = validator.parseDateOrNull(dueAfterIso);
                filter = filter.and(filters.byDueBounds(dueBeforeDate, dueAfterDate));
            }
            return filter;
        }

        private static Comparator<Task> parseSortSpec(String sortSpec) {
            // Implement parsing logic for sortSpec if needed
            return sorters.defaultComparator(); // For simplicity, return default comparator always
        }
    }

    public static class Task {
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

        public TaskView toView() {
            return new TaskView(
                    id,
                    title,
                    completed,
                    priority,
                    dueDate != null ? dueDate.format(DateTimeFormatter.ISO_LOCAL_DATE) : null,
                    String.join(",", tags)
            );
        }
    }

    public static class TaskView {
        public final int id;
        public final String title;
        public final boolean completed;
        public final int priority;
        public final String dueIso;
        public final String tagsCsv;

        public TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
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
        private int next;

        public IdGenerator() {
            this.next = 1;
        }

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    static class Validator {
        public String normalizeTitle(String title) {
            if (title == null) {
                throw new IllegalArgumentException("Title cannot be null");
            }
            String trimmedTitle = title.trim();
            if (trimmedTitle.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be blank after trimming");
            }
            return trimmedTitle;
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format. Expected ISO 8601 format (yyyy-MM-dd)", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return new TreeSet<>();
            }
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    static class Filters {
        public Predicate<Task> byCompleted(boolean flag) {
            return t -> t.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            return t -> t.getTags().contains(tag.toLowerCase());
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return t -> (minP == null || t.getPriority() >= minP) && (maxP == null || t.getPriority() <= maxP);
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return t -> (before == null || t.getDueDate() != null && !t.getDueDate().isAfter(before))
                       && (after == null || t.getDueDate() != null && !t.getDueDate().isBefore(after));
        }
    }

    static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task t) -> Optional.ofNullable(t.getDueDate()).orElse(LocalDate.MAX))
                             .thenComparing((Task t) -> -t.getPriority())
                             .thenComparing(Task::getId);
        }
    }

    public static void main(String[] args) {
        // Intentionally empty - no side effects
    }
}