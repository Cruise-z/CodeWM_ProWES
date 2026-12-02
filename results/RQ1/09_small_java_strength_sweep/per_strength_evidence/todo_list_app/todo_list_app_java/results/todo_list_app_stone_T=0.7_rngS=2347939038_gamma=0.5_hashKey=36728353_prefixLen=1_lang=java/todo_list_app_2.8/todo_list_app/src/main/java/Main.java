import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        // No-op main method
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
            Task task = new Task(
                    idGenerator.nextId(),
                    validator.normalizeTitle(title),
                    false,
                    validator.validatePriority(priority),
                    validator.parseDateOrNull(dueIso),
                    validator.normalizeTags(tags)
            );
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isPresent()) {
                Task existingTask = optionalTask.get();
                Task updatedTask = new Task(
                        existingTask.getId(),
                        validator.normalizeTitle(newTitle != null ? newTitle : existingTask.getTitle()),
                        existingTask.isCompleted(),
                        newPriority != null ? validator.validatePriority(newPriority) : existingTask.getPriority(),
                        newDueIso != null ? validator.parseDateOrNull(newDueIso) : existingTask.getDueDate(),
                        newTags.length > 0 ? validator.normalizeTags(newTags) : existingTask.getTags()
                );
                repository.update(updatedTask);
            }
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isPresent()) {
                Task existingTask = optionalTask.get();
                Task updatedTask = new Task(
                        existingTask.getId(),
                        existingTask.getTitle(),
                        completed,
                        existingTask.getPriority(),
                        existingTask.getDueDate(),
                        existingTask.getTags()
                );
                repository.update(updatedTask);
            }
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Task> tasks = repository.all();
            Predicate<Task> filter = t -> true;

            if (completed != null) {
                filter = filter.and(filters.byCompleted(completed));
            }
            if (tag != null && !tag.isBlank()) {
                filter = filter.and(filters.byTag(tag));
            }
            if (minPriority != null || maxPriority != null) {
                filter = filter.and(filters.byPriorityRange(minPriority, maxPriority));
            }
            if (dueBeforeIso != null || dueAfterIso != null) {
                filter = filter.and(filters.byDueBounds(validator.parseDateOrNull(dueBeforeIso), validator.parseDateOrNull(dueAfterIso)));
            }

            List<Task> filteredTasks = tasks.stream().filter(filter).collect(Collectors.toList());

            Comparator<Task> comparator = sortSpec != null ? Sorters.parse(sortSpec) : sorters.defaultComparator();
            filteredTasks.sort(comparator);

            return filteredTasks.stream().map(task -> new TaskView(
                    task.getId(),
                    task.getTitle(),
                    task.isCompleted(),
                    task.getPriority(),
                    task.getDueDate() != null ? task.getDueDate().toString() : null,
                    String.join(",", task.getTags())
            )).collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(task -> String.format("%d|%s|%d|%s|%b|%s",
                            task.getId(), task.getTitle(), task.getPriority(),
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

    public static class TaskView {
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
        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title.trim();
        }

        public int validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
            return priority;
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(tag -> !tag.isBlank())
                    .sorted()
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return t -> t.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            return t -> t.getTags().contains(tag.toLowerCase());
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            int minPriority = minP != null ? minP : 0;
            int maxPriority = maxP != null ? maxP : 5;
            return t -> t.getPriority() >= minPriority && t.getPriority() <= maxPriority;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return t -> {
                LocalDate dueDate = t.getDueDate();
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
        public Comparator<Task> defaultComparator() {
            return Comparator
                    .comparing((Task t) -> Optional.ofNullable(t.getDueDate()), Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparingInt((Task t) -> -t.getPriority())
                    .thenComparingInt(Task::getId);
        }

        public static Comparator<Task> parse(String sortSpec) {
            // Placeholder for custom sort parsing if needed
            return new Sorters().defaultComparator();
        }
    }
}