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

    public static class API {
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
            validator.validatePriority(priority);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            Set<String> normalizedTags = validator.normalizeTags(tags);
            Task task = new Task(idGenerator.nextId(), validator.normalizeTitle(title), false, priority, dueDate, normalizedTags);
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> taskOptional = repository.findById(id);
            if (taskOptional.isPresent()) {
                Task task = taskOptional.get();
                String title = newTitle != null ? validator.normalizeTitle(newTitle) : task.getTitle();
                int priority = newPriority != null ? newPriority : task.getPriority();
                LocalDate dueDate = newDueIso != null ? validator.parseDateOrNull(newDueIso) : task.getDueDate();
                Set<String> tags = newTags.length > 0 ? validator.normalizeTags(newTags) : task.getTags();
                Task updatedTask = new Task(id, title, task.isCompleted(), priority, dueDate, tags);
                repository.update(updatedTask);
            } else {
                throw new IllegalArgumentException("Task not found with id: " + id);
            }
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> taskOptional = repository.findById(id);
            if (taskOptional.isPresent()) {
                Task task = taskOptional.get();
                Task updatedTask = new Task(task.getId(), task.getTitle(), completed, task.getPriority(), task.getDueDate(), task.getTags());
                repository.update(updatedTask);
            } else {
                throw new IllegalArgumentException("Task not found with id: " + id);
            }
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            LocalDate dueBefore = dueBeforeIso != null ? validator.parseDateOrNull(dueBeforeIso) : null;
            LocalDate dueAfter = dueAfterIso != null ? validator.parseDateOrNull(dueAfterIso) : null;

            Predicate<Task> filterByCompleted = filters.byCompleted(completed);
            Predicate<Task> filterByTag = filters.byTag(tag);
            Predicate<Task> filterByPriorityRange = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> filterByDueBounds = filters.byDueBounds(dueBefore, dueAfter);

            Comparator<Task> comparator = sortSpec != null ? getComparator(sortSpec) : sorters.defaultComparator();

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
                    .map(taskView -> String.format("%d|%s|%d|%s|%s|%s",
                            taskView.id, taskView.title, taskView.priority,
                            taskView.dueIso != null ? taskView.dueIso : "",
                            taskView.completed ? "done" : "",
                            taskView.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }

        private Comparator<Task> getComparator(String sortSpec) {
            // Implement custom comparator parsing if needed
            return sorters.defaultComparator();
        }
    }

    private static class Task {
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
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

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
                return LocalDate.parse(dueIso, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format: " + dueIso, e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(tag -> tag.trim().toLowerCase())
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return flag == null ? task -> true : task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return task -> true;
            }
            String normalizedTag = tag.trim().toLowerCase();
            return task -> task.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return task -> {
                int priority = task.getPriority();
                boolean minCheck = minP == null || priority >= minP;
                boolean maxCheck = maxP == null || priority <= maxP;
                return minCheck && maxCheck;
            };
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                LocalDate dueDate = task.getDueDate();
                boolean beforeCheck = before == null || (dueDate != null && !dueDate.isAfter(before));
                boolean afterCheck = after == null || (dueDate != null && !dueDate.isBefore(after));
                return beforeCheck && afterCheck;
            };
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task task) -> Optional.ofNullable(task.getDueDate()))
                    .thenComparing(task -> -task.getPriority())
                    .thenComparing(Task::getId);
        }
    }
}