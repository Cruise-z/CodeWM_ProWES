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
        private static final InMemoryRepository repository = new InMemoryRepository();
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
                        id,
                        Optional.ofNullable(newTitle).map(validator::normalizeTitle).orElse(task.getTitle()),
                        task.isCompleted(),
                        Optional.ofNullable(newPriority).map(validator::validatePriority).orElse(task.getPriority()),
                        Optional.ofNullable(newDueIso).map(validator::parseDateOrNull).orElse(task.getDueDate()),
                        Optional.of(newTags).filter(t -> t.length > 0).map(validator::normalizeTags).orElse(task.getTags())
                );
                repository.update(updatedTask);
            }
        }

        // Deletes a task by its ID
        public static void delete(int id) {
            repository.delete(id);
        }

        // Sets the completed state of a task
        public static void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            optionalTask.ifPresent(task -> {
                Task updatedTask = new Task(
                        id,
                        task.getTitle(),
                        completed,
                        task.getPriority(),
                        task.getDueDate(),
                        task.getTags()
                );
                repository.update(updatedTask);
            });
        }

        // Lists tasks based on the provided filters and sort specifications
        public static List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority,
                                          String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            LocalDate dueBefore = Optional.ofNullable(dueBeforeIso).map(validator::parseDateOrNull).orElse(null);
            LocalDate dueAfter = Optional.ofNullable(dueAfterIso).map(validator::parseDateOrNull).orElse(null);

            Predicate<Task> filter = filters.defaultPredicate()
                    .and(filters.byCompleted(completed))
                    .and(filters.byTag(tag))
                    .and(filters.byPriorityRange(minPriority, maxPriority))
                    .and(filters.byDueBounds(dueBefore, dueAfter));

            Comparator<Task> comparator = Optional.ofNullable(sortSpec).map(Sorters::fromSpec).orElseGet(sorters::defaultComparator);

            return repository.all()
                    .stream()
                    .filter(filter)
                    .sorted(comparator)
                    .map(toTaskView)
                    .collect(Collectors.toList());
        }

        // Summarizes a list of task views into a stable deterministic string format
        public static String summarize(List<TaskView> tasks) {
            StringBuilder sb = new StringBuilder();
            for (TaskView taskView : tasks) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(taskView.getId()).append('|')
                    .append(taskView.getTitle()).append('|')
                    .append(taskView.getPriority()).append('|')
                    .append(taskView.getDueIso()).append('|')
                    .append(taskView.getCompleted()).append('|')
                    .append(taskView.getTagsCsv());
            }
            return sb.toString();
        }

        // Converts a task to its corresponding task view
        private static TaskView toTaskView(Task task) {
            String dueIso = Optional.ofNullable(task.getDueDate()).map(DateTimeFormatter.ISO_LOCAL_DATE::format).orElse("");
            String tagsCsv = String.join(",", task.getTags());

            return new TaskView(
                    task.getId(),
                    task.getTitle(),
                    task.isCompleted(),
                    task.getPriority(),
                    dueIso,
                    tagsCsv
            );
        }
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
            this.tags = Collections.unmodifiableSortedSet(new TreeSet<>(tags));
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

    // Data transfer object representing a task view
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

    // Defines the repository boundary
    private static interface Repository {
        void reset();
        void create(Task task);
        Optional<Task> findById(int id);
        void update(Task task);
        void delete(int id);
        List<Task> all();
    }

    // Provides in-memory storage implementation
    private static class InMemoryRepository implements Repository {
        private final Map<Integer, Task> store = new HashMap<>();

        @Override
        public void reset() {
            store.clear();
        }

        @Override
        public void create(Task task) {
            if (task != null) {
                store.put(task.getId(), task);
            }
        }

        @Override
        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public void update(Task task) {
            if (task != null && store.containsKey(task.getId())) {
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

    // Provides unique ID generation
    private static class IdGenerator {
        private static int next = 1;

        public static void reset() {
            IdGenerator.next = 1;
        }

        public static int nextId() {
            return IdGenerator.next++;
        }
    }

    // Validates and normalizes data
    private static class Validator {
        public static String normalizeTitle(String title) {
            if (title == null) {
                throw new IllegalArgumentException("Title cannot be null");
            }
            String trimmedTitle = title.trim();
            if (trimmedTitle.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be empty after trimming");
            }
            return trimmedTitle;
        }

        public static int validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
            return priority;
        }

        public static LocalDate parseDateOrNull(String isoString) {
            if (isoString == null) {
                return null;
            }
            try {
                return LocalDate.parse(isoString, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid ISO date string");
            }
        }

        public static SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return new TreeSet<>();
            }
            return Arrays.stream(tags)
                    .map(String::strip)
                    .map(String::toLowerCase)
                    .distinct()
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    // Provides various predicates for filtering
    private static class Filters {
        public static Predicate<Task> defaultPredicate() {
            return t -> true;
        }

        public static Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return defaultPredicate();
            }
            return t -> t.isCompleted() == flag;
        }

        public static Predicate<Task> byTag(String tag) {
            if (tag == null) {
                return defaultPredicate();
            }
            String lowerCaseTag = tag.toLowerCase();
            return t -> t.getTags().contains(lowerCaseTag);
        }

        public static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return defaultPredicate();
            }
            int min = minP == null ? Integer.MIN_VALUE : minP;
            int max = maxP == null ? Integer.MAX_VALUE : maxP;
            if (min > max) {
                return t -> false;
            }
            return t -> t.getPriority() >= min && t.getPriority() <= max;
        }

        public static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return defaultPredicate();
            }
            LocalDate lowerBound = Optional.ofNullable(after).orElse(LocalDate.MIN);
            LocalDate upperBound = Optional.ofNullable(before).orElse(LocalDate.MAX);
            if (lowerBound.isAfter(upperBound)) {
                return t -> false;
            }
            return t -> {
                LocalDate date = t.getDueDate() != null ? t.getDueDate() : LocalDate.MAX;
                return !date.isBefore(lowerBound) && !date.isAfter(upperBound);
            };
        }
    }

    // Provides comparators for sorting
    private static class Sorters {
        public static Comparator<Task> defaultComparator() {
            Comparator<Task> dueComparator = Comparator.comparing((Task t) -> Optional.ofNullable(t.getDueDate()).orElse(LocalDate.MAX));
            Comparator<Task> priorityComparator = Comparator.comparingInt(Task::getPriority).reversed();
            Comparator<Task> idComparator = Comparator.comparingInt(Task::getId);
            return dueComparator.thenComparing(priorityComparator).thenComparing(idComparator);
        }

        public static Comparator<Task> fromSpec(String sortSpec) {
            // Placeholder implementation, assuming simple field names in spec for sorting
            // Example: "+priority,-id" for ascending by priority then descending by id
            // This would require parsing logic which can be implemented if needed
            // Current implementation defaults to the predefined comparator
            return defaultComparator();
        }
    }
}