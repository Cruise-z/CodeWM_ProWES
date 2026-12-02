import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {

    public static class TaskView {
        public final int id;
        public final String title;
        public final boolean completed;
        public final int priority;
        public final String dueIso;
        public final String tagsCsv;

        public TaskView(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueDate != null ? dueDate.format(DateTimeFormatter.ISO_LOCAL_DATE) : "";
            this.tagsCsv = String.join(",", tags);
        }
    }

    public static class Task {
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

        public Task copyWithChanges(String title, Integer priority, LocalDate dueDate, Set<String> tags) {
            return new Task(
                    id,
                    (title != null) ? title : this.title,
                    (priority != null) ? priority : this.priority,
                    (dueDate != null) ? dueDate : this.dueDate,
                    (tags != null) ? tags : this.tags);
        }

        public Task copyWithCompletionStatus(boolean completed) {
            return new Task(id, title, completed, priority, dueDate, tags);
        }
    }

    interface Repository {
        void reset();
        int create(Task task);
        Optional<Task> findById(int id);
        Task update(Task task);
        void delete(int id);
        List<Task> all();
    }

    static class InMemoryRepository implements Repository {
        private final Map<Integer, Task> store = new HashMap<>();
        private final IdGenerator idGenerator;

        public InMemoryRepository(IdGenerator idGenerator) {
            this.idGenerator = idGenerator;
            reset();
        }

        @Override
        public void reset() {
            store.clear();
            idGenerator.reset();
        }

        @Override
        public int create(Task task) {
            final int id = idGenerator.nextId();
            store.put(id, task.copyWithChanges(task.getTitle(), task.getPriority(), task.getDueDate(), task.getTags()));
            return id;
        }

        @Override
        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public Task update(Task task) {
            return store.compute(task.getId(), (key, existingTask) -> existingTask.copyWithChanges(task.getTitle(), task.getPriority(), task.getDueDate(), task.getTags()));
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
        private int next;

        public IdGenerator() {
            reset();
        }

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    static class Validator {
        public static String normalizeTitle(final String title) {
            final String trimmedTitle = title.trim();
            if (trimmedTitle.isBlank()) {
                throw new IllegalArgumentException("Title cannot be blank or null.");
            }
            return trimmedTitle;
        }

        public static LocalDate parseDateOrNull(String date) {
            if (date == null) {
                return null;
            } else {
                try {
                    return LocalDate.parse(date);
                } catch (DateTimeParseException e) {
                    throw new IllegalArgumentException("Invalid ISO 8601 date provided.");
                }
            }
        }

        public static Set<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .distinct()
                    .sorted()
                    .collect(Collectors.toCollection(TreeSet::new));
        }

        public static void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be a value between 1 and 5 inclusive.");
            }
        }
    }

    static class Filters {
        public static Predicate<Task> byCompleted(boolean flag) {
            return (t -> t.isCompleted() == flag);
        }

        public static Predicate<Task> byCompleted(Boolean flag) {
            return flag == null ? task -> true : byCompleted(flag.booleanValue());
        }

        public static Predicate<Task> byTag(String tag) {
            return (t -> t.getTags().contains(tag));
        }

        public static Predicate<Task> byTagOptional(String tag) {
            return tag == null ? task -> true : byTag(tag);
        }

        public static Predicate<Task> byPriorityRange(Integer minPriority, Integer maxPriority) {
            final Predicate<Task> minPredicate = (t -> minPriority == null || t.getPriority() >= minPriority);
            final Predicate<Task> maxPredicate = (t -> maxPriority == null || t.getPriority() <= maxPriority);
            return (minPredicate.and(maxPredicate)::test);
        }

        public static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            final Predicate<Task> beforePredicate = (t -> before == null || t.getDueDate() != null && before.isEqual(t.getDueDate()) || t.getDueDate() != null && before.isAfter(t.getDueDate()));
            final Predicate<Task> afterPredicate = (t -> after == null || t.getDueDate() != null && after.isEqual(t.getDueDate()) || t.getDueDate() != null && after.isBefore(t.getDueDate()));
            return (beforePredicate.and(afterPredicate)::test);
        }
    }

    static class Sorters {
        public static Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task task) -> task.getDueDate()).thenComparing(task -> -task.getPriority()).thenComparing(Task::getId);
        }
    }

    public static class API {

        final Repository repository = new InMemoryRepository(new IdGenerator());

        public API() {
        }

        public final void reset() {
            repository.reset();
        }

        public final int create(final String title, final int priority, String dueDateStr, String... tags) {
            final String validatedTitle = Validator.normalizeTitle(title);
            Validator.validatePriority(priority);
            final LocalDate dueDate = Validator.parseDateOrNull(dueDateStr);
            final Set<String> normalizedTags = Validator.normalizeTags(tags);
            final Task newTask = new Task(-1, validatedTitle, false, priority, dueDate, normalizedTags);
            return this.repository.create(newTask);
        }

        public final void edit(int id, String title, Integer priority, String dueDateStr, String... tags) {
            final Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new NoSuchElementException("Task not found with ID: " + id));
            final String validatedTitle = title != null ? Validator.normalizeTitle(title) : existingTask.getTitle();
            if (priority != null) {
                Validator.validatePriority(priority);
            } else {
                priority = existingTask.getPriority();
            }
            final LocalDate dueDate = dueDateStr != null ? Validator.parseDateOrNull(dueDateStr) : existingTask.getDueDate();
            final Set<String> updatedTags = tags.length != 0 ? Validator.normalizeTags(tags) : existingTask.getTags();

            repository.update(existingTask.copyWithChanges(validatedTitle, priority, dueDate, updatedTags));
        }

        public final void delete(int id) {
            repository.deleteById(id);
        }

        public final void setCompleted(int id, boolean completed) {
            final Task existingTask = repository.findById(id)
                    .orElseThrow(() -> new NoSuchElementException("Task not found with ID: " + id));
            repository.update(existingTask.copyWithCompletionStatus(completed));
        }

        public final List<TaskView> list(Boolean isCompleted, Integer minPriority, Integer maxPriority, String tagStr, String dueDateStrBefore, String dueDateStrAfter, String sortSpec) {
            final LocalDate dueDateBefore = dueDateStrBefore != null ? LocalDate.parse(dueDateStrBefore) : null;
            final LocalDate dueDateAfter = dueDateStrAfter != null ? LocalDate.parse(dueDateStrAfter) : null;
            final String tagNormalized = tagStr != null ? tagStr.trim().toLowerCase() : null;


            final List<Task> filteredAndSortedTasks = repository.all()
                    .stream()
                    .filter(Filters.byCompleted(isCompleted))
                    .filter(Filters.byPriorityRange(minPriority, maxPriority))
                    .filter(Filters.byTagOptional(tagNormalized))
                    .filter(Filters.byDueBounds(dueDateBefore, dueDateAfter))
                    .sorted(sortSpec != null && !sortSpec.isBlank() ? Sorters.defaultComparator().thenComparing(sortSpec) : Sorters.defaultComparator())
                    .collect(Collectors.toList());

            return mapToListOfTaskViews(filteredAndSortedTasks);
        }

        public final String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(task -> String.format("%d|%s|%d|%s|%b|%s", task.id, task.title, task.priority,
                            Optional.ofNullable(task.dueIso).orElse(""), task.completed, task.tagsCsv))
                    .sorted()
                    .collect(Collectors.joining("\n"));
        }

        private List<TaskView> mapToListOfTaskViews(List<Task> tasks) {
            return tasks.stream().map(task ->
                    new TaskView(
                            task.getId(),
                            task.getTitle(),
                            task.isCompleted(),
                            task.getPriority(),
                            task.getDueDate(),
                            task.getTags()))
                    .collect(Collectors.toList());
        }
    }


    public static final API apiInstance = new API();

    public static final void main(String args[]) {
        System.exit(0); // Return control as soon as possible, doing nothing.
    }
}