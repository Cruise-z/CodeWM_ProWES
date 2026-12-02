import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
    }

    public static class API {
        private final Repository repository;
        private final IdGenerator idGenerator;
        private final Validator validator;
        private final Filters filters;
        private final Sorters sorters;

        public API() {
            this.repository = new InMemoryRepository();
            this.idGenerator = new IdGenerator();
            this.validator = new Validator();
            this.filters = new Filters();
            this.sorters = new Sorters();
        }

        public void reset() {
            this.repository.reset();
            this.idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            Task task = new Task(
                    idGenerator.nextId(),
                    validator.normalizeTitle(title),
                    false,
                    validator.validatePriority(priority),
                    validator.parseDateOrNull(dueIso),
                    validator.normalizeTags(tags)
            );
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = findByIdOrThrow(id);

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

        public void delete(int id) {
            Task task = findByIdOrThrow(id);
            repository.delete(task.getId());
        }

        public void setCompleted(int id, boolean completed) {
            Task task = findByIdOrThrow(id);

            Task updatedTask = new Task(
                    task.getId(),
                    task.getTitle(),
                    completed,
                    task.getPriority(),
                    task.getDueDate(),
                    task.getTags()
            );

            repository.update(updatedTask);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            LocalDate dueBefore = dueBeforeIso != null ? validator.parseDateOrNull(dueBeforeIso) : null;
            LocalDate dueAfter = dueAfterIso != null ? validator.parseDateOrNull(dueAfterIso) : null;

            Predicate<Task> byCompleted = filters.byCompleted(completed);
            Predicate<Task> byTag = filters.byTag(tag != null ? validator.normalizeTags(tag)[0] : null);
            Predicate<Task> byPriority = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> byDue = filters.byDueBounds(dueBefore, dueAfter);

            Comparator<Task> sortComparator = sortSpec == null ? sorters.defaultComparator() : Comparator.comparing(Task::getId); // Simplified sort for example, use actual sort here

            return repository.all().stream()
                    .filter(byCompleted)
                    .filter(byTag)
                    .filter(byPriority)
                    .filter(byDue)
                    .sorted(sortComparator)
                    .map(this::convertToTaskView)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(t -> String.format("%s|%s|%s|%s|%s|%s",
                            t.id,
                            t.title,
                            t.priority,
                            t.dueIso,
                            t.completed,
                            t.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }

        private Task findByIdOrThrow(int id) {
            return repository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Task not found: id=" + id));
        }

        private TaskView convertToTaskView(Task task) {
            return new TaskView(
                    task.getId(),
                    task.getTitle(),
                    task.isCompleted(),
                    task.getPriority(),
                    DateTimeFormatter.ISO_LOCAL_DATE.format(task.getDueDate()),
                    String.join(",", task.getTags())
            );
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
            this.tags = new HashSet<>(tags);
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
            return new HashSet<>(tags);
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
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }
    }

    public interface Repository {
        void reset();
        int create(Task task);
        Optional<Task> findById(int id);
        void update(Task task);
        void delete(int id);
        List<Task> all();
    }

    public static class InMemoryRepository implements Repository {
        private final Map<Integer, Task> store = new java.util.concurrent.ConcurrentHashMap<>();
        private int nextId = 0;

        @Override
        public void reset() {
            store.clear();
        }

        @Override
        public int create(Task task) {
            int id = nextId++;
            task = new Task(id, task.getTitle(), task.isCompleted(), task.getPriority(), task.getDueDate(), task.getTags());
            store.put(task.getId(), task);
            return task.getId();
        }

        @Override
        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public void update(Task task) {
            if (!store.containsKey(task.getId())) {
                throw new RuntimeException("Task not found: id=" + task.getId());
            }
            store.put(task.getId(), task);
        }

        @Override
        public void delete(int id) {
            if (store.remove(id) == null) {
                throw new RuntimeException("Task not found: id=" + id);
            }
        }

        @Override
        public List<Task> all() {
            return new ArrayList<>(store.values());
        }
    }

    public static class IdGenerator {
        private int next = 1;

        public void reset() {
            this.next = 1;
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

        public int validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be in [1, 5]");
            }
            return priority;
        }

        public LocalDate parseDateOrNull(String dateStr) {
            if (dateStr == null || dateStr.isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dateStr, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Date must be in ISO format: YYYY-MM-DD");
            }
        }

        public Set<String> normalizeTags(String... tags) {
            NavigableSet<String> result = new ConcurrentSkipListSet<>();
            for (String tag : tags) {
                if (tag != null && !tag.trim().isEmpty()) {
                    result.add(tag.toLowerCase().strip());
                }
            }
            return result;
        }
    }

    public static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return task -> true;
            }
            return task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null) {
                return task -> true;
            }
            return task -> task.getTags().contains(tag.toLowerCase());
        }

        public Predicate<Task> byPriorityRange(Integer minPriority, Integer maxPriority) {
            if (minPriority == null && maxPriority == null) {
                return task -> true;
            }
            int effectiveMin = minPriority != null ? minPriority : Integer.MIN_VALUE;
            int effectiveMax = maxPriority != null ? maxPriority : Integer.MAX_VALUE;
            return task -> task.getPriority() >= effectiveMin && task.getPriority() <= effectiveMax;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return task -> true;
            }
            return task -> {
                LocalDate due = task.getDueDate();
                if (due == null) {
                    return true; // Nulls considered as "always" included in a bound unless explicitly filtered
                }
                boolean satisfiesAfter = after == null || due.isEqual(after) || due.isAfter(after);
                boolean satisfiesBefore = before == null || due.isEqual(before) || due.isBefore(before);
                return satisfiesAfter && satisfiesBefore;
            };
        }
    }

    public static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.<Task, LocalDate>comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing(Task::getPriority, Comparator.reverseOrder())
                    .thenComparing(Task::getId);
        }
    }
}