import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.Comparator;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static class API {
        private final InMemoryRepository repository = new InMemoryRepository();
        private final Validator validator = new Validator();
        private final Filters filters = new Filters();
        private final Sorters sorters = new Sorters();
        private final IdGenerator idGenerator = new IdGenerator();

        public void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            title = validator.normalizeTitle(title);
            validator.validatePriority(priority);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            Set<String> normalizedTags = validator.normalizeTags(tags);
            int id = idGenerator.nextId();
            Task task = new Task(id, title, false, priority, dueDate, normalizedTags);
            repository.create(task);
            return task.getId();
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task not found");
            }
            Task task = optionalTask.get();
            if (newTitle != null) {
                task.setTitle(validator.normalizeTitle(newTitle));
            }
            if (newPriority != null) {
                validator.validatePriority(newPriority);
                task.setPriority(newPriority);
            }
            if (newDueIso != null) {
                LocalDate newDueDate = validator.parseDateOrNull(newDueIso);
                task.setDueDate(newDueDate);
            }
            if (newTags != null) {
                Set<String> normalizedNewTags = validator.normalizeTags(newTags);
                task.setTags(normalizedNewTags);
            }
            repository.update(task);
        }

        public void delete(int id) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task not found");
            }
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task not found");
            }
            Task task = optionalTask.get();
            task.setCompleted(completed);
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> combinedPredicate = filters.combine(
                Optional.ofNullable(completed).map(c -> filters.byCompleted(c)),
                Optional.ofNullable(tag).filter(s -> !s.isEmpty()).map(t -> filters.byTag(validator.normalizeSingleTag(tag))),
                Optional.ofNullable(minPriority).flatMap(mp -> Optional.ofNullable(maxPriority).map(mp2 -> filters.byPriorityRange(mp, mp2))),
                Optional.ofNullable(dueBeforeIso).flatMap(db -> validator.tryParseDate(db).map(d -> filters.byDueBounds(d, null))),
                Optional.ofNullable(dueAfterIso).flatMap(da -> validator.tryParseDate(da).map(d -> filters.byDueBounds(null, d)))
            );

            Comparator<Task> comparator = Optional.ofNullable(sortSpec)
                                                .map(this::parseSortSpec)
                                                .orElseGet(sorters::defaultComparator);

            return repository.all().stream()
                             .filter(combinedPredicate)
                             .sorted(comparator)
                             .map(task -> new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(),
                                                      task.getDueDate() == null ? null : task.getDueDate().toString(), 
                                                      String.join(",", task.getTags())))
                             .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                        .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                                                      taskView.id, taskView.title, taskView.priority,
                                                      taskView.dueIso, taskView.completed, taskView.tagsCsv))
                        .collect(Collectors.joining("\n"));
        }

        private Comparator<Task> parseSortSpec(String spec) {
            Comparator<Task> comparator = sorters.defaultComparator();
            for (String field : spec.split(",")) {
                switch (field.trim().toLowerCase(Locale.ROOT)) {
                    case "dueiso": comparator = comparator.thenComparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder())); break;
                    case "priority": comparator = comparator.thenComparing(Task::getPriority, Collections.reverseOrder()); break;
                    case "id": comparator = comparator.thenComparing(Task::getId); break;
                    default: throw new IllegalArgumentException("Unknown sort field: " + field);
                }
            }
            return comparator;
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

        public int getId() { return id; }
        public String getTitle() { return title; }
        public boolean isCompleted() { return completed; }
        public int getPriority() { return priority; }
        public LocalDate getDueDate() { return dueDate; }
        public Set<String> getTags() { return Collections.unmodifiableSet(tags); }

        public void setTitle(String title) { this.title = title; }
        public void setCompleted(boolean completed) { this.completed = completed; }
        public void setPriority(int priority) { this.priority = priority; }
        public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
        public void setTags(Set<String> tags) { this.tags = tags; }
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
        int create(Task task);
        Optional<Task> findById(int id);
        void update(Task task);
        void delete(int id);
        List<Task> all();
    }

    static class InMemoryRepository implements Repository {
        private final Map<Integer, Task> store = new HashMap<>();
        private final AtomicInteger nextId = new AtomicInteger(1);

        @Override
        public void reset() {
            store.clear();
            nextId.set(1);
        }

        @Override
        public int create(Task task) {
            int taskId = nextId.getAndIncrement();
            task.setId(taskId);
            store.put(taskId, task);
            return taskId;
        }

        @Override
        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public void update(Task task) {
            store.put(task.getId(), task);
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
        private int next = 0;

        public void reset() {
            next = 0;
        }

        public int nextId() {
            return ++next;
        }
    }

    static class Validator {
        private static final DateTimeFormatter ISO_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        private static final int MIN_PRIORITY = 1;
        private static final int MAX_PRIORITY = 5;

        public String normalizeTitle(String title) {
            if (title == null || title.isBlank()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title.strip();
        }

        public void validatePriority(int priority) {
            if (priority < MIN_PRIORITY || priority > MAX_PRIORITY) {
                throw new IllegalArgumentException(String.format("Priority must be in range [%d..%d]", MIN_PRIORITY, MAX_PRIORITY));
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            return LocalDate.parse(dueIso.trim(), ISO_FORMATTER);
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return Collections.emptySortedSet();
            }
            return Arrays.stream(tags)
                        .map(this::normalizeSingleTag)
                        .sorted()
                        .collect(Collectors.toCollection(TreeSet::new));
        }

        public String normalizeSingleTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                throw new IllegalArgumentException("Tag cannot be null or blank");
            }
            return tag.trim().toLowerCase(Locale.ROOT);
        }

        public Optional<LocalDate> tryParseDate(String isoDate) {
            try {
                return Optional.of(LocalDate.parse(isoDate, ISO_FORMATTER));
            } catch (DateTimeParseException | NullPointerException e) {
                return Optional.empty();
            }
        }
    }

    static class Filters {
        public Predicate<Task> combine(Predicate<Task>... predicates) {
            Predicate<Task> combined = x -> true;
            for (var pred : predicates) {
                if (pred != null) {
                    combined = combined.and(pred);
                }
            }
            return combined;
        }

        public Predicate<Task> byCompleted(boolean flag) {
            return task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            return task -> task.getTags().contains(tag);
        }

        public Predicate<Task> byPriorityRange(Integer min, Integer max) {
            return task -> (min == null || task.getPriority() >= min) && (max == null || task.getPriority() <= max);
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                LocalDate date = task.getDueDate();
                return (date != null) &&
                        (before == null || !date.isAfter(before)) &&
                        (after == null || !date.isBefore(after));
            };
        }
    }

    static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.<Task, LocalDate>comparing(Task::getDueDate, Comparator.nullsFirst(Comparator.naturalOrder()))
                           .thenComparing(Task::getPriority, Collections.reverseOrder())
                           .thenComparing(Task::getId);
        }
    }

    public static void main(String[] args) {
        // Entry point is a thin wrapper for future expansion
        return;
    }
}