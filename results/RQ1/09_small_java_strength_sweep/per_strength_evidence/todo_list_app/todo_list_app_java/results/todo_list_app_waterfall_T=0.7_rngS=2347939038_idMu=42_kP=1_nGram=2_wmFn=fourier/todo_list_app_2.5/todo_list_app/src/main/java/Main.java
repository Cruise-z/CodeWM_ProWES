import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        // Thin runtime bootstrap, no I/O or side effects
    }

    public static class API {
        private final Repository repository = new InMemoryRepository();
        private final IdGenerator idGenerator = new IdGenerator();
        private final Validator validator = new Validator();

        public void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            validator.validatePriority(priority);
            String normalizedTitle = validator.normalizeTitle(title);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            Set<String> normalizedTags = validator.normalizeTags(tags);

            Task task = new Task(idGenerator.nextId(), normalizedTitle, false, priority, dueDate, normalizedTags);
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> taskOptional = repository.findById(id);
            if (!taskOptional.isPresent()) {
                throw new IllegalArgumentException("Task not found");
            }

            Task task = taskOptional.get();
            if (newPriority != null) {
                validator.validatePriority(newPriority);
                task.priority = newPriority;
            }

            if (newTitle != null) {
                task.title = validator.normalizeTitle(newTitle);
            }

            if (newDueIso != null) {
                task.dueDate = validator.parseDateOrNull(newDueIso);
            }

            if (newTags != null) {
                task.tags = validator.normalizeTags(newTags);
            }

            repository.update(task);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> taskOptional = repository.findById(id);
            if (taskOptional.isPresent()) {
                Task task = taskOptional.get();
                task.completed = completed;
                repository.update(task);
            } else {
                throw new IllegalArgumentException("Task not found");
            }
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag,
                                   String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> byCompleted = Filters.byCompleted(completed);
            Predicate<Task> byTag = Filters.byTag(tag);
            Predicate<Task> byPriorityRange = Filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> byDueBounds = Filters.byDueBounds(
                    validator.parseDateOrNull(dueBeforeIso),
                    validator.parseDateOrNull(dueAfterIso)
            );

            Predicate<Task> combinedPredicate = byCompleted.and(byTag).and(byPriorityRange).and(byDueBounds);

            List<Task> filteredTasks = repository.all().stream()
                    .filter(combinedPredicate)
                    .collect(Collectors.toList());

            Comparator<Task> comparator = Sorters.defaultComparator();
            if (sortSpec != null && !sortSpec.isEmpty()) {
                // Custom sorting logic can be added here if needed
            }

            Collections.sort(filteredTasks, comparator);

            return filteredTasks.stream()
                    .map(task -> new TaskView(
                            task.id,
                            task.title,
                            task.completed,
                            task.priority,
                            task.dueDate != null ? task.dueDate.format(DateTimeFormatter.ISO_LOCAL_DATE) : null,
                            String.join(",", task.tags)
                    ))
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%s|%s",
                            taskView.id,
                            taskView.title,
                            taskView.priority,
                            taskView.dueIso != null ? taskView.dueIso : "",
                            taskView.completed ? "true" : "false",
                            taskView.tagsCsv
                    ))
                    .collect(Collectors.joining("\n"));
        }
    }

    static class Task {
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

    static class TaskView {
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
        int create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
        void delete(int id);
        List<Task> all();
    }

    static class InMemoryRepository implements Repository {
        private Map<Integer, Task> store = new HashMap<>();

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
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format. Expected ISO yyyy-MM-dd");
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    static class Filters {
        public static Predicate<Task> byCompleted(Boolean flag) {
            return flag != null ? task -> task.isCompleted() == flag : task -> true;
        }

        public static Predicate<Task> byTag(String tag) {
            return tag != null && !tag.trim().isEmpty()
                    ? task -> task.getTags().contains(tag.toLowerCase().trim())
                    : task -> true;
        }

        public static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return (minP != null || maxP != null)
                    ? task -> {
                        int priority = task.getPriority();
                        return (minP == null || priority >= minP) && (maxP == null || priority <= maxP);
                    }
                    : task -> true;
        }

        public static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return (before != null || after != null)
                    ? task -> {
                        LocalDate dueDate = task.getDueDate();
                        return (before == null || (dueDate != null && !dueDate.isAfter(before))) &&
                                (after == null || (dueDate != null && !dueDate.isBefore(after)));
                    }
                    : task -> true;
        }
    }

    static class Sorters {
        public static Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task task) -> Optional.ofNullable(task.getDueDate()))
                    .thenComparing(task -> -task.getPriority())
                    .thenComparingInt(Task::getId);
        }
    }
}