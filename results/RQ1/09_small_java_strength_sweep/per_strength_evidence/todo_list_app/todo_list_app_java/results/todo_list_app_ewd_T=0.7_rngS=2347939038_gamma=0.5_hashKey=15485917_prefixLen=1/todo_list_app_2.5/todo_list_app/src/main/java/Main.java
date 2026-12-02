import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static class API {
        private final Repository repository = new InMemoryRepository();
        private final IdGenerator idGenerator = new IdGenerator();
        private final Validator validator = new Validator();

        public void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            Task task = validator.validateAndNormalizeTask(null, title, priority, dueIso, tags);
            int id = idGenerator.nextId();
            task.setId(id);
            repository.create(task);
            return id;
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Task not found"));
            Task updatedTask = validator.validateAndNormalizeTask(task, newTitle, newPriority, newDueIso, newTags);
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
            LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);

            Predicate<Task> filterByCompleted = Filters.byCompleted(completed);
            Predicate<Task> filterByTag = Filters.byTag(tag);
            Predicate<Task> filterByPriorityRange = Filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> filterByDueBounds = Filters.byDueBounds(dueBefore, dueAfter);

            Comparator<Task> comparator = sortSpec != null ? Sorters.comparatorFromString(sortSpec) : Sorters.defaultComparator();

            return repository.all().stream()
                    .filter(filterByCompleted)
                    .filter(filterByTag)
                    .filter(filterByPriorityRange)
                    .filter(filterByDueBounds)
                    .sorted(comparator)
                    .map(TaskView::fromTask)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                            taskView.getId(), taskView.getTitle(), taskView.getPriority(),
                            taskView.getDueIso(), taskView.isCompleted(), taskView.getTagsCsv()))
                    .collect(Collectors.joining("\n"));
        }
    }

    public static class Task {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

        public Task() {}

        public void setId(int id) {
            this.id = id;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public void setCompleted(boolean completed) {
            this.completed = completed;
        }

        public void setPriority(int priority) {
            this.priority = priority;
        }

        public void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        public void setTags(Set<String> tags) {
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
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private String dueIso;
        private String tagsCsv;

        private TaskView() {}

        public static TaskView fromTask(Task task) {
            TaskView view = new TaskView();
            view.id = task.getId();
            view.title = task.getTitle();
            view.completed = task.isCompleted();
            view.priority = task.getPriority();
            view.dueIso = task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : "";
            view.tagsCsv = String.join(",", task.getTags());
            return view;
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

        public String getDueIso() {
            return dueIso;
        }

        public String getTagsCsv() {
            return tagsCsv;
        }
    }

    public interface Repository {
        void reset();
        void create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
        void delete(int id);
        List<Task> all();
    }

    public static class InMemoryRepository implements Repository {
        private Map<Integer, Task> store = new HashMap<>();

        @Override
        public void reset() {
            store.clear();
        }

        @Override
        public void create(Task t) {
            store.put(t.getId(), t);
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

    public static class IdGenerator {
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    public static class Validator {
        private static final int MIN_PRIORITY = 1;
        private static final int MAX_PRIORITY = 5;
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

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
                throw new IllegalArgumentException("Date must be in ISO format (yyyy-MM-dd)");
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return Collections.emptySortedSet();
            }
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }

        public Task validateAndNormalizeTask(Task existingTask, String title, Integer priority, String dueIso, String... tags) {
            Task task = existingTask != null ? existingTask : new Task();
            if (title != null) {
                task.setTitle(normalizeTitle(title));
            }
            if (priority != null) {
                validatePriority(priority);
                task.setPriority(priority);
            }
            if (dueIso != null) {
                task.setDueDate(parseDateOrNull(dueIso));
            }
            if (tags != null) {
                task.setTags(normalizeTags(tags));
            }
            return task;
        }
    }

    public static class Filters {
        public static Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return task -> true;
            }
            return task -> flag == task.isCompleted();
        }

        public static Predicate<Task> byTag(String tag) {
            if (tag == null || tag.isEmpty()) {
                return task -> true;
            }
            String lowerCaseTag = tag.toLowerCase().trim();
            return task -> task.getTags().contains(lowerCaseTag);
        }

        public static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return task -> true;
            }
            if (minP == null) {
                return task -> task.getPriority() <= maxP;
            }
            if (maxP == null) {
                return task -> task.getPriority() >= minP;
            }
            return task -> task.getPriority() >= minP && task.getPriority() <= maxP;
        }

        public static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return task -> true;
            }
            Predicate<Task> beforePredicate = before != null ? task -> {
                LocalDate taskDue = task.getDueDate();
                return taskDue != null && !taskDue.isAfter(before);
            } : task -> true;
            Predicate<Task> afterPredicate = after != null ? task -> {
                LocalDate taskDue = task.getDueDate();
                return taskDue != null && !taskDue.isBefore(after);
            } : task -> true;
            return beforePredicate.and(afterPredicate);
        }
    }

    public static class Sorters {
        private static final Comparator<Task> DUE_DATE_COMPARATOR = Comparator.comparing((Task task) -> task.getDueDate(), Comparator.nullsLast(Comparator.naturalOrder()));
        private static final Comparator<Task> PRIORITY_COMPARATOR = Comparator.comparingInt(Task::getPriority).reversed();
        private static final Comparator<Task> ID_COMPARATOR = Comparator.comparingInt(Task::getId);

        public static Comparator<Task> defaultComparator() {
            return DUE_DATE_COMPARATOR.thenComparing(PRIORITY_COMPARATOR).thenComparing(ID_COMPARATOR);
        }

        public static Comparator<Task> comparatorFromString(String sortSpec) {
            // This is a simplified implementation. In a real-world scenario, you would need a more robust parsing mechanism.
            switch (sortSpec) {
                case "dueDate":
                    return DUE_DATE_COMPARATOR;
                case "priority":
                    return PRIORITY_COMPARATOR;
                case "id":
                    return ID_COMPARATOR;
                default:
                    return defaultComparator();
            }
        }
    }

    public static void main(String[] args) {
        // Thin entry point that does nothing but return
    }
}