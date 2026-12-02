import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        // Entry point intentionally does nothing
    }

    public static class API {
        private static final Repository repository = new InMemoryRepository();
        private static final IdGenerator idGenerator = new IdGenerator();

        public static void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public static int create(String title, int priority, String dueIso, String... tags) {
            Validator validator = new Validator();
            int taskId = idGenerator.nextId();
            validator.validatePriority(priority);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            Set<String> normalizedTags = validator.normalizeTags(tags);
            Task newTask = new Task(taskId, validator.normalizeTitle(title), false, priority, dueDate, normalizedTags);
            repository.create(newTask);
            return newTask.getId();
        }

        public static void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> taskOptional = repository.findById(id);
            if (taskOptional.isPresent()) {
                Validator validator = new Validator();
                Task task = taskOptional.get();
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
                    task.setTags(validator.normalizeTags(newTags));
                }
                repository.update(task);
            } else {
                throw new IllegalArgumentException("Task with ID " + id + " does not exist.");
            }
        }

        public static void delete(int id) {
            repository.delete(id);
        }

        public static void setCompleted(int id, boolean completed) {
            Optional<Task> taskOptional = repository.findById(id);
            if (taskOptional.isPresent()) {
                taskOptional.get().setCompleted(completed);
                repository.update(taskOptional.get());
            } else {
                throw new IllegalArgumentException("Task with ID " + id + " does not exist.");
            }
        }

        public static List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Validator validator = new Validator();
            LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);
            
            Predicate<Task> filterByCompleted = Filters.byCompleted(completed);
            Predicate<Task> filterByTag = Filters.byTag(tag);
            Predicate<Task> filterByPriority = Filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> filterByDueBounds = Filters.byDueBounds(dueBefore, dueAfter);

            Comparator<Task> defaultComparator = Sorters.defaultComparator();
            Comparator<Task> customComparator = Optional.ofNullable(sortSpec)
                                                    .map(sortSpecString -> Sorters.customComparatorFromString(sortSpecString))
                                                    .orElse(defaultComparator);

            List<Task> allTasks = repository.all();
            return allTasks.stream()
                           .filter(filterByCompleted)
                           .filter(filterByTag)
                           .filter(filterByPriority)
                           .filter(filterByDueBounds)
                           .sorted(customComparator)
                           .map(Main::taskViewForTask)
                           .collect(Collectors.toList());
        }

        public static String summarize(List<TaskView> tasks) {
            return tasks.stream()
                       .map(taskView -> taskView.toString())
                       .collect(Collectors.joining(System.lineSeparator()));
        }

        private static TaskView taskViewForTask(Task task) {
            return new TaskView(
                    task.getId(),
                    task.getTitle(),
                    task.isCompleted(),
                    task.getPriority(),
                    task.getDueDateString(),
                    task.getTagsAsString()
            );
        }
    }

    private static class Task {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

        public Task(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = Objects.requireNonNull(title);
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

        public void setTitle(String title) {
            this.title = Objects.requireNonNull(title);
        }

        public boolean isCompleted() {
            return completed;
        }

        public void setCompleted(boolean completed) {
            this.completed = completed;
        }

        public int getPriority() {
            return priority;
        }

        public void setPriority(int priority) {
            this.priority = priority;
        }

        public LocalDate getDueDate() {
            return dueDate;
        }

        public void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        public String getDueDateString() {
            return Optional.ofNullable(dueDate)
                         .map(date -> date.format(DateTimeFormatter.ISO_LOCAL_DATE))
                         .orElse(null);
        }

        public Set<String> getTags() {
            return tags;
        }

        public void setTags(Set<String> tags) {
            this.tags = tags;
        }

        public String getTagsAsString() {
            return String.join(",", tags);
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
            this.title = Objects.requireNonNull(title);
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }

        @Override
        public String toString() {
            return String.format("%d|%s|%d|%s|%s|%s",
                    id, title, priority, dueIso, completed ? "true" : "false", tagsCsv
            );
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
        private int counter = 0;

        @Override
        public void reset() {
            store.clear();
            counter = 0;
        }

        @Override
        public int create(Task t) {
            int taskId = ++counter;
            t.setId(taskId);  // Assuming we can setId, if not, pass counter while creating new task
            store.put(taskId, t);
            return taskId;
        }

        @Override
        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public void update(Task t) {
            if (store.containsKey(t.getId())) {
                store.put(t.getId(), t);
            } else {
                throw new IllegalArgumentException("Task with ID " + t.getId() + " does not exist.");
            }
        }

        @Override
        public void delete(int id) {
            if (!store.containsKey(id)) {
                throw new IllegalArgumentException("Task with ID " + id + " does not exist.");
            }
            store.remove(id);
        }

        @Override
        public List<Task> all() {
            return new ArrayList<>(store.values());
        }
    }

    private static class IdGenerator {
        private int next = 0;

        public void reset() {
            next = 0;
        }

        public int nextId() {
            return ++next;
        }
    }

    private static class Validator {
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or empty.");
            }
            return title.trim();
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5.");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso.trim(), DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid ISO 8601 date format: " + dueIso, e);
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

    private static class Filters {
        public static Predicate<Task> byCompleted(Boolean completed) {
            return completed != null ? (Task t) -> t.isCompleted() == completed : (Task t) -> true;
        }

        public static Predicate<Task> byTag(String tag) {
            if (tag == null || tag.isEmpty()) {
                return (Task t) -> true;
            }
            String normalizedTag = tag.toLowerCase().trim();
            return (Task t) -> t.getTags().contains(normalizedTag);
        }

        public static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return (Task t) -> {
                int taskPriority = t.getPriority();
                boolean withinMin = minP == null || minP <= taskPriority;
                boolean withinMax = maxP == null || maxP >= taskPriority;
                return withinMin && withinMax;
            };
        }

        public static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return (Task t) -> {
                LocalDate taskDueDate = t.getDueDate();
                boolean withinBefore = before == null || (taskDueDate != null && !taskDueDate.isAfter(before));
                boolean withinAfter = after == null || (taskDueDate != null && !taskDueDate.isBefore(after));
                return withinBefore && withinAfter;
            };
        }
    }

    private static class Sorters {
        public static Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task t) -> t.getDueDate(), Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing((Task t) -> -t.getPriority()) // Priority high comes first
                    .thenComparing((Task t) -> t.getId());
        }

        public static Comparator<Task> customComparatorFromString(String sortSpec) {
            // This method would ideally parse sort specifications and build the custom comparator.
            // Since the sort specifications are not detailed in the requirements, this throws an exception.
            throw new UnsupportedOperationException("Custom sort specifications not yet implemented: " + sortSpec);
        }
    }
}