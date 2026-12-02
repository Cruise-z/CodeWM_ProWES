import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // No-op, runtime entry point initializes nothing and returns immediately
    }

    public static class API {
        private final Repository repository;
        private final IdGenerator idGenerator;
        private final Validator validator;
        private final Filters filters;
        private final Sorters sorters;

        public API() {
            this.repository = new InMemoryRepository();
            this.idGenerator = new IdGenerator();
            this.validator = new Validator();
            this.filters = new Filters();
            this.sorters = new Sorters();
        }

        public void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            Task task = validator.createTask(
                idGenerator.nextId(), 
                title, 
                priority, 
                dueIso, 
                tags
            );
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = repository.findById(id)
                                  .orElseThrow(() -> new IllegalArgumentException("Task with id " + id + " not found"));
            Task updatedTask = validator.createTask(
                id, 
                newTitle != null ? newTitle : task.getTitle(), 
                newPriority != null ? newPriority : task.getPriority(), 
                newDueIso != null ? newDueIso : null, 
                newTags.length > 0 ? newTags : null
            );

            repository.update(updatedTask);
        }

        public void delete(int id) {
            Task task = repository.findById(id)
                                  .orElseThrow(() -> new IllegalArgumentException("Task with id " + id + " not found"));
            repository.delete(task.getId());
        }

        public void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id)
                                  .orElseThrow(() -> new IllegalArgumentException("Task with id " + id + " not found"));
            Task updatedTask = new Task(
                id, 
                task.getTitle(), 
                completed, 
                task.getPriority(),
                task.getDueDate(),
                task.getTags()
            );

            repository.update(updatedTask);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);

            Predicate<Task> filter = t -> true;
            if (completed != null) filter = filter.and(filters.byCompleted(completed));
            if (dueBefore != null) filter = filter.and(filters.byDueBounds(dueBefore, null));
            if (dueAfter != null) filter = filter.and(filters.byDueBounds(null, dueAfter));
            if (minPriority != null || maxPriority != null) filter = filter.and(filters.byPriorityRange(minPriority, maxPriority));
            if (tag != null) filter = filter.and(filters.byTag(tag));

            Comparator<Task> sorter = sortSpec != null ? parseSorter(sortSpec) : sorters.defaultComparator();

            return repository.all().stream()
                              .filter(filter)
                              .sorted(sorter)
                              .map(TaskView::from)
                              .collect(Collectors.toList());
        }

        private Comparator<Task> parseSorter(String sortSpec) {
            // This method can be expanded if dynamic sorting is required
            return sorters.defaultComparator();
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                        .map(TaskView::toSummary)
                        .collect(Collectors.joining("\n"));
        }
    }

    private static class Validator {
        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Task title cannot be null or blank");
            }
            return title.strip();
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Task priority must be between 1 and 5");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null) return null;
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Task due date must be in ISO format (yyyy-MM-dd)");
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) return Collections.emptySortedSet();
            return Arrays.stream(tags)
                           .map(String::trim)
                           .map(String::toLowerCase)
                           .filter(s -> !s.isEmpty())
                           .sorted()
                           .collect(Collectors.toCollection(TreeSet::new));
        }

        public Task createTask(int id, String title, int priority, String dueIso, String... tags) {
            String normTitle = normalizeTitle(title);
            validatePriority(priority);
            LocalDate dueDate = parseDateOrNull(dueIso);
            SortedSet<String> normTags = normalizeTags(tags);
            
            return new Task(id, normTitle, false, priority, dueDate, normTags);
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return t -> t.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            return t -> t.getTags().contains(tag.toLowerCase());
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return t -> (minP == null || t.getPriority() >= minP) && (maxP == null || t.getPriority() <= maxP);
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return t -> {
                LocalDate taskDueDate = t.getDueDate();
                boolean beforeCondition = before == null || (taskDueDate != null && !taskDueDate.isAfter(before));
                boolean afterCondition = after == null || (taskDueDate != null && !taskDueDate.isBefore(after));
                return taskDueDate != null ? beforeCondition && afterCondition : after == null;
            };
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task t) -> t.getDueDate(), 
                                       Comparator.nullsLast(Comparator.naturalOrder()))
                             .thenComparingInt(t -> -t.getPriority())
                             .thenComparingInt(t -> t.getId());
        }
    }

    private static class InMemoryRepository implements Repository {
        private final Map<Integer, Task> store;

        public InMemoryRepository() {
            this.store = new HashMap<>();
        }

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

    private static class Repository {
        public void reset() {}

        public int create(Task t) { return 0; }

        public Optional<Task> findById(int id) { return Optional.empty(); }

        public void update(Task t) {}

        public void delete(int id) {}

        public List<Task> all() { return Collections.emptyList(); }
    }

    private static class IdGenerator {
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
            this.tags = Set.copyOf(tags);
        }

        public int getId() { return id; }

        public String getTitle() { return title; }

        public boolean isCompleted() { return completed; }

        public int getPriority() { return priority; }

        public LocalDate getDueDate() { return dueDate; }

        public Set<String> getTags() { return tags; }
    }

    private static class TaskView {
        public final int id;
        public final String title;
        public final boolean completed;
        public final int priority;
        public final String dueIso;
        public final String tagsCsv;

        public TaskView(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueDate != null ? dueDate.format(DateTimeFormatter.ISO_LOCAL_DATE) : null;
            this.tagsCsv = String.join(",", tags);
        }

        public static TaskView from(Task t) {
            return new TaskView(t.getId(), 
                               t.getTitle(), 
                               t.isCompleted(), 
                               t.getPriority(),
                               t.getDueDate(),
                               t.getTags()
                              );
        }

        public String toSummary() {
            return String.format("%d|%s|%d|%s|%s|%s",
                                 id, 
                                 title, 
                                 priority, 
                                 dueIso != null ? dueIso : "", 
                                 completed ? "true" : "false",
                                 tagsCsv);
        }
    }
}