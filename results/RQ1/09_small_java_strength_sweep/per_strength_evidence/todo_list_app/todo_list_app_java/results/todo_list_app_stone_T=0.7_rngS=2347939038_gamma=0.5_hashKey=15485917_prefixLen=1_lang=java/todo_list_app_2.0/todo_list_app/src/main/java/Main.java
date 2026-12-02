import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // No-op, runtime entry point does nothing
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
            Task task = validator.createTask(title, priority, dueIso, tags);
            return repository.create(task);
        }

        public static void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = repository.findById(id)
                                  .orElseThrow(() -> new IllegalArgumentException("Task not found"));
            Task updatedTask = validator.updateTask(task, newTitle, newPriority, newDueIso, newTags);
            repository.update(updatedTask);
        }

        public static void delete(int id) {
            repository.delete(id);
        }

        public static void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id)
                                  .orElseThrow(() -> new IllegalArgumentException("Task not found"));
            task.setCompleted(completed);
            repository.update(task);
        }

        public static List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag,
                                         String dueBeforeIso, String dueAfterIso, String sortSpec) {
            LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);

            Predicate<Task> filter = filters.buildPredicate(completed, tag, minPriority, maxPriority, dueBefore, dueAfter);
            Comparator<Task> sorter = sortSpec != null ? Comparator.comparing(Task::getId) : sorters.defaultComparator();

            return repository.all().stream()
                             .filter(filter)
                             .sorted(sorter)
                             .map(TaskView::fromTask)
                             .collect(Collectors.toList());
        }

        public static String summarize(List<TaskView> tasks) {
            return tasks.stream()
                        .map(taskView -> String.format("%d|%s|%d|%s|%s|%s",
                                taskView.id, taskView.title, taskView.priority, taskView.dueIso,
                                taskView.completed ? "done" : "", taskView.tagsCsv))
                        .collect(Collectors.joining("\n"));
        }
    }

    private static class Task {
        private final int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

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
    }

    private static class TaskView {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final String dueIso;
        private final String tagsCsv;

        private TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }

        public static TaskView fromTask(Task task) {
            String dueIso = task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : "";
            String tagsCsv = String.join(",", task.getTags());
            return new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(), dueIso, tagsCsv);
        }
    }

    private static interface Repository {
        void reset();
        int create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
        void delete(int id);
        List<Task> all();
    }

    private static class InMemoryRepository implements Repository {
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

    private static class IdGenerator {
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    private static class Validator {
        private final DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE;

        public Task createTask(String title, int priority, String dueIso, String... tags) {
            String normalizedTitle = normalizeTitle(title);
            validatePriority(priority);
            LocalDate dueDate = parseDateOrNull(dueIso);
            SortedSet<String> normalizedTags = normalizeTags(tags);
            return new Task(idGenerator.nextId(), normalizedTitle, false, priority, dueDate, normalizedTags);
        }

        public Task updateTask(Task task, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            String title = newTitle != null ? normalizeTitle(newTitle) : task.getTitle();
            int priority = newPriority != null ? newPriority : task.getPriority();
            LocalDate dueDate = newDueIso != null ? parseDateOrNull(newDueIso) : task.getDueDate();
            SortedSet<String> tags = newTags != null ? normalizeTags(newTags) : task.getTags();

            if (newTitle != null) {
                task.setTitle(title);
            }
            if (newPriority != null) {
                validatePriority(priority);
                task.setPriority(priority);
            }
            if (newDueIso != null) {
                task.setDueDate(dueDate);
            }
            if (newTags != null) {
                task.setTags(tags);
            }
            return task;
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
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso.trim(), formatter);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format, expected ISO yyyy-MM-dd");
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                         .map(String::trim)
                         .map(String::toLowerCase)
                         .filter(s -> !s.isEmpty())
                         .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    private static class Filters {
        public Predicate<Task> buildPredicate(Boolean completed, String tag, Integer minPriority, Integer maxPriority,
                                              LocalDate dueBefore, LocalDate dueAfter) {
            Predicate<Task> filter = t -> true;
            if (completed != null) {
                filter = filter.and(byCompleted(completed));
            }
            if (tag != null && !tag.trim().isEmpty()) {
                filter = filter.and(byTag(tag));
            }
            if (minPriority != null || maxPriority != null) {
                filter = filter.and(byPriorityRange(minPriority, maxPriority));
            }
            if (dueBefore != null || dueAfter != null) {
                filter = filter.and(byDueBounds(dueBefore, dueAfter));
            }
            return filter;
        }

        public Predicate<Task> byCompleted(Boolean flag) {
            return t -> t.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            return t -> t.getTags().contains(tag.toLowerCase().trim());
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            int minPriority = minP != null ? minP : Integer.MIN_VALUE;
            int maxPriority = maxP != null ? maxP : Integer.MAX_VALUE;
            return t -> t.getPriority() >= minPriority && t.getPriority() <= maxPriority;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return t -> {
                LocalDate taskDueDate = t.getDueDate();
                boolean beforeCondition = before == null || (taskDueDate != null && !taskDueDate.isAfter(before));
                boolean afterCondition = after == null || (taskDueDate != null && !taskDueDate.isBefore(after));
                return beforeCondition && afterCondition;
            };
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task t) -> t.getDueDate() == null ? LocalDate.MAX : t.getDueDate())
                             .thenComparing(Comparator.comparingInt(Task::getPriority).reversed())
                             .thenComparingInt(Task::getId);
        }
    }
}