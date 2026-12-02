import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.Comparator;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static class API {
        private final InMemoryRepository repository = new InMemoryRepository();
        private final Validator validator = new Validator();
        private final Filters filters = new Filters();
        private final Sorters sorters = new Sorters();
        private final IdGenerator idGenerator = new IdGenerator();

        public void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            title = validator.normalizeTitle(title);
            validator.validatePriority(priority);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            Set<String> normalizedTags = validator.normalizeTags(tags);
            int id = idGenerator.nextId();
            Task task = new Task(id, title, false, priority, dueDate, normalizedTags);
            repository.create(task);
            return task.getId();
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task not found");
            }
            Task existingTask = optionalTask.get();

            String title = newTitle != null ? validator.normalizeTitle(newTitle) : existingTask.getTitle();
            int priority = newPriority != null ? validator.validateAndNormalizePriority(newPriority) : existingTask.getPriority();
            LocalDate dueDate = newDueIso != null ? validator.parseDateOrNull(newDueIso) : existingTask.getDueDate();
            Set<String> tags = newTags != null ? validator.normalizeTags(newTags) : existingTask.getTags();

            Task updatedTask = new Task(id, title, existingTask.isCompleted(), priority, dueDate, tags);
            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task not found");
            }
            Task existingTask = optionalTask.get();
            Task completedTask = new Task(existingTask.getId(), existingTask.getTitle(), completed, existingTask.getPriority(),
                                         existingTask.getDueDate(), existingTask.getTags());
            repository.update(completedTask);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag,
                                     String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> byCompleted = completed != null ? filters.byCompleted(completed) : task -> true;
            Predicate<Task> byMinPriority = minPriority != null ? filters.byPriorityRange(minPriority, null) : task -> true;
            Predicate<Task> byMaxPriority = maxPriority != null ? filters.byPriorityRange(null, maxPriority) : task -> true;
            Predicate<Task> byTag = tag != null ? filters.byTag(tag) : task -> true;
            Predicate<Task> byDueBounds = dueBeforeIso != null || dueAfterIso != null ?
                                           filters.byDueBounds(
                                               validator.parseDateOrNull(dueBeforeIso),
                                               validator.parseDateOrNull(dueAfterIso)) : task -> true;

            Comparator<Task> comparator = sortSpec != null ?
                                          Comparator.comparing(sortSpec) :
                                          sorters.defaultComparator();
            
            return repository.all().stream()
                             .filter(byCompleted)
                             .filter(byTag)
                             .filter(byMinPriority)
                             .filter(byMaxPriority)
                             .filter(byDueBounds)
                             .sorted(comparator)
                             .map(task -> new TaskView(task.getId(), 
                                                         task.getTitle(), 
                                                         task.isCompleted(), 
                                                         task.getPriority(),
                                                         task.getDueDate() != null ?
                                                           task.getDueDate().format(Validator.DATE_FORMATTER) :
                                                           null,
                                                         task.getTags() != null ?
                                                           String.join(",", task.getTags()):
                                                           ""
                                                      ))
                             .collect(Collectors.toList());   
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                        .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                                                      taskView.id,
                                                      taskView.title,
                                                      taskView.priority,
                                                      taskView.dueIso,
                                                      taskView.completed,
                                                      taskView.tagsCsv))
                        .collect(Collectors.joining("\n"));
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
        private final Map<Integer, Task> store = new HashMap<>();
        private int lastId = 0;

        @Override
        public void reset() {
            store.clear();
            lastId = 0;
        }

        @Override
        public int create(Task task) {
            store.put(task.getId(), task);
            lastId = task.getId();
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

    public static class IdGenerator {
        private int next = 0;

        public void reset() {
            next = 0;
        }

        public int nextId() {
            return ++next;
        }
    }

    public static class Validator {
        public static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title.strip();
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5 inclusive");
            }
        }

        public int validateAndNormalizePriority(int priority) {
            validatePriority(priority);
            return priority;
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso.strip(), DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Due date must be in the format yyyy-MM-dd", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return new TreeSet<>();
            }
            return Arrays.stream(tags)
                         .map(tag -> tag.strip().toLowerCase(Locale.ROOT))
                         .filter(tag -> !tag.isEmpty())
                         .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    public static class Filters {
        public Predicate<Task> byCompleted(boolean flag) {
            return task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return task -> true;
            }
            String normTag = tag.strip().toLowerCase(Locale.ROOT);
            return task -> task.getTags() != null && task.getTags().contains(normTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return task -> {
                int priority = task.getPriority();
                return (minP == null || priority >= minP) && (maxP == null || priority <= maxP);
            };
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                LocalDate dueDate = task.getDueDate();
                return (before == null || (dueDate != null && !before.isBefore(dueDate))) &&
                       (after == null || (dueDate != null && !after.isAfter(dueDate)));
            };
        }
    }

    public static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.<Task, LocalDate>comparing(task -> Optional.ofNullable(task.getDueDate()))
                           .thenComparingInt(task -> -task.getPriority())
                           .thenComparingInt(Task::getId);
        }
    }

    public static void main(String[] args) {
    }
}