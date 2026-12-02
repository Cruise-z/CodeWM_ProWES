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
            Predicate<Task> filter = filters.buildPredicate(completed, tag, minPriority, maxPriority, dueBeforeIso, dueAfterIso);
            Comparator<Task> comparator = sortSpec != null ? getComparatorFromSortSpec(sortSpec) : sorters.defaultComparator();
            List<Task> filteredTasks = repository.all().stream()
                                               .filter(filter)
                                               .sorted(comparator)
                                               .collect(Collectors.toList());
            return filteredTasks.stream()
                                .map(this::convertToTaskView)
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

        private Comparator<Task> getComparatorFromSortSpec(String sortSpec) {
            throw new UnsupportedOperationException("Custom sortSpec parsing is not implemented.");
        }
    }

    public static final class Task {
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

    public static final class TaskView {
        public int id;
        public String title;
        public boolean completed;
        public int priority;
        public String dueIso;
        public String tagsCsv;
    }

    public interface Repository {
        void reset();
        int create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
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
        private static final int MIN_PRIORITY = 1;
        private static final int MAX_PRIORITY = 5;
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        public Task validateAndNormalizeTask(String title, int priority, String dueIso, String... tags) {
            String normalizedTitle = normalizeTitle(title);
            validatePriority(priority);
            LocalDate dueDate = parseDateOrNull(dueIso);
            Set<String> normalizedTags = normalizeTags(tags);

            Task task = new Task();
            task.setTitle(normalizedTitle);
            task.setPriority(priority);
            task.setDueDate(dueDate);
            task.setTags(normalizedTags);
            return task;
        }

        private String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title.trim();
        }

        private void validatePriority(int priority) {
            if (priority < MIN_PRIORITY || priority > MAX_PRIORITY) {
                throw new IllegalArgumentException("Priority must be between " + MIN_PRIORITY + " and " + MAX_PRIORITY);
            }
        }

        private LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso.trim(), DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format: " + dueIso, e);
            }
        }

        private Set<String> normalizeTags(String... tags) {
            if (tags == null) {
                return Collections.emptySet();
            }
            return Arrays.stream(tags)
                         .map(String::trim)
                         .map(String::toLowerCase)
                         .filter(tag -> !tag.isEmpty())
                         .collect(Collectors.toCollection(TreeSet::new)); // TreeSet for sorted order
        }
    }

    public static final class Filters {
        public Predicate<Task> buildPredicate(Boolean completed, String tag, Integer minPriority, Integer maxPriority, String dueBeforeIso, String dueAfterIso) {
            Predicate<Task> filter = task -> true;
            if (completed != null) {
                filter = filter.and(byCompleted(completed));
            }
            if (tag != null) {
                filter = filter.and(byTag(tag));
            }
            if (minPriority != null || maxPriority != null) {
                filter = filter.and(byPriorityRange(minPriority, maxPriority));
            }
            if (dueBeforeIso != null || dueAfterIso != null) {
                filter = filter.and(byDueBounds(dueBeforeIso, dueAfterIso));
            }
            return filter;
        }

        public Predicate<Task> byCompleted(Boolean flag) {
            return task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            String normalizedTag = tag.trim().toLowerCase();
            return task -> task.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            int minPriority = minP != null ? minP : Integer.MIN_VALUE;
            int maxPriority = maxP != null ? maxP : Integer.MAX_VALUE;
            return task -> task.getPriority() >= minPriority && task.getPriority() <= maxPriority;
        }

        public Predicate<Task> byDueBounds(String before, String after) {
            LocalDate dueBefore = before != null ? LocalDate.parse(before) : null;
            LocalDate dueAfter = after != null ? LocalDate.parse(after) : null;
            return task -> {
                LocalDate dueDate = task.getDueDate();
                if (dueDate == null) {
                    return true; // Null dates are considered to be within bounds
                }
                if (dueBefore != null && dueDate.isAfter(dueBefore)) {
                    return false;
                }
                if (dueAfter != null && dueDate.isBefore(dueAfter)) {
                    return false;
                }
                return true;
            };
        }
    }

    public static final class Sorters {
        private static final Comparator<Task> DEFAULT_COMPARATOR = Comparator.comparing((Task task) -> task.getDueDate() == null)
                                                                            .thenComparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                                                                            .thenComparingInt(task -> -task.getPriority())
                                                                            .thenComparingInt(Task::getId);

        public Comparator<Task> defaultComparator() {
            return DEFAULT_COMPARATOR;
        }
    }
}