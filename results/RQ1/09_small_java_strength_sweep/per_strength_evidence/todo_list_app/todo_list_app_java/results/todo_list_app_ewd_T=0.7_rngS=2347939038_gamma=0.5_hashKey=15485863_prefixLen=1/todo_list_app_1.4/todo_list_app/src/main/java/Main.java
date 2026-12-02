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
            Task task = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Task not found"));
            Task updatedTask = validator.validateAndNormalizeTask(newTitle != null ? newTitle : task.getTitle(),
                                                                newPriority != null ? newPriority : task.getPriority(),
                                                                newDueIso != null ? newDueIso : task.getDueDate() != null ? task.getDueDate().toString() : null,
                                                                newTags.length > 0 ? newTags : task.getTags().toArray(new String[0]));
            updatedTask.setId(id);
            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Task not found"));
            task.setCompleted(completed);
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> completedPredicate = completed != null ? filters.byCompleted(completed) : task -> true;
            Predicate<Task> tagPredicate = tag != null ? filters.byTag(tag) : task -> true;
            Predicate<Task> priorityPredicate = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> duePredicate = filters.byDueBounds(validator.parseDateOrNull(dueBeforeIso), validator.parseDateOrNull(dueAfterIso));

            Comparator<Task> comparator = sortSpec != null ? Comparator.comparing(Task::getId)
                                                            : sorters.defaultComparator();

            return repository.all().stream()
                             .filter(completedPredicate)
                             .filter(tagPredicate)
                             .filter(priorityPredicate)
                             .filter(duePredicate)
                             .sorted(comparator)
                             .map(this::convertToTaskView)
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

        private TaskView convertToTaskView(Task task) {
            TaskView taskView = new TaskView();
            taskView.id = task.getId();
            taskView.title = task.getTitle();
            taskView.completed = task.isCompleted();
            taskView.priority = task.getPriority();
            taskView.dueIso = task.getDueDate() != null ? task.getDueDate().toString() : null;
            taskView.tagsCsv = String.join(",", task.getTags());
            return taskView;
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
        public int id;
        public String title;
        public boolean completed;
        public int priority;
        public String dueIso;
        public String tagsCsv;
    }

    interface Repository {
        void reset();
        int create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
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
        private static final int MIN_PRIORITY = 1;
        private static final int MAX_PRIORITY = 5;
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        public Task validateAndNormalizeTask(String title, int priority, String dueIso, String... tags) {
            Task task = new Task();
            task.setTitle(normalizeTitle(title));
            validatePriority(priority);
            task.setPriority(priority);
            task.setDueDate(parseDateOrNull(dueIso));
            task.setTags(normalizeTags(tags));
            return task;
        }

        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title.trim();
        }

        public void validatePriority(int priority) {
            if (priority < MIN_PRIORITY || priority > MAX_PRIORITY) {
                throw new IllegalArgumentException("Priority must be between " + MIN_PRIORITY + " and " + MAX_PRIORITY);
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format: " + dueIso, e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return Collections.emptySortedSet();
            }
            return Arrays.stream(tags)
                         .map(tag -> tag.trim().toLowerCase(Locale.ROOT))
                         .filter(tag -> !tag.isEmpty())
                         .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    static final class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return task -> flag.equals(task.isCompleted());
        }

        public Predicate<Task> byTag(String tag) {
            String normalizedTag = tag.trim().toLowerCase(Locale.ROOT);
            return task -> task.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            int minPriority = minP != null ? minP : Integer.MIN_VALUE;
            int maxPriority = maxP != null ? maxP : Integer.MAX_VALUE;
            return task -> task.getPriority() >= minPriority && task.getPriority() <= maxPriority;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            Predicate<Task> beforePredicate = before != null ? task -> task.getDueDate() != null && task.getDueDate().isBefore(before.plusDays(1)) : task -> true;
            Predicate<Task> afterPredicate = after != null ? task -> task.getDueDate() != null && task.getDueDate().isAfter(after.minusDays(1)) : task -> true;
            return beforePredicate.and(afterPredicate);
        }
    }

    static final class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.<Task, LocalDate>comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                           .thenComparingInt(task -> -task.getPriority())
                           .thenComparingInt(Task::getId);
        }
    }
}