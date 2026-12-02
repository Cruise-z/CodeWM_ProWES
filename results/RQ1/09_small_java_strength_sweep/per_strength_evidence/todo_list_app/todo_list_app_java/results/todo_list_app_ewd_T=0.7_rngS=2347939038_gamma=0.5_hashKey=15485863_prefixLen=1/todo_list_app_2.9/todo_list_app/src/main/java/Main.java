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
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isPresent()) {
                Task task = optionalTask.get();
                Task updatedTask = validator.validateAndNormalizeTask(newTitle, newPriority != null ? newPriority : task.getPriority(),
                                                                  newDueIso, newTags.length > 0 ? newTags : task.getTagsAsArray());
                updatedTask.setId(id); // Ensure ID immutability
                repository.update(updatedTask);
            } else {
                throw new IllegalArgumentException("Task not found");
            }
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isPresent()) {
                Task task = optionalTask.get();
                task.setCompleted(completed);
                repository.update(task);
            } else {
                throw new IllegalArgumentException("Task not found");
            }
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Task> tasks = repository.all();
            Predicate<Task> combinedPredicate = filters.combinePredicates(
                filters.byCompleted(completed),
                filters.byTag(tag),
                filters.byPriorityRange(minPriority, maxPriority),
                filters.byDueBounds(validator.parseDateOrNull(dueBeforeIso), validator.parseDateOrNull(dueAfterIso))
            );
            List<Task> filteredTasks = tasks.stream()
                .filter(combinedPredicate)
                .sorted(sortSpec != null ? getComparatorFromSortSpec(sortSpec) : sorters.defaultComparator())
                .collect(Collectors.toList());
            return filteredTasks.stream()
                .map(task -> new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(),
                                         task.getDueDate() != null ? task.getDueDate().toString() : null,
                                         String.join(",", task.getTags())))
                .collect(Collectors.toList());
        }

        private Comparator<Task> getComparatorFromSortSpec(String sortSpec) {
            // Implement custom comparator logic based on sortSpec if needed
            // For now, we only support the default sort order
            return sorters.defaultComparator();
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                                               taskView.id, taskView.title, taskView.priority,
                                               taskView.dueIso != null ? taskView.dueIso : "", taskView.completed,
                                               taskView.tagsCsv))
                .collect(Collectors.joining("\n"));
        }
    }

    public static final class Task {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

        public Task() {}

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
            return Collections.unmodifiableSet(tags);
        }

        public void setTags(Set<String> tags) {
            this.tags = tags;
        }

        public String[] getTagsAsArray() {
            return getTags().toArray(new String[0]);
        }

        @Override
        public String toString() {
            return "Task{" +
                    "id=" + id +
                    ", title='" + title + '\'' +
                    ", completed=" + completed +
                    ", priority=" + priority +
                    ", dueDate=" + dueDate +
                    ", tags=" + tags +
                    '}';
        }
    }

    public static final class TaskView {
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

        @Override
        public String toString() {
            return "TaskView{" +
                    "id=" + id +
                    ", title='" + title + '\'' +
                    ", completed=" + completed +
                    ", priority=" + priority +
                    ", dueIso='" + dueIso + '\'' +
                    ", tagsCsv='" + tagsCsv + '\'' +
                    '}';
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

    public static final class InMemoryRepository implements Repository {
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

    public static final class IdGenerator {
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    public static final class Validator {
        private static final DateTimeFormatter ISO_DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        private static final int MIN_PRIORITY = 1;
        private static final int MAX_PRIORITY = 5;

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
            try {
                return dueIso == null ? null : LocalDate.parse(dueIso, ISO_DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) {
                if (tag != null && !tag.trim().isEmpty()) {
                    normalizedTags.add(tag.trim().toLowerCase(Locale.US));
                }
            }
            return normalizedTags;
        }

        public Task validateAndNormalizeTask(String title, int priority, String dueIso, String... tags) {
            Task task = new Task();
            task.setTitle(normalizeTitle(title));
            validatePriority(priority);
            task.setPriority(priority);
            task.setDueDate(parseDateOrNull(dueIso));
            task.setTags(normalizeTags(tags));
            return task;
        }
    }

    public static final class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return task -> true; // No filter
            }
            return task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return task -> true; // No filter
            }
            String normalizedTag = tag.trim().toLowerCase(Locale.US);
            return task -> task.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            int minPriority = minP != null ? minP : Integer.MIN_VALUE;
            int maxPriority = maxP != null ? maxP : Integer.MAX_VALUE;
            return task -> task.getPriority() >= minPriority && task.getPriority() <= maxPriority;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                LocalDate dueDate = task.getDueDate();
                if (dueDate == null) {
                    return true; // Null dueDate matches all bounds
                }
                return (before == null || dueDate.isBefore(before.plusDays(1))) && (after == null || dueDate.isAfter(after.minusDays(1)));
            };
        }

        public Predicate<Task> combinePredicates(Predicate<Task>... predicates) {
            Predicate<Task> combinedPredicate = task -> true; // Identity predicate
            for (Predicate<Task> predicate : predicates) {
                if (predicate != null) {
                    combinedPredicate = combinedPredicate.and(predicate);
                }
            }
            return combinedPredicate;
        }
    }

    public static final class Sorters {
        private static final Comparator<Task> TASK_COMPARATOR = Comparator
                .comparing((Task t) -> t.getDueDate() != null, Comparator.reverseOrder())
                .thenComparing(Task::getDueDate)
                .thenComparingInt(task -> -task.getPriority())
                .thenComparingInt(Task::getId);

        public Comparator<Task> defaultComparator() {
            return TASK_COMPARATOR;
        }
    }
}