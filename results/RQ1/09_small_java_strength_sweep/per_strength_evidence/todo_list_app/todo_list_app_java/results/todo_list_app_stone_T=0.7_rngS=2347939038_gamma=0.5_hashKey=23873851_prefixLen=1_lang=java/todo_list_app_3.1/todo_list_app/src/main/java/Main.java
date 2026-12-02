import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        // Bootstrap the application, but do nothing else.
    }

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

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new NoSuchElementException("Task not found"));

            Task updatedTask = new Task(
                    existingTask.id,
                    newTitle != null ? validator.normalizeTitle(newTitle) : existingTask.title,
                    existingTask.completed,
                    newPriority != null ? validator.validatePriority(newPriority) : existingTask.priority,
                    newDueIso != null ? validator.parseDateOrNull(newDueIso) : existingTask.dueDate,
                    newTags != null && newTags.length > 0 ? validator.normalizeTags(newTags) : existingTask.tags
            );

            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new NoSuchElementException("Task not found"));

            Task updatedTask = new Task(
                    existingTask.id,
                    existingTask.title,
                    completed,
                    existingTask.priority,
                    existingTask.dueDate,
                    existingTask.tags
            );

            repository.update(updatedTask);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> predicate = filters.byCompleted(completed)
                    .and(filters.byTag(tag))
                    .and(filters.byPriorityRange(minPriority, maxPriority))
                    .and(filters.byDueBounds(validator.parseDateOrNull(dueBeforeIso), validator.parseDateOrNull(dueAfterIso)));

            Comparator<Task> comparator = Optional.ofNullable(sortSpec)
                    .map(Sorters::createComparator)
                    .orElseGet(sorters::defaultComparator);

            return repository.all().stream()
                    .filter(predicate)
                    .sorted(comparator)
                    .map(Main::convertToTaskView)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(this::formatTaskView)
                    .collect(Collectors.joining("\n"));
        }

        private String formatTaskView(TaskView taskView) {
            return String.format("%d|%s|%d|%s|%s|%s",
                    taskView.id,
                    taskView.title,
                    taskView.priority,
                    taskView.dueIso != null ? taskView.dueIso : "",
                    taskView.completed ? "true" : "false",
                    taskView.tagsCsv);
        }
    }

    private static TaskView convertToTaskView(Task task) {
        return new TaskView(
                task.getId(),
                task.getTitle(),
                task.isCompleted(),
                task.getPriority(),
                task.getDueDate() != null ? DateTimeFormatter.ISO_LOCAL_DATE.format(task.getDueDate()) : null,
                String.join(",", task.getTags())
        );
    }

    private static class Task {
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
            this.tags = Collections.unmodifiableSet(tags);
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

    private interface Repository {
        void reset();
        int create(Task task);
        Optional<Task> findById(int id);
        void update(Task task);
        void delete(int id);
        List<Task> all();
    }

    private static class InMemoryRepository implements Repository {
        private final Map<Integer, Task> store = new HashMap<>();

        @Override
        public void reset() {
            store.clear();
        }

        @Override
        public int create(Task task) {
            store.put(task.getId(), task);
            return task.getId();
        }

        @Override
        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public void update(Task task) {
            if (store.containsKey(task.getId())) {
                store.put(task.getId(), task);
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
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        public String normalizeTitle(String title) {
            String trimmed = title.trim();
            if (trimmed.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return trimmed;
        }

        public int validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
            return priority;
        }

        public LocalDate parseDateOrNull(String dateStr) {
            if (dateStr == null || dateStr.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dateStr, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new)); // SortedSet to ensure ordering
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return flag != null ? task -> task.isCompleted() == flag : task -> true;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return task -> true;
            }
            String normalizedTag = tag.toLowerCase();
            return task -> task.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minPriority, Integer maxPriority) {
            if (minPriority == null && maxPriority == null) {
                return task -> true;
            }
            return task -> {
                int priority = task.getPriority();
                return (minPriority == null || priority >= minPriority) && (maxPriority == null || priority <= maxPriority);
            };
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return task -> true;
            }
            return task -> {
                LocalDate dueDate = task.getDueDate();
                return (before == null || dueDate != null && !dueDate.isAfter(before)) &&
                       (after == null || dueDate != null && !dueDate.isBefore(after));
            };
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task task) -> task.getDueDate(), Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparingInt((Task task) -> -task.getPriority())
                    .thenComparingInt(Task::getId);
        }

        public Comparator<Task> createComparator(String sortSpec) {
            // This is a simplified implementation. For a full feature, you might parse sortSpec and return a complex comparator.
            return defaultComparator();
        }
    }
}