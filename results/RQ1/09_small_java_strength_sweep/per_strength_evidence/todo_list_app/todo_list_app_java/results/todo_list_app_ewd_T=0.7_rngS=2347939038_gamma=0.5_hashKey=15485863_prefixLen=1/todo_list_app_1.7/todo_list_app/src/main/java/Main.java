import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        // Bootstrap the application, no side effects
    }

    public static final class API {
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
            Task task = validator.validateAndNormalizeTask(title, priority, dueIso, tags);
            task.setId(idGenerator.nextId());
            repository.create(task);
            return task.getId();
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));
            Task updatedTask = validator.validateAndNormalizeTask(newTitle, newPriority, newDueIso, newTags);
            updatedTask.setId(id);
            updatedTask.setCompleted(existingTask.isCompleted());
            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));
            task.setCompleted(completed);
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);

            Predicate<Task> byCompleted = filters.byCompleted(completed);
            Predicate<Task> byTag = filters.byTag(tag);
            Predicate<Task> byPriorityRange = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> byDueBounds = filters.byDueBounds(dueBefore, dueAfter);

            Comparator<Task> comparator = Optional.ofNullable(sortSpec)
                    .map(spec -> Comparator.comparingInt(Task::getId)) // Placeholder for custom sort spec
                    .orElseGet(sorters::defaultComparator);

            return repository.all().stream()
                    .filter(byCompleted.and(byTag).and(byPriorityRange).and(byDueBounds))
                    .sorted(comparator)
                    .map(task -> new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(),
                            task.getDueDate() != null ? task.getDueDate().toString() : null,
                            String.join(",", task.getTags())))
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(task -> String.format("%d|%s|%d|%s|%b|%s",
                            task.id, task.title, task.priority, task.dueIso, task.completed, task.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }
    }

    static final class Task {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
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

        public Set<String> getTags() {
            return tags;
        }

        public void setTags(Set<String> tags) {
            this.tags = tags;
        }
    }

    static final class TaskView {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private String dueIso;
        private String tagsCsv;

        TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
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

    static final class InMemoryRepository implements Repository {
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

    static final class IdGenerator {
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    static final class Validator {
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        public Task validateAndNormalizeTask(String title, Integer priority, String dueIso, String... tags) {
            String normalizedTitle = normalizeTitle(title);
            validatePriority(priority);
            LocalDate dueDate = parseDateOrNull(dueIso);
            SortedSet<String> normalizedTags = normalizeTags(tags);
            return new Task(null, normalizedTitle, false, priority, dueDate, normalizedTags);
        }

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
            try {
                return dueIso != null ? LocalDate.parse(dueIso, DATE_FORMATTER) : null;
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(tag -> tag.trim().toLowerCase(Locale.ROOT))
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    static final class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return flag == null ? task -> true : task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null) {
                return task -> true;
            }
            String normalizedTag = tag.trim().toLowerCase(Locale.ROOT);
            return task -> task.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            Predicate<Task> minPredicate = minP == null ? task -> true : task -> task.getPriority() >= minP;
            Predicate<Task> maxPredicate = maxP == null ? task -> true : task -> task.getPriority() <= maxP;
            return minPredicate.and(maxPredicate);
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            Predicate<Task> beforePredicate = before == null ? task -> true : task -> task.getDueDate() == null || task.getDueDate().isBefore(before.plusDays(1));
            Predicate<Task> afterPredicate = after == null ? task -> true : task -> task.getDueDate() == null || task.getDueDate().isAfter(after.minusDays(1));
            return beforePredicate.and(afterPredicate);
        }
    }

    static final class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.<Task, LocalDate>comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing(Task::getPriority, Comparator.reverseOrder())
                    .thenComparingInt(Task::getId);
        }
    }
}