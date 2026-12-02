import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {

    public static class Task {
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

        public Task copyWithChanges(boolean newCompleted, String newTitle, Integer newPriority, LocalDate newDueDate, SortedSet<String> newTags) {
            return new Task(
                    this.id,
                    Optional.ofNullable(newTitle).orElse(this.title),
                    newCompleted != this.completed ? newCompleted : this.completed,
                    Optional.ofNullable(newPriority).orElse(this.priority),
                    Optional.ofNullable(newDueDate).orElse(this.dueDate),
                    Optional.ofNullable(newTags).orElse(this.tags)
            );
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
            this.dueIso = task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : "";
            this.tagsCsv = String.join(",", task.getTags());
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
        private final IdGenerator idGenerator = new IdGenerator();

        @Override
        public void reset() {
            store.clear();
            idGenerator.reset();
        }

        @Override
        public int create(Task task) {
            int id = idGenerator.nextId();
            store.put(id, task.copyWithChanges(task.isCompleted(), task.getTitle(), task.getPriority(), task.getDueDate(), task.getTags()));
            return id;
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
        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank.");
            }
            return title.trim();
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5.");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format. Expected ISO yyyy-MM-dd.", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return new TreeSet<>();
            }
            return Arrays.stream(tags)
                    .map(tag -> tag.trim().toLowerCase())
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    static class Filters {
        public Predicate<Task> byCompleted(Boolean completed) {
            return completed == null ? task -> true : task.isCompleted() == completed;
        }

        public Predicate<Task> byTag(String tag) {
            return tag == null ? task -> true : task.getTags().contains(tag.toLowerCase());
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return (minP == null && maxP == null) ?
                    task -> true :
                    task -> (minP == null || task.getPriority() >= minP) && (maxP == null || task.getPriority() <= maxP);
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return (before == null && after == null) ?
                    task -> true :
                    task -> (before == null || task.getDueDate() != null && task.getDueDate().isBefore(before.plusDays(1))) &&
                            (after == null || task.getDueDate() != null && task.getDueDate().isAfter(after.minusDays(1)));
        }
    }

    static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task task) -> task.getDueDate() == null, Boolean.TRUE)
                    .thenComparing(Task::getDueDate)
                    .thenComparing(Task::getPriority).reversed()
                    .thenComparing(Task::getId);
        }
    }

    public static class API {
        private final Repository repository = new InMemoryRepository();
        private final Validator validator = new Validator();
        private final Filters filters = new Filters();
        private final Sorters sorters = new Sorters();

        public void reset() {
            repository.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            title = validator.normalizeTitle(title);
            validator.validatePriority(priority);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            SortedSet<String> normalizedTags = validator.normalizeTags(tags);
            return repository.create(new Task(0, title, false, priority, dueDate, normalizedTags));
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found with ID: " + id));
            String title = Optional.ofNullable(newTitle).map(validator::normalizeTitle).orElse(existingTask.getTitle());
            if (newPriority != null) {
                validator.validatePriority(newPriority);
            }
            LocalDate dueDate = validator.parseDateOrNull(newDueIso);
            SortedSet<String> tags = validator.normalizeTags(newTags);
            repository.update(existingTask.copyWithChanges(existingTask.isCompleted(), title, newPriority, dueDate, tags));
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found with ID: " + id));
            repository.update(existingTask.copyWithChanges(completed, null, null, null, null));
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> combinedFilter = filters.byCompleted(completed)
                    .and(filters.byTag(tag))
                    .and(filters.byPriorityRange(minPriority, maxPriority))
                    .and(filters.byDueBounds(validator.parseDateOrNull(dueBeforeIso), validator.parseDateOrNull(dueAfterIso)));
            Comparator<Task> comparator = sortSpec != null ? parseSortSpec(sortSpec) : sorters.defaultComparator();
            return repository.all().stream()
                    .filter(combinedFilter)
                    .sorted(comparator)
                    .map(TaskView::new)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%s|%s",
                            taskView.id, taskView.title, taskView.priority,
                            taskView.dueIso, taskView.completed ? "done" : "open",
                            taskView.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }

        private Comparator<Task> parseSortSpec(String sortSpec) {
            // Implement parsing logic for sortSpec if needed
            // For now, defaultComparator is used always
            return sorters.defaultComparator();
        }
    }

    public static void main(String[] args) {
        // Do nothing on main entry for runtime entry protocol
    }
}