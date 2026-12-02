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
        private static final Validator validator = new Validator();
        private static final Filters filters = new Filters();
        private static final Sorters sorters = new Sorters();

        public static void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public static int create(String title, int priority, String dueIso, String... tags) {
            Task task = validator.validateAndNormalize(title, priority, dueIso, tags);
            task.setId(idGenerator.nextId());
            repository.create(task);
            return task.getId();
        }

        public static void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isPresent()) {
                Task task = optionalTask.get();
                task.setTitle(validator.normalizeTitle(newTitle));
                if (newPriority != null) validator.validatePriority(newPriority);
                task.setPriority(newPriority != null ? newPriority : task.getPriority());
                task.setDueDate(validator.parseDateOrNull(newDueIso));
                task.setTags(validator.normalizeTags(newTags));
                repository.update(task);
            }
        }

        public static void delete(int id) {
            repository.delete(id);
        }

        public static void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isPresent()) {
                Task task = optionalTask.get();
                task.setCompleted(completed);
                repository.update(task);
            }
        }

        public static List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Task> allTasks = repository.all();
            Predicate<Task> byCompleted = completed != null ? filters.byCompleted(completed) : task -> true;
            Predicate<Task> byTag = tag != null ? filters.byTag(tag) : task -> true;
            Predicate<Task> byPriority = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> byDueBounds = filters.byDueBounds(validator.parseDateOrNull(dueBeforeIso), validator.parseDateOrNull(dueAfterIso));

            Comparator<Task> comparator = sortSpec != null ? sorters.customComparator(sortSpec) : sorters.defaultComparator();
            return allTasks.stream()
                    .filter(byCompleted)
                    .filter(byTag)
                    .filter(byPriority)
                    .filter(byDueBounds)
                    .sorted(comparator)
                    .map(API::convertToTaskView)
                    .collect(Collectors.toList());
        }

        public static String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%s|%s",
                            taskView.id, taskView.title, taskView.priority,
                            Optional.ofNullable(taskView.dueIso).orElse(""),
                            taskView.completed ? "done" : "",
                            taskView.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }

        private static TaskView convertToTaskView(Task task) {
            TaskView taskView = new TaskView();
            taskView.id = task.getId();
            taskView.title = task.getTitle();
            taskView.completed = task.isCompleted();
            taskView.priority = task.getPriority();
            taskView.dueIso = task.getDueDate() != null ? DateTimeFormatter.ISO_LOCAL_DATE.format(task.getDueDate()) : null;
            taskView.tagsCsv = task.getTags().stream().sorted().collect(Collectors.joining(","));
            return taskView;
        }
    }

    static class Task {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

        public int getId() { return id; }
        public String getTitle() { return title; }
        public boolean isCompleted() { return completed; }
        public int getPriority() { return priority; }
        public LocalDate getDueDate() { return dueDate; }
        public Set<String> getTags() { return tags; }

        public void setId(int id) { this.id = id; }
        public void setTitle(String title) { this.title = title; }
        public void setCompleted(boolean completed) { this.completed = completed; }
        public void setPriority(int priority) { this.priority = priority; }
        public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
        public void setTags(Set<String> tags) { this.tags = tags; }
    }

    static class TaskView {
        int id;
        String title;
        boolean completed;
        int priority;
        String dueIso;
        String tagsCsv;
    }

    interface Repository {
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

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    static class Validator {
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        public String normalizeTitle(String title) {
            if (title == null) throw new IllegalArgumentException("Title cannot be null");
            String trimmedTitle = title.trim();
            if (trimmedTitle.isEmpty()) throw new IllegalArgumentException("Title cannot be blank");
            return trimmedTitle;
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) throw new IllegalArgumentException("Priority must be between 1 and 5");
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null) return null;
            try {
                return LocalDate.parse(dueIso, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .filter(tag -> tag != null && !tag.trim().isEmpty())
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return task -> flag.equals(task.isCompleted());
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null) return task -> true;
            String normalizedTag = tag.toLowerCase().trim();
            return task -> task.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return task -> {
                int taskPriority = task.getPriority();
                return (minP == null || taskPriority >= minP) && (maxP == null || taskPriority <= maxP);
            };
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                LocalDate taskDueDate = task.getDueDate();
                return (before == null || taskDueDate != null && !taskDueDate.isAfter(before)) &&
                        (after == null || taskDueDate != null && !taskDueDate.isBefore(after));
            };
        }
    }

    static class Sorters {
        private static final Comparator<Task> DUE_DATE_COMPARATOR = Comparator.comparing((Task t) -> t.getDueDate()).thenComparing(t -> t.getId());
        private static final Comparator<Task> PRIORITY_COMPARATOR = Comparator.comparingInt(Task::getPriority).reversed();

        public Comparator<Task> defaultComparator() {
            return DUE_DATE_COMPARATOR.thenComparing(PRIORITY_COMPARATOR).thenComparingInt(Task::getId);
        }

        public Comparator<Task> customComparator(String sortSpec) {
            // For simplicity, we assume the sortSpec is well-formed and correctly parsed
            // In a production system, additional validation might be necessary
            // This method is left as a placeholder for custom sorting rules
            return defaultComparator();
        }
    }
}