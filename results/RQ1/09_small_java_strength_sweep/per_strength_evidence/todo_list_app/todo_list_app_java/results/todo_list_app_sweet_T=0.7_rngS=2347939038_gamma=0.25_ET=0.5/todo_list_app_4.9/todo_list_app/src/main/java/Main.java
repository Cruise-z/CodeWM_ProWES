import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static class API {
        private static final Repository repository = new InMemoryRepository();
        private static final IdGenerator idGenerator = new IdGenerator();
        private static final Validator validator = new Validator();
        private static final Filters filters = new Filters();
        private static final Sorters sorters = new Sorters();

        public static void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public static int create(String title, int priority, String dueIso, String... tags) {
            validator.validatePriority(priority);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            Set<String> normalizedTags = validator.normalizeTags(tags);
            Task task = new Task(idGenerator.nextId(), title, false, priority, dueDate, normalizedTags);
            return repository.create(task);
        }

        public static void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task with id " + id + " not found");
            }
            Task task = optionalTask.get();
            validator.validatePriority(newPriority);
            LocalDate newDueDate = validator.parseDateOrNull(newDueIso);
            Set<String> newNormalizedTags = validator.normalizeTags(newTags);
            Task updatedTask = new Task(task.getId(), newTitle, task.isCompleted(), newPriority, newDueDate, newNormalizedTags);
            repository.update(updatedTask);
        }

        public static void delete(int id) {
            repository.delete(id);
        }

        public static void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task with id " + id + " not found");
            }
            Task task = optionalTask.get();
            Task updatedTask = new Task(task.getId(), task.getTitle(), completed, task.getPriority(), task.getDueDate(), task.getTags());
            repository.update(updatedTask);
        }

        public static List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Task> tasks = repository.all();
            Predicate<Task> allFilters = combinedFilters(completed, minPriority, maxPriority, tag, dueBeforeIso, dueAfterIso);
            List<Task> filteredTasks = tasks.stream().filter(allFilters).collect(Collectors.toList());

            Comparator<Task> comparator = sortSpec != null ? Sorters.parseSortSpec(sortSpec) : sorters.defaultComparator();
            filteredTasks.sort(comparator);

            return filteredTasks.stream().map(TaskView::new).collect(Collectors.toList());
        }

        public static String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                            taskView.id,
                            taskView.title,
                            taskView.priority,
                            taskView.dueIso != null ? taskView.dueIso : "",
                            taskView.completed,
                            taskView.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }

        private static Predicate<Task> combinedFilters(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso) {
            Predicate<Task> allFilters = Predicates.alwaysTrue();
            if (completed != null) {
                allFilters = allFilters.and(filters.byCompleted(completed));
            }
            if (tag != null && !tag.isEmpty()) {
                allFilters = allFilters.and(filters.byTag(tag));
            }
            if (minPriority != null || maxPriority != null) {
                allFilters = allFilters.and(filters.byPriorityRange(minPriority, maxPriority));
            }
            LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);
            if (dueBefore != null || dueAfter != null) {
                allFilters = allFilters.and(filters.byDueBounds(dueBefore, dueAfter));
            }
            return allFilters;
        }
    }

    public static class Task {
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
            this.tags = new TreeSet<>(tags);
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

    public static class TaskView {
        public final int id;
        public final String title;
        public final boolean completed;
        public final int priority;
        public final String dueIso;
        public final String tagsCsv;

        public TaskView(Task task) {
            this.id = task.getId();
            this.title = task.getTitle();
            this.completed = task.isCompleted();
            this.priority = task.getPriority();
            this.dueIso = task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : null;
            this.tagsCsv = String.join(",", task.getTags());
        }
    }

    public static interface Repository {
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
        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title.trim();
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso.trim(), DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format, must be ISO yyyy-MM-dd", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) {
                if (tag != null && !tag.trim().isEmpty()) {
                    normalizedTags.add(tag.trim().toLowerCase());
                }
            }
            return normalizedTags;
        }
    }

    public static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            Set<String> normalizedTag = new Validator().normalizeTags(tag);
            return task -> task.getTags().contains(normalizedTag.first());
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            int minPriority = minP != null ? minP : Integer.MIN_VALUE;
            int maxPriority = maxP != null ? maxP : Integer.MAX_VALUE;
            return task -> task.getPriority() >= minPriority && task.getPriority() <= maxPriority;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                LocalDate taskDueDate = task.getDueDate();
                if (taskDueDate == null) {
                    return false;
                }
                boolean beforeCondition = before == null || taskDueDate.isBefore(before) || taskDueDate.isEqual(before);
                boolean afterCondition = after == null || taskDueDate.isAfter(after) || taskDueDate.isEqual(after);
                return beforeCondition && afterCondition;
            };
        }
    }

    public static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator
                    .comparing((Task task) -> task.getDueDate(), Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing(task -> task.getPriority(), Comparator.reverseOrder())
                    .thenComparing(task -> task.getId());
        }

        public static Comparator<Task> parseSortSpec(String sortSpec) {
            // Implement sortSpec parsing here if needed. Placeholder returns default for now.
            return new Sorters().defaultComparator();
        }
    }

    public static class Predicates {
        public static <T> Predicate<T> alwaysTrue() {
            return any -> true;
        }
    }

    public static void main(String[] args) {
        // Bootstrap the application.
    }
}