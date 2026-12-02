import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {

    // Runtime entry point that does nothing but initialize the application
    public static void main(String[] args) {}

    // Public static nested class that exposes the deterministic API
    public static class API {
        private static final Repository repository = new InMemoryRepository();
        private static final Validator validator = new Validator();
        private static final Filters filters = new Filters();
        private static final Sorters sorters = new Sorters();
        private static final IdGenerator idGenerator = new IdGenerator();

        // Resets the application state
        public static void reset() {
            repository.reset();
            idGenerator.reset();
        }

        // Creates a new task and returns its ID
        public static int create(String title, int priority, String dueIso, String... tags) {
            Task task = new Task(
                idGenerator.nextId(),
                validator.normalizeTitle(title),
                false,
                validator.validatePriority(priority),
                validator.parseDateOrNull(dueIso),
                validator.normalizeTags(tags)
            );
            repository.create(task);
            return task.getId();
        }

        // Edits an existing task
        public static void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isPresent()) {
                Task task = optionalTask.get();
                Task updatedTask = new Task(
                    task.getId(),
                    newTitle != null ? validator.normalizeTitle(newTitle) : task.getTitle(),
                    task.isCompleted(),
                    newPriority != null ? validator.validatePriority(newPriority) : task.getPriority(),
                    newDueIso != null ? validator.parseDateOrNull(newDueIso) : task.getDueDate(),
                    newTags.length > 0 ? validator.normalizeTags(newTags) : task.getTags()
                );
                repository.update(updatedTask);
            }
        }

        // Deletes a task by its ID
        public static void delete(int id) {
            repository.delete(id);
        }

        // Sets the completed status of a task
        public static void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            optionalTask.ifPresent(task -> {
                Task updatedTask = new Task(
                    task.getId(),
                    task.getTitle(),
                    completed,
                    task.getPriority(),
                    task.getDueDate(),
                    task.getTags()
                );
                repository.update(updatedTask);
            });
        }

        // Lists tasks based on various criteria and sorts them
        public static List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority,
                                          String tag, String dueBeforeIso, String dueAfterIso,
                                          String sortSpec) {
            Predicate<Task> filter = filters.allOf(
                filters.byCompleted(completed),
                filters.byTag(tag),
                filters.byPriorityRange(minPriority, maxPriority),
                filters.byDueBounds(
                    validator.parseDateOrNull(dueBeforeIso),
                    validator.parseDateOrNull(dueAfterIso)
                )
            );

            Comparator<Task> comparator = sortSpec != null
                ? sorters.parseComparator(sortSpec)
                : sorters.defaultComparator();

            return repository.all().stream()
                .filter(filter)
                .sorted(comparator)
                .map(toTaskView)
                .collect(Collectors.toList());
        }

        // Summarizes a list of task views into a formatted string
        public static String summarize(List<TaskView> tasks) {
            return tasks.stream()
                .map(taskView ->
                    taskView.getId() + "|" +
                    taskView.getTitle() + "|" +
                    taskView.getPriority() + "|" +
                    taskView.getDueIso() + "|" +
                    taskView.isCompleted() + "|" +
                    taskView.getTagsCsv()
                )
                .collect(Collectors.joining("\n"));
        }

        // Converts Task to TaskView
        private static final Function<Task, TaskView> toTaskView = task ->
            new TaskView(
                task.getId(),
                task.getTitle(),
                task.isCompleted(),
                task.getPriority(),
                Optional.ofNullable(task.getDueDate()).map(DateTimeFormatter.ISO_LOCAL_DATE::format).orElse(""),
                String.join(",", task.getTags())
            );
    }

    // Domain entity representing a task
    private static class Task {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final LocalDate dueDate;
        private final SortedSet<String> tags;

        public Task(int id, String title, boolean completed, int priority, LocalDate dueDate, SortedSet<String> tags) {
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

        public SortedSet<String> getTags() {
            return tags;
        }
    }

    // DTO for task views to be displayed or summarized
    private static class TaskView {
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

    // Repository boundary for task persistence
    private static interface Repository {
        void reset();
        void create(Task task);
        Optional<Task> findById(int id);
        void update(Task task);
        void delete(int id);
        List<Task> all();
    }

    // In-memory repository implementing Repository boundary
    private static class InMemoryRepository implements Repository {
        private Map<Integer, Task> store = new HashMap<>();

        @Override
        public void reset() {
            store.clear();
        }

        @Override
        public void create(Task task) {
            store.put(task.getId(), task);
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

    // Deterministic ID generator that resets and restarts at 1
    private static class IdGenerator {
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    // Validation utilities
    private static class Validator {
        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title.trim();
        }

        public int validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
            return priority;
        }

        public LocalDate parseDateOrNull(String isoDate) {
            if (isoDate == null) {
                return null;
            }
            try {
                return LocalDate.parse(isoDate, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid ISO date: " + isoDate);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags.length == 0) {
                return new TreeSet<>();
            }
            return Arrays.stream(tags)
                .map(String::strip)
                .map(String::toLowerCase)
                .distinct()
                .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    // Utilities to build filtering predicates for Tasks
    private static class Filters {
        public Predicate<Task> allOf(Predicate<Task>... filters) {
            Predicate<Task> allFilters = t -> true;
            for (Predicate<Task> filter : filters) {
                if (filter != null) {
                    allFilters = allFilters.and(filter);
                }
            }
            return allFilters;
        }

        public Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return t -> true;
            }
            return t -> t.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null) {
                return t -> true;
            }
            String normalizedTag = tag.trim().toLowerCase();
            return t -> t.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return t -> true;
            }
            if (minP != null && maxP != null) {
                return t -> t.getPriority() >= minP && t.getPriority() <= maxP;
            }
            if (minP != null) {
                return t -> t.getPriority() >= minP;
            }
            if (maxP != null) {
                return t -> t.getPriority() <= maxP;
            }
            return t -> true;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return t -> true;
            }
            if (before != null && after != null) {
                return t -> (t.getDueDate() != null && t.getDueDate().isBefore(before.plusDays(1)))
                    && (t.getDueDate() != null && t.getDueDate().isAfter(after.minusDays(1)));
            }
            if (before != null) {
                return t -> (t.getDueDate() != null && t.getDueDate().isBefore(before.plusDays(1)));
            }
            if (after != null) {
                return t -> (t.getDueDate() != null && t.getDueDate().isAfter(after.minusDays(1)));
            }
            return t -> true;
        }
    }

    // Utilities to build comparators for Tasks
    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task t) -> Optional.ofNullable(t.getDueDate()).orElse(LocalDate.MAX))
                           .thenComparingInt(task -> -task.getPriority())
                           .thenComparingInt(Task::getId);
        }

        public Comparator<Task> parseComparator(String sortSpec) {
            // This can be implemented if different sorting specs are allowed, currently using default
            // Example: return Comparator.comparing(sortField(sortSpec));
            // where sortField is a method that maps sort field names to task fields and their comparators
            // Returning default comparator for now
            return defaultComparator();
        }
    }
}