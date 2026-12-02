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
            Predicate<Task> predicate = filters.buildPredicate(completed, tag, minPriority, maxPriority, dueBeforeIso, dueAfterIso);
            Comparator<Task> comparator = Optional.ofNullable(sortSpec).map(Sorters::fromString).orElseGet(sorters::defaultComparator);

            return repository.all().stream()
                    .filter(predicate)
                    .sorted(comparator)
                    .map(this::toTaskView)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(tv -> String.format("%d|%s|%d|%s|%s|%s",
                            tv.id,
                            tv.title,
                            tv.priority,
                            tv.dueIso != null ? tv.dueIso : "",
                            tv.completed ? "true" : "false",
                            tv.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }

        private TaskView toTaskView(Task task) {
            return new TaskView(
                    task.id,
                    task.title,
                    task.completed,
                    task.priority,
                    task.dueDate != null ? DateTimeFormatter.ISO_LOCAL_DATE.format(task.dueDate) : null,
                    String.join(",", task.tags)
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

    private static class TaskView {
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
            } else {
                throw new NoSuchElementException("Task not found");
            }
        }

        @Override
        public void delete(int id) {
            if (store.remove(id) == null) {
                throw new NoSuchElementException("Task not found");
            }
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

        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title.trim();
        }

        public int validatePriority(int priority) {
            if (priority < MIN_PRIORITY || priority > MAX_PRIORITY) {
                throw new IllegalArgumentException(String.format("Priority must be between %d and %d", MIN_PRIORITY, MAX_PRIORITY));
            }
            return priority;
        }

        public LocalDate parseDateOrNull(String dateStr) {
            if (dateStr == null || dateStr.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dateStr, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Date must be in format yyyy-MM-dd");
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return Collections.emptySortedSet();
            }
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new)); // SortedSet
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return task -> true;
            }
            return task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return task -> true;
            }
            String normalizedTag = tag.toLowerCase();
            return task -> task.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minPriority, Integer maxPriority) {
            return task -> {
                int priority = task.getPriority();
                boolean minCheck = minPriority == null || priority >= minPriority;
                boolean maxCheck = maxPriority == null || priority <= maxPriority;
                return minCheck && maxCheck;
            };
        }

        public Predicate<Task> byDueBounds(String dueBeforeIso, String dueAfterIso) {
            LocalDate dueBefore = dueBeforeIso != null ? LocalDate.parse(dueBeforeIso, DateTimeFormatter.ISO_LOCAL_DATE) : null;
            LocalDate dueAfter = dueAfterIso != null ? LocalDate.parse(dueAfterIso, DateTimeFormatter.ISO_LOCAL_DATE) : null;

            return task -> {
                LocalDate dueDate = task.getDueDate();
                boolean beforeCheck = dueBefore == null || (dueDate != null && !dueDate.isAfter(dueBefore));
                boolean afterCheck = dueAfter == null || (dueDate != null && !dueDate.isBefore(dueAfter));
                return beforeCheck && afterCheck;
            };
        }

        public Predicate<Task> buildPredicate(Boolean completed, String tag, Integer minPriority, Integer maxPriority, String dueBeforeIso, String dueAfterIso) {
            return byCompleted(completed)
                    .and(byTag(tag))
                    .and(byPriorityRange(minPriority, maxPriority))
                    .and(byDueBounds(dueBeforeIso, dueAfterIso));
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.<Task, LocalDate>comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing(Task::getPriority, Comparator.reverseOrder())
                    .thenComparing(Task::getId);
        }

        public Comparator<Task> fromString(String sortSpec) {
            throw new UnsupportedOperationException("Custom sort specifications are not implemented.");
        }
    }
}