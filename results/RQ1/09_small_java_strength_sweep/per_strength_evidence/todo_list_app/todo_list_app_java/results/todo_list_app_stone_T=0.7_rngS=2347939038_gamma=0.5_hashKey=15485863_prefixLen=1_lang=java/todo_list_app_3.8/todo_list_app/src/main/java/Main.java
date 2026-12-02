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
        private final InMemoryRepository repository;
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
            validator.validatePriority(priority);
            var normalizedTitle = validator.normalizeTitle(title);
            var dueDate = validator.parseDateOrNull(dueIso);
            var normalizedTags = validator.normalizeTags(tags);
            var id = idGenerator.nextId();
            var task = new Task(id, normalizedTitle, false, priority, dueDate, normalizedTags);
            repository.create(task);
            return task.getId();
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            var taskOpt = repository.findById(id);
            if (taskOpt.isPresent()) {
                Task existingTask = taskOpt.get();
                String title = newTitle != null ? validator.normalizeTitle(newTitle) : existingTask.getTitle();
                int priority = newPriority != null ? validator.validatePriority(newPriority) : existingTask.getPriority();
                LocalDate dueDate = newDueIso != null ? validator.parseDateOrNull(newDueIso) : existingTask.getDueDate();
                Set<String> tags = newTags.length > 0 ? validator.normalizeTags(newTags) : existingTask.getTags();
                Task updatedTask = new Task(id, title, existingTask.isCompleted(), priority, dueDate, tags);
                repository.update(updatedTask);
            }
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            var taskOpt = repository.findById(id);
            if (taskOpt.isPresent()) {
                Task existingTask = taskOpt.get();
                Task completedTask = new Task(existingTask.getId(), existingTask.getTitle(), completed, existingTask.getPriority(), existingTask.getDueDate(), existingTask.getTags());
                repository.update(completedTask);
            }
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> completedFilter = filters.byCompleted(completed);
            Predicate<Task> tagFilter = filters.byTag(tag);
            Predicate<Task> priorityFilter = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> dueFilter = filters.byDueBounds(
                dueBeforeIso != null ? validator.parseDateOrNull(dueBeforeIso) : null,
                dueAfterIso != null ? validator.parseDateOrNull(dueAfterIso) : null
            );
            
            Comparator<Task> comparator = Optional.ofNullable(sortSpec)
                                                .map(Comparator.comparing(s -> s)) // This line is a placeholder as we need to parse sortSpec correctly
                                                .orElseGet(sorters::defaultComparator);

            return repository.all().stream()
                             .filter(completedFilter)
                             .filter(tagFilter)
                             .filter(priorityFilter)
                             .filter(dueFilter)
                             .sorted(comparator)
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
                                                   task.getDueIso(),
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
            return Collections.unmodifiableSet(tags);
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
        int create(Task task);
        Optional<Task> findById(int id);
        void update(Task task);
        void delete(int id);
        List<Task> all();
    }

    private static class InMemoryRepository implements Repository {
        private final Map<Integer, Task> store = new HashMap<>();
        private int lastId = 0;

        @Override
        public void reset() {
            store.clear();
            lastId = 0;
        }

        @Override
        public int create(Task task) {
            store.put(task.getId(), task);
            lastId = Math.max(lastId, task.getId());
            return task.getId();
        }

        @Override
        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public void update(Task task) {
            store.put(task.getId(), task);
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
        private static final DateTimeFormatter ISO_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank.");
            }
            return title.trim();
        }

        public int validatePriority(int priority) {
            if (priority < MIN_PRIORITY || priority > MAX_PRIORITY) {
                throw new IllegalArgumentException(String.format("Priority must be between %d and %d.", MIN_PRIORITY, MAX_PRIORITY));
            }
            return priority;
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso.trim(), ISO_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException(String.format("Due date '%s' must be in the format 'yyyy-MM-dd'.", dueIso));
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                           .map(String::trim)
                           .map(String::toLowerCase)
                           .filter(tag -> !tag.isEmpty())
                           .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            return task -> flag == null || task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            return tag == null || tag.trim().isEmpty() 
                   ? task -> true
                   : task -> validator.normalizeTags(tag.toLowerCase()).stream()
                                     .anyMatch(normalizedTag -> task.getTags().contains(normalizedTag));
        }

        public Predicate<Task> byPriorityRange(Integer min, Integer max) {
            return task -> (min == null || task.getPriority() >= min) && (max == null || task.getPriority() <= max);
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                LocalDate dueDate = task.getDueDate();
                boolean withinBounds = true;
                if (before != null) {
                    withinBounds = dueDate != null && !dueDate.isAfter(before);
                }
                if (withinBounds && after != null) {
                    withinBounds = dueDate != null && !dueDate.isBefore(after);
                }
                return withinBounds;
            };
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.<Task, LocalDate>comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                           .thenComparingInt(task -> -task.getPriority())
                           .thenComparingInt(Task::getId);
        }
    }
}