import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    private static final API api = new API();

    public static void main(String[] args) {
        // No-op main method as per requirement
    }

    public static class API {
        private final Repository repository;
        private final IdGenerator idGenerator;

        public API() {
            this.repository = new InMemoryRepository();
            this.idGenerator = new IdGenerator();
        }

        public void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            Validator validator = new Validator();
            validator.validatePriority(priority);
            String normalizedTitle = validator.normalizeTitle(title);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            SortedSet<String> normalizedTags = validator.normalizeTags(tags);

            Task task = new Task(
                    idGenerator.nextId(),
                    normalizedTitle,
                    false,
                    priority,
                    dueDate,
                    normalizedTags
            );
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Validator validator = new Validator();
            if (newPriority != null) {
                validator.validatePriority(newPriority);
            }
            String normalizedTitle = newTitle != null ? validator.normalizeTitle(newTitle) : null;
            LocalDate dueDate = newDueIso != null ? validator.parseDateOrNull(newDueIso) : null;
            SortedSet<String> normalizedTags = newTags != null ? validator.normalizeTags(newTags) : null;

            Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));

            Task updatedTask = new Task(
                    id,
                    normalizedTitle != null ? normalizedTitle : existingTask.getTitle(),
                    existingTask.isCompleted(),
                    newPriority != null ? newPriority : existingTask.getPriority(),
                    dueDate != null ? dueDate : existingTask.getDueDate(),
                    normalizedTags != null ? normalizedTags : existingTask.getTags()
            );

            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));

            Task updatedTask = new Task(
                    id,
                    existingTask.getTitle(),
                    completed,
                    existingTask.getPriority(),
                    existingTask.getDueDate(),
                    existingTask.getTags()
            );

            repository.update(updatedTask);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Validator validator = new Validator();
            LocalDate dueBefore = dueBeforeIso != null ? validator.parseDateOrNull(dueBeforeIso) : null;
            LocalDate dueAfter = dueAfterIso != null ? validator.parseDateOrNull(dueAfterIso) : null;

            List<Predicate<Task>> predicates = new ArrayList<>();
            if (completed != null) {
                predicates.add(Filters.byCompleted(completed));
            }
            if (tag != null) {
                predicates.add(Filters.byTag(tag));
            }
            if (minPriority != null || maxPriority != null) {
                predicates.add(Filters.byPriorityRange(minPriority, maxPriority));
            }
            if (dueBefore != null || dueAfter != null) {
                predicates.add(Filters.byDueBounds(dueBefore, dueAfter));
            }

            Predicate<Task> combinedPredicate = predicates.stream().reduce(Predicate::and).orElse(task -> true);

            Comparator<Task> comparator = Sorters.defaultComparator();

            List<Task> tasks = repository.all().stream()
                    .filter(combinedPredicate)
                    .sorted(comparator)
                    .collect(Collectors.toList());

            return tasks.stream()
                    .map(task -> new TaskView(
                            task.getId(),
                            task.getTitle(),
                            task.isCompleted(),
                            task.getPriority(),
                            task.getDueDate() != null ? task.getDueDate().toString() : null,
                            String.join(",", task.getTags())
                    ))
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(task -> String.format("%d|%s|%d|%s|%b|%s",
                            task.getId(),
                            task.getTitle(),
                            task.getPriority(),
                            task.getDueIso() != null ? task.getDueIso() : "",
                            task.isCompleted(),
                            task.getTagsCsv()))
                    .collect(Collectors.joining("\n"));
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

    private static class TaskView {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final String dueIso;
        private final String tagsCsv;

        public TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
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

    private static class IdGenerator {
        private int next;

        public IdGenerator() {
            this.next = 1;
        }

        public void reset() {
            this.next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    private static class Validator {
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
            if (dueIso == null || dueIso.isEmpty()) {
                return null;
            }
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                return LocalDate.parse(dueIso, formatter);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return Collections.emptySortedSet();
            }
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    private static class Filters {
        public static Predicate<Task> byCompleted(Boolean flag) {
            return task -> task.isCompleted() == flag;
        }

        public static Predicate<Task> byTag(String tag) {
            Validator validator = new Validator();
            String normalizedTag = validator.normalizeTags(tag)[0];
            return task -> task.getTags().contains(normalizedTag);
        }

        public static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return task -> {
                int priority = task.getPriority();
                if (minP != null && priority < minP) {
                    return false;
                }
                if (maxP != null && priority > maxP) {
                    return false;
                }
                return true;
            };
        }

        public static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                LocalDate dueDate = task.getDueDate();
                if (before != null && dueDate != null && dueDate.isAfter(before)) {
                    return false;
                }
                if (after != null && dueDate != null && dueDate.isBefore(after)) {
                    return false;
                }
                return true;
            };
        }
    }

    private static class Sorters {
        public static Comparator<Task> defaultComparator() {
            return Comparator
                    .comparing((Task task) -> Optional.ofNullable(task.getDueDate()), Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing(task -> -task.getPriority())
                    .thenComparing(Task::getId);
        }
    }
}