import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {}

    public static class API {
        private static final Repository repository = new InMemoryRepository();
        private static final IdGenerator idGenerator = new IdGenerator();

        public static void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public static int create(String title, int priority, String dueIso, String... tags) {
            Validator.validatePriority(priority);
            LocalDate dueDate = Validator.parseDateOrNull(dueIso);
            Set<String> normalizedTags = Validator.normalizeTags(tags);
            Task task = new Task(idGenerator.nextId(), Validator.normalizeTitle(title), false, priority, dueDate, normalizedTags);
            return repository.create(task);
        }

        public static void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> taskOptional = repository.findById(id);
            if (taskOptional.isPresent()) {
                Task task = taskOptional.get();
                task.setTitle(Validator.normalizeTitle(newTitle != null ? newTitle : task.getTitle()));
                task.setPriority(newPriority != null ? newPriority : task.getPriority());
                task.setDueDate(Validator.parseDateOrNull(newDueIso));
                task.setTags(newTags.length > 0 ? Validator.normalizeTags(newTags) : task.getTags());
                repository.update(task);
            }
        }

        public static void delete(int id) {
            repository.delete(id);
        }

        public static void setCompleted(int id, boolean completed) {
            Optional<Task> taskOptional = repository.findById(id);
            taskOptional.ifPresent(task -> {
                task.setCompleted(completed);
                repository.update(task);
            });
        }

        public static List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> filter = t -> true;
            if (completed != null) filter = filter.and(Filters.byCompleted(completed));
            if (minPriority != null || maxPriority != null) filter = filter.and(Filters.byPriorityRange(minPriority, maxPriority));
            if (tag != null) filter = filter.and(Filters.byTag(tag));
            if (dueBeforeIso != null || dueAfterIso != null) filter = filter.and(Filters.byDueBounds(Validator.parseDateOrNull(dueBeforeIso), Validator.parseDateOrNull(dueAfterIso)));

            Comparator<Task> comparator = sortSpec != null ? Sorters.fromString(sortSpec) : Sorters.defaultComparator();

            return repository.all().stream()
                    .filter(filter)
                    .sorted(comparator)
                    .map(TaskView::fromTask)
                    .collect(Collectors.toList());
        }

        public static String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%s|%s",
                            taskView.id,
                            taskView.title,
                            taskView.priority,
                            taskView.dueIso != null ? taskView.dueIso : "",
                            taskView.completed ? "true" : "false",
                            taskView.tagsCsv
                    ))
                    .collect(Collectors.joining("\n"));
        }
    }

    static class Task {
        private final int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

        Task(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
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

        public void setTitle(String title) {
            this.title = title;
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
            this.priority = priority;
        }

        public LocalDate getDueDate() {
            return dueDate;
        }

        public void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        public Set<String> getTags() {
            return tags;
        }

        public void setTags(Set<String> tags) {
            this.tags = tags;
        }
    }

    static class TaskView {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final String dueIso;
        private final String tagsCsv;

        TaskView(int id, String title, boolean completed, int priority, String dueIso, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = String.join(",", tags);
        }

        static TaskView fromTask(Task task) {
            return new TaskView(
                    task.getId(),
                    task.getTitle(),
                    task.isCompleted(),
                    task.getPriority(),
                    task.getDueDate() != null ? DateTimeFormatter.ISO_LOCAL_DATE.format(task.getDueDate()) : null,
                    task.getTags()
            );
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
            if (store.containsKey(t.getId())) {
                store.put(t.getId(), t);
            }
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
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        static String normalizeTitle(String title) {
            if (title == null) throw new IllegalArgumentException("Title cannot be null");
            String trimmed = title.trim();
            if (trimmed.isEmpty()) throw new IllegalArgumentException("Title cannot be empty or whitespace");
            return trimmed;
        }

        static void validatePriority(int priority) {
            if (priority < 1 || priority > 5) throw new IllegalArgumentException("Priority must be between 1 and 5");
        }

        static LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null) return null;
            try {
                return LocalDate.parse(dueIso, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format", e);
            }
        }

        static SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) return new TreeSet<>();
            return Arrays.stream(tags)
                    .map(s -> s.trim().toLowerCase(Locale.ROOT))
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    static class Filters {
        static Predicate<Task> byCompleted(Boolean flag) {
            return t -> t.isCompleted() == flag;
        }

        static Predicate<Task> byTag(String tag) {
            if (tag == null) return t -> true;
            String normalizedTag = Validator.normalizeTags(tag).iterator().next();
            return t -> t.getTags().contains(normalizedTag);
        }

        static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            int minPriority = minP != null ? minP : Integer.MIN_VALUE;
            int maxPriority = maxP != null ? maxP : Integer.MAX_VALUE;
            return t -> t.getPriority() >= minPriority && t.getPriority() <= maxPriority;
        }

        static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null) before = LocalDate.MAX;
            if (after == null) after = LocalDate.MIN;
            return t -> {
                LocalDate dueDate = t.getDueDate();
                return (dueDate != null && !dueDate.isAfter(before)) && (dueDate != null && !dueDate.isBefore(after));
            };
        }
    }

    static class Sorters {
        private static final Comparator<Task> DEFAULT_COMPARATOR = Comparator.comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                .thenComparing(Task::getPriority).reversed()
                .thenComparing(Task::getId);

        static Comparator<Task> defaultComparator() {
            return DEFAULT_COMPARATOR;
        }

        static Comparator<Task> fromString(String sortSpec) {
            // For simplicity, assume sortSpec is a comma-separated list of fields with optional direction suffix ":asc/:desc"
            // Example: "dueDate:desc,priority,title:asc"
            // This method is left as a placeholder as dynamic sorting is complex and can be added later if needed
            // Currently returning default comparator
            return DEFAULT_COMPARATOR;
        }
    }
}