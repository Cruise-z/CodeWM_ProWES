import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static class API {
        private final Repository repository = new InMemoryRepository();
        private final IdGenerator idGenerator = new IdGenerator();
        private final Validator validator = new Validator();
        private final Filters filters = new Filters();
        private final Sorters sorters = new Sorters();

        public void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            validator.validatePriority(priority);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            Set<String> normalizedTags = validator.normalizeTags(tags);
            Task task = new Task(idGenerator.nextId(), title, false, priority, dueDate, normalizedTags);
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));

            if (newTitle != null) task.setTitle(newTitle);
            if (newPriority != null) validator.validatePriority(newPriority);
            if (newDueIso != null) task.setDueDate(validator.parseDateOrNull(newDueIso));
            if (newTags != null) task.setTags(validator.normalizeTags(newTags));

            repository.update(task);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));
            task.setCompleted(completed);
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> filter = filters.byCompleted(completed)
                    .and(filters.byTag(tag))
                    .and(filters.byPriorityRange(minPriority, maxPriority))
                    .and(filters.byDueBounds(validator.parseDateOrNull(dueBeforeIso), validator.parseDateOrNull(dueAfterIso)));

            Comparator<Task> comparator = sortSpec != null ? Sorters.parseSortSpec(sortSpec) : sorters.defaultComparator();

            return repository.all().stream()
                    .filter(filter)
                    .sorted(comparator)
                    .map(task -> new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(),
                            task.getDueDate() != null ? task.getDueDate().toString() : null,
                            String.join(",", task.getTags())))
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                            taskView.id, taskView.title, taskView.priority,
                            taskView.dueIso != null ? taskView.dueIso : "", taskView.completed,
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

        public void setTitle(String title) {
            this.title = title;
        }

        public void setCompleted(boolean completed) {
            this.completed = completed;
        }

        public void setPriority(int priority) {
            this.priority = priority;
        }

        public void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        public void setTags(Set<String> tags) {
            this.tags = tags;
        }
    }

    public static class TaskView {
        public int id;
        public String title;
        public boolean completed;
        public int priority;
        public String dueIso;
        public String tagsCsv;

        public TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }
    }

    public interface Repository {
        void reset();
        int create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
        void delete(int id);
        List<Task> all();
    }

    public static class InMemoryRepository implements Repository {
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
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        public String normalizeTitle(String title) {
            return Objects.requireNonNullElse(title, "").trim();
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null) return null;
            try {
                return LocalDate.parse(dueIso, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    public static class Filters {
        public Predicate<Task> byCompleted(Boolean completed) {
            return completed == null ? t -> true : t -> t.isCompleted() == completed;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null) return t -> true;
            Set<String> normalizedTag = new Validator().normalizeTags(tag);
            return t -> t.getTags().contains(normalizedTag.iterator().next());
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return minP == null && maxP == null
                    ? t -> true
                    : t -> (minP == null || t.getPriority() >= minP) && (maxP == null || t.getPriority() <= maxP);
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return before == null && after == null
                    ? t -> true
                    : t -> (after == null || t.getDueDate() != null && !t.getDueDate().isBefore(after)) &&
                            (before == null || t.getDueDate() != null && !t.getDueDate().isAfter(before));
        }
    }

    public static class Sorters {
        private static final Comparator<Task> DEFAULT_COMPARATOR = Comparator
                .comparing((Function<Task, LocalDate>) Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                .thenComparing((Function<Task, Integer>) Task::getPriority, Comparator.reverseOrder())
                .thenComparingInt(Task::getId);

        public static Comparator<Task> defaultComparator() {
            return DEFAULT_COMPARATOR;
        }

        public static Comparator<Task> parseSortSpec(String sortSpec) {
            // Placeholder implementation: extend if custom sort specs are needed
            return DEFAULT_COMPARATOR;
        }
    }

    public static void main(String[] args) {
        // No-op, just to comply with the runtime entry requirement
    }
}