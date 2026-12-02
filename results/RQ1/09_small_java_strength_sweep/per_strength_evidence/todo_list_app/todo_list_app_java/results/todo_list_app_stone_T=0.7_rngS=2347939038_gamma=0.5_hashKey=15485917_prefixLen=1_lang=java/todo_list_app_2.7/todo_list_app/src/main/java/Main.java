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

        public static void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public static int create(String title, int priority, String dueIso, String... tags) {
            Task task = validator.validateAndNormalizeTask(null, title, priority, dueIso, tags);
            return repository.create(task);
        }

        public static void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = repository.findById(id)
                                  .orElseThrow(() -> new IllegalArgumentException("Task not found"));
            Task updatedTask = validator.validateAndNormalizeTask(task, newTitle, newPriority, newDueIso, newTags);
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

            Predicate<Task> filter = Filters.byCompleted(completed)
                                            .and(Filters.byTag(tag))
                                            .and(Filters.byPriorityRange(minPriority, maxPriority))
                                            .and(Filters.byDueBounds(dueBefore, dueAfter));

            Comparator<Task> sorter = Sorters.defaultComparator();

            return repository.all().stream()
                             .filter(filter)
                             .sorted(sorter)
                             .map(TaskView::fromTask)
                             .collect(Collectors.toList());
        }

        public static String summarize(List<TaskView> tasks) {
            return tasks.stream()
                        .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                                 taskView.id, taskView.title, taskView.priority, 
                                 Optional.ofNullable(taskView.dueIso).orElse(""), 
                                 taskView.completed, taskView.tagsCsv))
                        .collect(Collectors.joining("\n"));
        }
    }

    private static class Task {
        private final int id;
        private String title;
        private boolean completed;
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
            String dueIso = task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : null;
            String tagsCsv = String.join(",", task.getTags());
            return new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(), dueIso, tagsCsv);
        }
    }

    private interface Repository {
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
        private static final int MIN_PRIORITY = 1;
        private static final int MAX_PRIORITY = 5;

        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title.strip();
        }

        public void validatePriority(int priority) {
            if (priority < MIN_PRIORITY || priority > MAX_PRIORITY) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.isBlank()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Date must be in ISO format yyyy-MM-dd", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                         .map(String::strip)
                         .map(String::toLowerCase)
                         .filter(s -> !s.isEmpty())
                         .collect(Collectors.toCollection(TreeSet::new));
        }

        public Task validateAndNormalizeTask(Task existingTask, String title, Integer newPriority, String newDueIso, String... newTags) {
            String normTitle = title != null ? normalizeTitle(title) : existingTask.getTitle();
            int normPriority = newPriority != null ? newPriority : existingTask.getPriority();
            LocalDate newDueDate = parseDateOrNull(newDueIso);
            LocalDate normDueDate = newDueDate != null ? newDueDate : existingTask.getDueDate();
            SortedSet<String> normTags = newTags != null && newTags.length > 0 ? normalizeTags(newTags) : existingTask.getTags();

            validatePriority(normPriority);

            if (existingTask == null) {
                return new Task(idGenerator.nextId(), normTitle, false, normPriority, normDueDate, normTags);
            } else {
                existingTask.setTitle(normTitle);
                existingTask.setPriority(normPriority);
                existingTask.setDueDate(normDueDate);
                existingTask.setTags(normTags);
                return existingTask;
            }
        }
    }

    private static class Filters {
        public static Predicate<Task> byCompleted(Boolean flag) {
            return flag != null ? task -> flag == task.isCompleted() : task -> true;
        }

        public static Predicate<Task> byTag(String tag) {
            if (tag == null || tag.isBlank()) {
                return task -> true;
            }
            String normTag = tag.strip().toLowerCase();
            return task -> task.getTags().contains(normTag);
        }

        public static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return task -> {
                int priority = task.getPriority();
                boolean withinMin = minP == null || priority >= minP;
                boolean withinMax = maxP == null || priority <= maxP;
                return withinMin && withinMax;
            };
        }

        public static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                LocalDate taskDue = task.getDueDate();
                boolean onOrBefore = before == null || (taskDue != null && !taskDue.isAfter(before));
                boolean onOrAfter = after == null || (taskDue != null && !taskDue.isBefore(after));
                return onOrBefore && onOrAfter;
            };
        }
    }

    private static class Sorters {
        public static Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task task) -> Optional.ofNullable(task.getDueDate()).orElse(LocalDate.MAX))
                           .thenComparingInt(task -> -task.getPriority())
                           .thenComparingInt(Task::getId);
        }
    }
}