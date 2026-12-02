import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        // Entry point does nothing except initialize the API
    }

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
            String normalizedTitle = validator.normalizeTitle(title);
            Set<String> normalizedTags = validator.normalizeTags(tags);
            Task task = new Task(idGenerator.nextId(), normalizedTitle, false, priority, dueDate, normalizedTags);
            return repository.create(task);
        }

        public static void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));

            if (newPriority != null) {
                validator.validatePriority(newPriority);
            }
            LocalDate newDueDate = newDueIso != null ? validator.parseDateOrNull(newDueIso) : existingTask.getDueDate();
            String normalizedTitle = newTitle != null ? validator.normalizeTitle(newTitle) : existingTask.getTitle();
            Integer finalPriority = newPriority != null ? newPriority : existingTask.getPriority();
            Set<String> normalizedTags = newTags.length > 0 ? validator.normalizeTags(newTags) : existingTask.getTags();

            Task updatedTask = new Task(id, normalizedTitle, existingTask.isCompleted(), finalPriority, newDueDate, normalizedTags);
            repository.update(updatedTask);
        }

        public static void delete(int id) {
            repository.delete(id);
        }

        public static void setCompleted(int id, boolean completed) {
            Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));
            Task updatedTask = new Task(existingTask.getId(), existingTask.getTitle(), completed, existingTask.getPriority(), existingTask.getDueDate(), existingTask.getTags());
            repository.update(updatedTask);
        }

        public static List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> byCompleted = completed != null ? filters.byCompleted(completed) : task -> true;
            Predicate<Task> byTag = tag != null ? filters.byTag(tag) : task -> true;
            Predicate<Task> byPriorityRange = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> byDueBounds = filters.byDueBounds(
                    dueBeforeIso != null ? validator.parseDateOrNull(dueBeforeIso) : null,
                    dueAfterIso != null ? validator.parseDateOrNull(dueAfterIso) : null);

            Comparator<Task> comparator = sortSpec != null ? TaskView.comparatorFromSpec(sortSpec) : sorters.defaultComparator();

            return repository.all().stream()
                    .filter(byCompleted)
                    .filter(byTag)
                    .filter(byPriorityRange)
                    .filter(byDueBounds)
                    .sorted(comparator)
                    .map(task -> new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(), task.getDueDate(), task.getTags()))
                    .collect(Collectors.toList());
        }

        public static String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%s|%s",
                            taskView.id, taskView.title, taskView.priority, taskView.dueIso, taskView.completed ? "done" : "", taskView.tagsCsv))
                    .collect(Collectors.joining("\n"));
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
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final String dueIso;
        private final String tagsCsv;

        public TaskView(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueDate != null ? dueDate.format(DateTimeFormatter.ISO_LOCAL_DATE) : "";
            this.tagsCsv = String.join(",", tags);
        }

        public static Comparator<Task> comparatorFromSpec(String sortSpec) {
            // Implement custom comparator from sort spec if needed
            return API.sorters.defaultComparator();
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
            if (dueIso == null || dueIso.isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new)); // TreeSet for natural ordering
        }
    }

    static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            String normalizedTag = tag.toLowerCase().trim();
            return task -> task.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return task -> {
                if (minP != null && task.getPriority() < minP) {
                    return false;
                }
                if (maxP != null && task.getPriority() > maxP) {
                    return false;
                }
                return true;
            };
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                LocalDate dueDate = task.getDueDate();
                if (before != null && (dueDate == null || dueDate.isAfter(before))) {
                    return false;
                }
                if (after != null && (dueDate == null || dueDate.isBefore(after))) {
                    return false;
                }
                return true;
            };
        }
    }

    static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.<Task, LocalDate>comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparingInt(task -> -task.getPriority()) // Descending order for priority
                    .thenComparingInt(Task::getId); // Ascending order for id
        }
    }
}