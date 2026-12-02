import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        // Entry point intentionally does nothing except return immediately.
        return;
    }

    public static class API {
        private final Repository repository;
        private final Validator validator;
        private final Filters filters;
        private final Sorters sorters;
        private final IdGenerator idGenerator;

        public API() {
            this.repository = new InMemoryRepository();
            this.validator = new Validator();
            this.filters = new Filters();
            this.sorters = new Sorters();
            this.idGenerator = new IdGenerator();
        }

        public void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            validator.normalizeTitle(title);
            validator.validatePriority(priority);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            SortedSet<String> normalizedTags = validator.normalizeTags(tags);
            int id = idGenerator.nextId();
            Task task = new Task(id, title, false, priority, dueDate, normalizedTags);
            repository.create(task);
            return id;
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isPresent()) {
                Task task = optionalTask.get();
                if (newTitle != null) {
                    task.setTitle(validator.normalizeTitle(newTitle));
                }
                if (newPriority != null) {
                    task.setPriority(validator.validatePriority(newPriority));
                }
                if (newDueIso != null) {
                    task.setDueDate(validator.parseDateOrNull(newDueIso));
                }
                if (newTags != null && newTags.length > 0) {
                    task.setTags(validator.normalizeTags(newTags));
                }
                repository.update(task);
            } else {
                throw new IllegalArgumentException("Task not found with ID: " + id);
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
                throw new IllegalArgumentException("Task not found with ID: " + id);
            }
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> filter = t -> true;
            if (completed != null) {
                filter = filter.and(filters.byCompleted(completed));
            }
            if (minPriority != null || maxPriority != null) {
                filter = filter.and(filters.byPriorityRange(minPriority, maxPriority));
            }
            if (tag != null) {
                filter = filter.and(filters.byTag(tag));
            }
            if (dueBeforeIso != null || dueAfterIso != null) {
                LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
                LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);
                filter = filter.and(filters.byDueBounds(dueBefore, dueAfter));
            }

            Comparator<Task> sorter = sorters.defaultComparator();
            if (sortSpec != null && !sortSpec.isEmpty()) {
                sorter = parseSortSpecification(sortSpec);
            }

            return repository.all().stream()
                    .filter(filter)
                    .sorted(sorter)
                    .map(TaskView::fromTask)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%s|%s",
                            taskView.id,
                            taskView.title,
                            taskView.priority,
                            Optional.ofNullable(taskView.dueIso).orElse("null"),
                            taskView.completed ? "true" : "false",
                            taskView.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }

        private Comparator<Task> parseSortSpecification(String sortSpec) {
            // Simple parsing for demonstration. Could expand to handle multiple criteria.
            switch (sortSpec.toLowerCase()) {
                case "dueasc":
                    return Comparator.comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()));
                case "prioritydesc":
                    return Comparator.comparingInt(Task::getPriority).reversed();
                case "idasc":
                    return Comparator.comparingInt(Task::getId);
                default:
                    return Comparator.comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                            .thenComparing(Comparator.comparingInt(Task::getPriority).reversed())
                            .thenComparing(Comparator.comparingInt(Task::getId));
            }
        }
    }

    private static class Task {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private SortedSet<String> tags;

        public Task(int id, String title, boolean completed, int priority, LocalDate dueDate, SortedSet<String> tags) {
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

        public void setTitle(String title) {
            this.title = Objects.requireNonNull(title, "Title cannot be null").strip();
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
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Invalid priority. Must be between 1 and 5.");
            }
            this.priority = priority;
        }

        public LocalDate getDueDate() {
            return dueDate;
        }

        public void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        public SortedSet<String> getTags() {
            return tags;
        }

        public void setTags(SortedSet<String> tags) {
            this.tags = tags;
        }
    }

    public static class TaskView {
        public final int id;
        public final String title;
        public final boolean completed;
        public final int priority;
        public final String dueIso;
        public final String tagsCsv;

        private TaskView(Task task) {
            this.id = task.getId();
            this.title = task.getTitle();
            this.completed = task.isCompleted();
            this.priority = task.getPriority();
            this.dueIso = task.getDueDate() != null ? DateTimeFormatter.ISO_LOCAL_DATE.format(task.getDueDate()) : null;
            this.tagsCsv = String.join(",", task.getTags());
        }

        public static TaskView fromTask(Task task) {
            return new TaskView(task);
        }
    }

    private interface Repository {
        void reset();
        int create(Task task);
        Optional<Task> findById(int id);
        void update(Task task);
        void delete(int id);
        List<Task> all();
    }

    private static class InMemoryRepository implements Repository {
        private final Map<Integer, Task> store = new LinkedHashMap<>();

        @Override
        public void reset() {
            store.clear();
        }

        @Override
        public int create(Task task) {
            int id = task.getId();
            if (store.containsKey(id)) {
                throw new IllegalArgumentException("Task ID already exists: " + id);
            }
            store.put(id, new Task(task));
            return id;
        }

        @Override
        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public void update(Task task) {
            int id = task.getId();
            if (!store.containsKey(id)) {
                throw new IllegalArgumentException("Task ID does not exist: " + id);
            }
            store.put(id, new Task(task));
        }

        @Override
        public void delete(int id) {
            if (!store.containsKey(id)) {
                throw new IllegalArgumentException("Task ID does not exist: " + id);
            }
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
        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or empty.");
            }
            return title.trim();
        }

        public int validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Invalid priority. Must be between 1 and 5.");
            }
            return priority;
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format. Use YYYY-MM-DD.");
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return Collections.emptySortedSet();
            }
            return Arrays.stream(tags)
                    .filter(Objects::nonNull)
                    .map(s -> s.strip().toLowerCase(Locale.ROOT))
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean completed) {
            return t -> t.isCompleted() == (completed == null || completed);
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null || tag.isEmpty()) {
                return t -> true;
            }
            String normedTag = tag.strip().toLowerCase(Locale.ROOT);
            return t -> t.getTags().contains(normedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return t -> true;
            }
            return t -> {
                int priority = t.getPriority();
                return (minP == null || priority >= minP) && (maxP == null || priority <= maxP);
            };
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return t -> true;
            }
            return t -> {
                LocalDate dueDate = t.getDueDate();
                if (before != null && (dueDate == null || dueDate.isAfter(before))) {
                    return false;
                }
                if (after != null && (dueDate == null || dueDate.isBefore(after))) {
                    return false;
                }
                return true;
            };
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing(Comparator.comparingInt(Task::getPriority).reversed())
                    .thenComparing(Comparator.comparingInt(Task::getId));
        }
    }
}