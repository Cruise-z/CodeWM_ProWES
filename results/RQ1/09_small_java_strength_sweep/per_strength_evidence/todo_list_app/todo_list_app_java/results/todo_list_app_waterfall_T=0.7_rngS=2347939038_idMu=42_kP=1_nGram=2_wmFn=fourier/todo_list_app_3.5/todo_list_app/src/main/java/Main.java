import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {}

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
            validator.validatePriority(priority);
            String normalizedTitle = validator.normalizeTitle(title);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            Set<String> normalizedTags = validator.normalizeTags(tags);
            Task task = new Task(idGenerator.nextId(), normalizedTitle, false, priority, dueDate, normalizedTags);
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task with id " + id + " not found.");
            }
            Task task = optionalTask.get();
            String title = newTitle != null ? validator.normalizeTitle(newTitle) : task.getTitle();
            int priority = newPriority != null ? validator.validatePriority(newPriority) : task.getPriority();
            LocalDate dueDate = newDueIso != null ? validator.parseDateOrNull(newDueIso) : task.getDueDate();
            Set<String> tags = newTags.length > 0 ? validator.normalizeTags(newTags) : task.getTags();
            Task updatedTask = new Task(task.getId(), title, task.isCompleted(), priority, dueDate, tags);
            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task with id " + id + " not found.");
            }
            Task task = optionalTask.get();
            Task updatedTask = new Task(task.getId(), task.getTitle(), completed, task.getPriority(), task.getDueDate(), task.getTags());
            repository.update(updatedTask);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> byCompleted = completed != null ? filters.byCompleted(completed) : task -> true;
            Predicate<Task> byTag = tag != null ? filters.byTag(tag) : task -> true;
            Predicate<Task> byPriorityRange = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> byDueBounds = filters.byDueBounds(validator.parseDateOrNull(dueBeforeIso), validator.parseDateOrNull(dueAfterIso));
            Comparator<Task> comparator = sortSpec != null ? getComparatorFromString(sortSpec) : sorters.defaultComparator();

            return repository.all().stream()
                    .filter(byCompleted.and(byTag).and(byPriorityRange).and(byDueBounds))
                    .sorted(comparator)
                    .map(task -> new TaskView(
                            task.getId(),
                            task.getTitle(),
                            task.isCompleted(),
                            task.getPriority(),
                            task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : null,
                            String.join(",", task.getTags())))
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%s|%s",
                            taskView.id,
                            taskView.title,
                            taskView.priority,
                            taskView.dueIso != null ? taskView.dueIso : "",
                            taskView.completed ? "done" : "",
                            taskView.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }

        private Comparator<Task> getComparatorFromString(String sortSpec) {
            // This method can be extended to support multiple sort specifications
            return sorters.defaultComparator();
        }
    }

    static class Task {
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
        int create(Task task);
        Optional<Task> findById(int id);
        void update(Task task);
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
        private static final int MIN_PRIORITY = 1;
        private static final int MAX_PRIORITY = 5;
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank.");
            }
            return title.trim();
        }

        public int validatePriority(int priority) {
            if (priority < MIN_PRIORITY || priority > MAX_PRIORITY) {
                throw new IllegalArgumentException("Priority must be between " + MIN_PRIORITY + " and " + MAX_PRIORITY + ".");
            }
            return priority;
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format. Expected ISO yyyy-MM-dd.", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new)); // TreeSet maintains natural ordering (ASCII sort)
        }
    }

    static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return task -> flag.equals(task.isCompleted());
        }

        public Predicate<Task> byTag(String tag) {
            return task -> task.getTags().contains(tag.toLowerCase());
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return task -> {
                if (minP == null && maxP == null) {
                    return true;
                }
                if (minP != null && maxP != null) {
                    return task.getPriority() >= minP && task.getPriority() <= maxP;
                }
                if (minP != null) {
                    return task.getPriority() >= minP;
                }
                return task.getPriority() <= maxP;
            };
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                LocalDate dueDate = task.getDueDate();
                if (before == null && after == null) {
                    return true;
                }
                if (before != null && after != null) {
                    return (dueDate != null && !dueDate.isAfter(before)) && (dueDate != null && !dueDate.isBefore(after));
                }
                if (before != null) {
                    return dueDate != null && !dueDate.isAfter(before);
                }
                return dueDate != null && !dueDate.isBefore(after);
            };
        }
    }

    static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task task) -> Optional.ofNullable(task.getDueDate()))
                    .thenComparing(task -> -task.getPriority())
                    .thenComparingInt(Task::getId);
        }
    }
}