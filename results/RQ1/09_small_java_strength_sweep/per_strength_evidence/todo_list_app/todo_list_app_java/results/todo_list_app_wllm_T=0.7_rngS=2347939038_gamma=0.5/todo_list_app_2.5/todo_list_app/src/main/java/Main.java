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
            Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));

            if (newTitle != null) existingTask.setTitle(newTitle);
            if (newPriority != null) validator.validatePriority(newPriority);
            if (newDueIso != null) existingTask.setDueDate(validator.parseDateOrNull(newDueIso));
            if (newTags.length > 0) existingTask.setTags(validator.normalizeTags(newTags));

            repository.update(existingTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));
            task.setCompleted(completed);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Task> allTasks = repository.all();
            Predicate<Task> combinedPredicate = filters.byCompleted(completed)
                    .and(filters.byTag(tag))
                    .and(filters.byPriorityRange(minPriority, maxPriority))
                    .and(filters.byDueBounds(
                            dueAfterIso != null ? validator.parseDateOrNull(dueAfterIso) : null,
                            dueBeforeIso != null ? validator.parseDateOrNull(dueBeforeIso) : null
                    ));

            List<Task> filteredTasks = allTasks.stream()
                    .filter(combinedPredicate)
                    .collect(Collectors.toList());

            Comparator<Task> comparator = sortSpec != null ? Sorters.parseSortSpec(sortSpec) : sorters.defaultComparator();
            filteredTasks.sort(comparator);

            return filteredTasks.stream()
                    .map(task -> new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(),
                            Optional.ofNullable(task.getDueDate())
                                    .map(DateTimeFormatter.ISO_LOCAL_DATE::format)
                                    .orElse(null),
                            TaskView.tagsToString(task.getTags())))
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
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
    }

    public static class Task {
        private final int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

        public Task(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            setTitle(title);
            setCompleted(completed);
            setPriority(priority);
            setDueDate(dueDate);
            setTags(tags);
        }

        public int getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = Validator.normalizeTitle(title);
        }

        public boolean isCompleted() {
            return completed;
        }

        public void setCompleted(boolean completed) {
            this.completed = completed;
        }

        public int getPriority() {
            return priority;
        }

        public void setPriority(int priority) {
            validator.validatePriority(priority);
            this.priority = priority;
        }

        public LocalDate getDueDate() {
            return dueDate;
        }

        public void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        public Set<String> getTags() {
            return Collections.unmodifiableSet(tags);
        }

        public void setTags(Set<String> tags) {
            this.tags = tags;
        }
    }

    public static class TaskView {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final String dueIso;
        private final String tagsCsv;

        public TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }

        private static String tagsToString(Set<String> tags) {
            return String.join(",", tags);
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
            if (!store.containsKey(t.getId())) throw new IllegalArgumentException("Task not found");
            store.put(t.getId(), t);
        }

        @Override
        public void delete(int id) {
            if (!store.containsKey(id)) throw new IllegalArgumentException("Task not found");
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
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        public static String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) throw new IllegalArgumentException("Title cannot be null or blank");
            return title.trim();
        }

        public static void validatePriority(int priority) {
            if (priority < 1 || priority > 5) throw new IllegalArgumentException("Priority must be between 1 and 5");
        }

        public static LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) return null;
            try {
                return LocalDate.parse(dueIso.trim(), DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format", e);
            }
        }

        public static SortedSet<String> normalizeTags(String... tags) {
            if (tags == null || tags.length == 0) return new TreeSet<>();
            return Arrays.stream(tags)
                    .map(tag -> tag.toLowerCase().trim())
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new)); // SortedSet ensures alphabetical order
        }
    }

    public static class Filters {
        public static Predicate<Task> byCompleted(Boolean completed) {
            return task -> completed == null || task.isCompleted() == completed;
        }

        public static Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) return task -> true; // No filter if tag is null or empty
            String normalizedTag = tag.toLowerCase().trim();
            return task -> task.getTags().contains(normalizedTag);
        }

        public static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) return task -> true; // No filter if both are null
            return task -> (minP == null || task.getPriority() >= minP) && (maxP == null || task.getPriority() <= maxP);
        }

        public static Predicate<Task> byDueBounds(LocalDate after, LocalDate before) {
            if (after == null && before == null) return task -> true; // No filter if both are null
            return task -> (after == null || !task.getDueDate().isBefore(after)) && (before == null || !task.getDueDate().isAfter(before));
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
            // Implement custom sort parsing if needed; currently, we always use the default comparator
            return DEFAULT_COMPARATOR;
        }
    }

    public static void main(String[] args) {
        // No-op, entry point does nothing
    }
}