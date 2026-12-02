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
            Task task = validator.validateAndNormalize(title, priority, dueIso, tags);
            task.setId(idGenerator.nextId());
            repository.create(task);
            return task.getId();
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Task not found"));
            Task updatedTask = validator.validateAndNormalize(newTitle, newPriority != null ? newPriority : task.getPriority(), newDueIso, newTags);
            updatedTask.setId(id);
            updatedTask.setCompleted(task.isCompleted());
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

            Predicate<Task> byCompleted = filters.byCompleted(completed);
            Predicate<Task> byTag = filters.byTag(tag);
            Predicate<Task> byPriorityRange = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> byDueBounds = filters.byDueBounds(dueBefore, dueAfter);

            Comparator<Task> comparator = Optional.ofNullable(sortSpec)
                    .map(Sorters::fromSpec)
                    .orElseGet(sorters::defaultComparator);

            return repository.all().stream()
                    .filter(byCompleted)
                    .filter(byTag)
                    .filter(byPriorityRange)
                    .filter(byDueBounds)
                    .sorted(comparator)
                    .map(TaskView::fromTask)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                            taskView.id,
                            taskView.title,
                            taskView.priority,
                            taskView.dueIso != null ? taskView.dueIso : "",
                            taskView.completed,
                            taskView.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }
    }

    private static class Task {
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

    private static class TaskView {
        public int id;
        public String title;
        public boolean completed;
        public int priority;
        public String dueIso;
        public String tagsCsv;

        public static TaskView fromTask(Task task) {
            TaskView view = new TaskView();
            view.id = task.getId();
            view.title = task.getTitle();
            view.completed = task.isCompleted();
            view.priority = task.getPriority();
            view.dueIso = task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : null;
            view.tagsCsv = String.join(",", task.getTags());
            return view;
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
        public Task validateAndNormalize(String title, int priority, String dueIso, String... tags) {
            title = normalizeTitle(title);
            validatePriority(priority);
            LocalDate dueDate = parseDateOrNull(dueIso);
            Set<String> normalizedTags = normalizeTags(tags);
            return new Task(title, priority, dueDate, normalizedTags);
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
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new)); // TreeSet for ASCII sort
        }

        public Task Task(String title, int priority, LocalDate dueDate, Set<String> tags) {
            Task task = new Task();
            task.setTitle(title);
            task.setPriority(priority);
            task.setDueDate(dueDate);
            task.setTags(tags);
            return task;
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return task -> flag == null || task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            return task -> tag == null || task.getTags().contains(tag.toLowerCase());
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return task -> (minP == null || task.getPriority() >= minP) && (maxP == null || task.getPriority() <= maxP);
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> (before == null || task.getDueDate() != null && !task.getDueDate().isAfter(before)) &&
                           (after == null || task.getDueDate() != null && !task.getDueDate().isBefore(after));
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task t) -> Optional.ofNullable(t.getDueDate()))
                    .thenComparingInt((Task t) -> -t.getPriority())
                    .thenComparingInt(Task::getId);
        }

        public Comparator<Task> fromSpec(String spec) {
            // Extend this method if you need custom sorting
            return defaultComparator();
        }
    }
}