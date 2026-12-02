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
            Task existingTask = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Task not found"));
            validator.validatePriority(newPriority);
            LocalDate newDueDate = validator.parseDateOrNull(newDueIso);
            Set<String> newNormalizedTags = validator.normalizeTags(newTags);
            Task updatedTask = new Task(existingTask.getId(), newTitle, existingTask.isCompleted(), newPriority, newDueDate, newNormalizedTags);
            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task existingTask = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Task not found"));
            Task updatedTask = new Task(existingTask.getId(), existingTask.getTitle(), completed, existingTask.getPriority(), existingTask.getDueDate(), existingTask.getTags());
            repository.update(updatedTask);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> filterByCompleted = filters.byCompleted(completed);
            Predicate<Task> filterByTag = filters.byTag(tag);
            Predicate<Task> filterByPriorityRange = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> filterByDueBounds = filters.byDueBounds(validator.parseDateOrNull(dueBeforeIso), validator.parseDateOrNull(dueAfterIso));
            Comparator<Task> comparator = sorters.defaultComparator();

            List<Task> filteredTasks = repository.all().stream()
                    .filter(filterByCompleted)
                    .filter(filterByTag)
                    .filter(filterByPriorityRange)
                    .filter(filterByDueBounds)
                    .sorted(comparator)
                    .collect(Collectors.toList());

            return filteredTasks.stream()
                    .map(this::convertToTaskView)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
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

        private TaskView convertToTaskView(Task task) {
            return new TaskView(
                    task.getId(),
                    task.getTitle(),
                    task.isCompleted(),
                    task.getPriority(),
                    task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : null,
                    String.join(",", task.getTags())
            );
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

    private static interface Repository {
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
        public String normalizeTitle(String title) {
            return Optional.ofNullable(title).map(String::strip).orElseThrow(() -> new IllegalArgumentException("Title cannot be blank"));
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            try {
                return Optional.ofNullable(dueIso).map(LocalDate::parse).orElse(null);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(String::strip)
                    .filter(tag -> !tag.isEmpty())
                    .map(String::toLowerCase)
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return flag == null ? t -> true : t -> t.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            return Optional.ofNullable(tag)
                    .map(String::strip)
                    .map(String::toLowerCase)
                    .map(normalizedTag -> (Predicate<Task>) t -> t.getTags().contains(normalizedTag))
                    .orElse(t -> true);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return Optional.ofNullable(minP)
                    .map(min -> Optional.ofNullable(maxP)
                            .map(max -> (Predicate<Task>) t -> t.getPriority() >= min && t.getPriority() <= max)
                            .orElseGet(() -> (Predicate<Task>) t -> t.getPriority() >= min))
                    .orElse(Optional.ofNullable(maxP)
                            .map(max -> (Predicate<Task>) t -> t.getPriority() <= max)
                            .orElseGet(() -> t -> true));
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            Predicate<Task> bound = t -> true;
            if (after != null) {
                bound = bound.and(t -> t.getDueDate() != null && !t.getDueDate().isBefore(after));
            }
            if (before != null) {
                bound = bound.and(t -> t.getDueDate() != null && !t.getDueDate().isAfter(before));
            }
            return bound;
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator
                    .comparing((Function<Task, LocalDate>) Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing(Task::getPriority).reversed()
                    .thenComparing(Task::getId);
        }
    }

    public static void main(String[] args) {
        // No-op: just to satisfy the runtime entry point contract
    }
}