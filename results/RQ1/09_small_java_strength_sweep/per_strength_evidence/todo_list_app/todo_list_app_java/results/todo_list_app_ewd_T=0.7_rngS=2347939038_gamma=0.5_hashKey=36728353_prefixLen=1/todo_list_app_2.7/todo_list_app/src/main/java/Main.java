import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    private static final API api = new API();

    public static void main(String[] args) {}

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
                priority,
                validator.parseDateOrNull(dueIso),
                validator.normalizeTags(tags)
            );
            validator.validatePriority(task.getPriority());
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task with id " + id + " not found");
            }
            Task existingTask = optionalTask.get();
            Task updatedTask = new Task(
                id,
                newTitle != null ? validator.normalizeTitle(newTitle) : existingTask.getTitle(),
                existingTask.isCompleted(),
                newPriority != null ? newPriority : existingTask.getPriority(),
                newDueIso != null ? validator.parseDateOrNull(newDueIso) : existingTask.getDueDate(),
                newTags.length > 0 ? validator.normalizeTags(newTags) : existingTask.getTags()
            );
            validator.validatePriority(updatedTask.getPriority());
            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task with id " + id + " not found");
            }
            Task existingTask = optionalTask.get();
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

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Task> tasks = repository.all();
            Predicate<Task> completedPredicate = completed == null ? t -> true : filters.byCompleted(completed);
            Predicate<Task> tagPredicate = tag == null ? t -> true : filters.byTag(tag);
            Predicate<Task> priorityPredicate = minPriority == null && maxPriority == null
                ? t -> true
                : filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> dueBoundsPredicate = dueBeforeIso == null && dueAfterIso == null
                ? t -> true
                : filters.byDueBounds(
                    dueBeforeIso != null ? validator.parseDateOrNull(dueBeforeIso) : null,
                    dueAfterIso != null ? validator.parseDateOrNull(dueAfterIso) : null
                );

            Comparator<Task> comparator = sortSpec != null
                ? getCustomComparator(sortSpec)
                : sorters.defaultComparator();

            List<Task> filteredTasks = tasks.stream()
                .filter(completedPredicate.and(tagPredicate).and(priorityPredicate).and(dueBoundsPredicate))
                .sorted(comparator)
                .collect(Collectors.toList());

            return filteredTasks.stream()
                .map(task -> new TaskView(
                    task.getId(),
                    task.getTitle(),
                    task.isCompleted(),
                    task.getPriority(),
                    task.getDueDate() != null ? task.getDueDate().toString() : null,
                    String.join(",", task.getTags())
                ))
                .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                .map(task -> String.format("%d|%s|%d|%s|%s|%s",
                    task.getId(),
                    task.getTitle(),
                    task.getPriority(),
                    task.getDueIso() != null ? task.getDueIso() : "",
                    task.completed ? "true" : "false",
                    task.tagsCsv
                ))
                .collect(Collectors.joining("\n"));
        }

        private Comparator<Task> getCustomComparator(String sortSpec) {
            // Implement custom sort logic based on sortSpec if needed
            // For now, return default comparator
            return sorters.defaultComparator();
        }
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
            this.title = Objects.requireNonNull(title, "Title cannot be null");
            this.completed = completed;
            this.priority = priority;
            this.dueDate = dueDate;
            this.tags = tags == null ? Collections.emptySet() : tags;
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
            return Collections.unmodifiableSet(tags);
        }
    }

    private static class TaskView {
        public final int id;
        public final String title;
        public final boolean completed;
        public final int priority;
        public final String dueIso;
        public final String tagsCsv;

        public TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = Objects.requireNonNull(title, "Title cannot be null");
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv == null ? "" : tagsCsv;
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
            if (!store.containsKey(t.getId())) {
                throw new IllegalArgumentException("Task with id " + t.getId() + " not found");
            }
            store.put(t.getId(), t);
        }

        @Override
        public void delete(int id) {
            if (!store.containsKey(id)) {
                throw new IllegalArgumentException("Task with id " + id + " not found");
            }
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
        public String normalizeTitle(String title) {
            String trimmedTitle = title.trim();
            if (trimmedTitle.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be blank");
            }
            return trimmedTitle;
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format: " + dueIso);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return Collections.emptySortedSet();
            }
            return Arrays.stream(tags)
                .map(tag -> tag.trim().toLowerCase(Locale.ROOT))
                .filter(tag -> !tag.isEmpty())
                .collect(Collectors.toCollection(TreeSet::new)); // TreeSet automatically sorts and dedupes
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            String normalizedTag = tag.trim().toLowerCase(Locale.ROOT);
            return task -> task.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return task -> {
                int priority = task.getPriority();
                return (minP == null || priority >= minP) && (maxP == null || priority <= maxP);
            };
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                LocalDate dueDate = task.getDueDate();
                if (dueDate == null) {
                    return true; // Treat null due dates as always included
                }
                return (before == null || dueDate.isBefore(before) || dueDate.equals(before)) &&
                       (after == null || dueDate.isAfter(after) || dueDate.equals(after));
            };
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator
                .comparing((Task task) -> Optional.ofNullable(task.getDueDate()), Comparator.naturalOrder().thenComparing(Comparator.comparingInt(Task::getId)))
                .thenComparingInt(task -> -task.getPriority())
                .thenComparingInt(Task::getId);
        }
    }
}