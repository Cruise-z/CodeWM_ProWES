import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static class API {
        private final Repository repository;
        private final IdGenerator idGenerator;
        private final Validator validator;
        private final Filters filters;
        private final Sorters sorters;

        public API() {
            this.repository = new InMemoryRepository();
            this.idGenerator = new IdGenerator();
            this.validator = new Validator();
            this.filters = new Filters();
            this.sorters = new Sorters();
        }

        public void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            validator.validatePriority(priority);
            String normalizedTitle = validator.normalizeTitle(title);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            Set<String> normalizedTags = validator.normalizeTags(tags);

            Task task = new Task(idGenerator.nextId(), normalizedTitle, false, priority, dueDate, normalizedTags);
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found with id: " + id));

            String normalizedNewTitle = newTitle != null ? validator.normalizeTitle(newTitle) : existingTask.getTitle();
            Integer normalizedNewPriority = newPriority != null ? validator.validatePriorityAndReturn(newPriority) : existingTask.getPriority();
            LocalDate newDueDate = newDueIso != null ? validator.parseDateOrNull(newDueIso) : existingTask.getDueDate();
            Set<String> normalizedNewTags = newTags.length > 0 ? validator.normalizeTags(newTags) : existingTask.getTags();

            Task updatedTask = new Task(id, normalizedNewTitle, existingTask.isCompleted(),
                    normalizedNewPriority, newDueDate, normalizedNewTags);
            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found with id: " + id));

            Task updatedTask = new Task(id, existingTask.getTitle(), completed, existingTask.getPriority(),
                    existingTask.getDueDate(), existingTask.getTags());
            repository.update(updatedTask);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag,
                                   String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Task> tasks = repository.all();
            List<Predicate<Task>> predicates = new ArrayList<>();

            if (completed != null) {
                predicates.add(filters.byCompleted(completed));
            }
            if (tag != null) {
                predicates.add(filters.byTag(tag));
            }
            if (minPriority != null || maxPriority != null) {
                predicates.add(filters.byPriorityRange(minPriority, maxPriority));
            }
            if (dueBeforeIso != null || dueAfterIso != null) {
                LocalDate dueBefore = dueBeforeIso != null ? LocalDate.parse(dueBeforeIso) : null;
                LocalDate dueAfter = dueAfterIso != null ? LocalDate.parse(dueAfterIso) : null;
                predicates.add(filters.byDueBounds(dueBefore, dueAfter));
            }

            Comparator<Task> comparator = sortSpec != null ? Sorters.fromString(sortSpec) : sorters.defaultComparator();

            return tasks.stream()
                    .filter(predicates.stream().reduce(Predicate::and).orElse(task -> true))
                    .sorted(comparator)
                    .map(task -> new TaskView(
                            task.getId(), task.getTitle(), task.isCompleted(),
                            task.getPriority(), task.getDueDate(), task.getTags()))
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(task -> String.format("%d|%s|%d|%s|%b|%s",
                            task.getId(), task.getTitle(), task.getPriority(),
                            task.getDueIso(), task.isCompleted(),
                            task.getTagsCsv()))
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
            this.title = Objects.requireNonNull(title, "Title cannot be null");
            this.completed = completed;
            this.priority = priority;
            this.dueDate = dueDate;
            this.tags = Objects.requireNonNull(tags, "Tags cannot be null");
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
            return new TreeSet<>(tags); // Ensure sorted tags
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Task task = (Task) o;
            return id == task.id &&
                   completed == task.completed &&
                   priority == task.priority &&
                   Objects.equals(title, task.title) &&
                   Objects.equals(dueDate, task.dueDate) &&
                   tags.equals(task.tags);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, title, completed, priority, dueDate, tags);
        }
    }

    public static class TaskView {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final String dueIso;
        private final String tagsCsv;

        public TaskView(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = Objects.requireNonNull(title, "Title cannot be null");
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueDate != null ? dueDate.format(DateTimeFormatter.ISO_DATE) : "";
            this.tagsCsv = String.join(",", new TreeSet<>(tags)); // Ensure sorted tags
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

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            TaskView taskView = (TaskView) o;
            return id == taskView.id &&
                   completed == taskView.completed &&
                   priority == taskView.priority &&
                   Objects.equals(title, taskView.title) &&
                   Objects.equals(dueIso, taskView.dueIso) &&
                   Objects.equals(tagsCsv, taskView.tagsCsv);
        }

        @Override
        public int hashCode() {
            return Objects.hash(id, title, completed, priority, dueIso, tagsCsv);
        }
    }

    interface Repository {
        void reset();
        int create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
        void delete(int id);
        List<Task> all();
    }

    static class InMemoryRepository implements Repository {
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

    static class IdGenerator {
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    static class Validator {
        private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ISO_DATE;

        public String normalizeTitle(String title) {
            String trimmedTitle = Objects.requireNonNull(title, "Title cannot be null").trim();
            if (trimmedTitle.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be empty after trimming");
            }
            return trimmedTitle;
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        public int validatePriorityAndReturn(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
            return priority;
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, dateFormatter);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format. Expected: yyyy-MM-dd", e);
            }
        }

        public Set<String> normalizeTags(String... tags) {
            Set<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) {
                String trimmedTag = Objects.requireNonNull(tag, "Tag cannot be null").trim().toLowerCase();
                if (!trimmedTag.isEmpty()) {
                    normalizedTags.add(trimmedTag);
                }
            }
            return normalizedTags;
        }
    }

    static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return task -> flag == null || task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            String normalizedTag = Objects.requireNonNull(tag, "Tag cannot be null").trim().toLowerCase();
            return task -> task.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            int minValue = minP != null ? minP : 0;
            int maxValue = maxP != null ? maxP : 5;
            return task -> task.getPriority() >= minValue && task.getPriority() <= maxValue;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                if (before != null && task.getDueDate() != null && task.getDueDate().isAfter(before)) {
                    return false;
                }
                if (after != null && task.getDueDate() != null && task.getDueDate().isBefore(after)) {
                    return false;
                }
                return true;
            };
        }
    }

    static class Sorters {
        public static Comparator<Task> defaultComparator() {
            return Comparator
                    .comparing((Task task) -> Optional.ofNullable(task.getDueDate()), Comparator.naturalOrder().thenComparing(task -> null, (a, b) -> 0))
                    .thenComparing(task -> -task.getPriority())
                    .thenComparingInt(Task::getId);
        }

        public static Comparator<Task> fromString(String sortSpec) {
            // For future enhancement, parse the sortSpec string and return appropriate comparator
            return defaultComparator(); // Default behavior for simplicity
        }
    }

    public static void main(String[] args) {
        // Runtime bootstrap entry point does no work
    }
}