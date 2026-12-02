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
            List<Task> tasks = repository.all().stream()
                    .filter(filters.byCompleted(completed))
                    .filter(filters.byTag(tag))
                    .filter(filters.byPriorityRange(minPriority, maxPriority))
                    .filter(filters.byDueBounds(
                            dueBeforeIso != null ? validator.parseDateOrNull(dueBeforeIso) : null,
                            dueAfterIso != null ? validator.parseDateOrNull(dueAfterIso) : null))
                    .sorted(sortSpec != null ? createComparator(sortSpec) : sorters.defaultComparator())
                    .collect(Collectors.toList());

            return tasks.stream()
                    .map(task -> new TaskView(task.getId(), task.getTitle(), task.isCompleted(),
                            task.getPriority(), task.getDueDate(), task.getTags()))
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(task -> String.format("%d|%s|%d|%s|%b|%s",
                            task.getId(), task.getTitle(), task.getPriority(),
                            task.getDueIso(), task.getCompleted(),
                            task.getTagsCsv()))
                    .collect(Collectors.joining("\n"));
        }

        private Comparator<Task> createComparator(String sortSpec) {
            // For simplicity, assume the sortSpec can be parsed directly to Comparator fields
            // e.g., "dueDate,priority,-id" for ascending dueDate, descending priority, and ascending id
            String[] sorts = sortSpec.split(",");
            Comparator<Task> comparator = Comparator.naturalOrder();
            for (String s : sorts) {
                switch (s) {
                    case "dueDate":
                        comparator = comparator.thenComparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()));
                        break;
                    case "-dueDate":
                        comparator = comparator.thenComparing(Task::getDueDate, Comparator.nullsLast(Comparator.reverseOrder()));
                        break;
                    case "priority":
                        comparator = comparator.thenComparingInt(Task::getPriority).reversed();
                        break;
                    case "-priority":
                        comparator = comparator.thenComparingInt(Task::getPriority);
                        break;
                    case "id":
                        comparator = comparator.thenComparingInt(Task::getId);
                        break;
                    case "-id":
                        comparator = comparator.thenComparingInt(Task::getId).reversed();
                        break;
                    default:
                        throw new IllegalArgumentException("Unsupported sortSpec: " + sortSpec);
                }
            }
            return comparator;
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
            return new TreeSet<>(tags); // Ensure consistent ordering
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
            this.dueIso = dueDate != null ? dueDate.format(DateTimeFormatter.ISO_DATE) : null;
            this.tagsCsv = String.join(",", new TreeSet<>(tags)); // Ensure consistent ordering
        }

        public int getId() {
            return id;
        }

        public String getTitle() {
            return title;
        }

        public boolean getCompleted() {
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
        int create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
        void delete(int id);
        List<Task> all();
    }

    public static class InMemoryRepository implements Repository {
        private final Map<Integer, Task> store;

        public InMemoryRepository() {
            this.store = new HashMap<>();
        }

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

    public static class IdGenerator {
        private int next;

        public IdGenerator() {
            this.next = 1;
        }

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    public static class Validator {
        public String normalizeTitle(String title) {
            String trimmed = Objects.requireNonNull(title, "Title cannot be null").trim();
            if (trimmed.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be empty or contain only whitespace");
            }
            return trimmed;
        }

        public int validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
            return priority;
        }

        public int validatePriorityAndReturn(int priority) {
            return validatePriority(priority);
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format: " + dueIso, e);
            }
        }

        public Set<String> normalizeTags(String... tags) {
            TreeSet<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) {
                String normalized = Objects.requireNonNull(tag, "Tag cannot be null").trim().toLowerCase();
                if (!normalized.isEmpty()) {
                    normalizedTags.add(normalized);
                }
            }
            return normalizedTags;
        }
    }

    public static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return t -> true;
            }
            return t -> t.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return t -> true;
            }
            String normalizedTag = tag.trim().toLowerCase();
            return t -> t.getTags().contains(normalizedTag);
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
                return (before == null || dueDate != null && !dueDate.isAfter(before)) &&
                       (after == null || dueDate != null && !dueDate.isBefore(after));
            };
        }
    }

    public static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator
                    .comparing((Task t) -> t.getDueDate(), Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparingInt(Task::getPriority).reversed()
                    .thenComparingInt(Task::getId);
        }
    }

    public static void main(String[] args) {
        // No-op, main entry returns immediately
    }
}