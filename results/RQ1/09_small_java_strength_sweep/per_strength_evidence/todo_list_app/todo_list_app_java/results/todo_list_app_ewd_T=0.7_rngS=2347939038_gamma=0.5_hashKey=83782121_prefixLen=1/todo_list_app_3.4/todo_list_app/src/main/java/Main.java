import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {

    public static class Task {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final LocalDate dueDate;
        private final SortedSet<String> tags;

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

        public boolean isCompleted() {
            return completed;
        }

        public int getPriority() {
            return priority;
        }

        public LocalDate getDueDate() {
            return dueDate;
        }

        public SortedSet<String> getTags() {
            return tags;
        }

        public Task copyWithChanges(boolean newCompleted, String newTitle, Integer newPriority, LocalDate newDueDate, SortedSet<String> newTags) {
            return new Task(
                    id,
                    Optional.ofNullable(newTitle).orElse(title),
                    newCompleted != completed ? newCompleted : completed,
                    Optional.ofNullable(newPriority).orElse(priority),
                    Optional.ofNullable(newDueDate).orElse(dueDate),
                    Optional.ofNullable(newTags).orElse(tags)
            );
        }
    }

    public static class TaskView {
        public final int id;
        public final String title;
        public final boolean completed;
        public final int priority;
        public final String dueIso;
        public final String tagsCsv;

        public TaskView(Task task) {
            this.id = task.getId();
            this.title = task.getTitle();
            this.completed = task.isCompleted();
            this.priority = task.getPriority();
            this.dueIso = task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : "";
            this.tagsCsv = String.join(",", task.getTags());
        }
    }

    interface Repository {
        void reset();
        int create(Task task);
        Optional<Task> findById(int id);
        void update(Task task);
        void delete(int id);
        List<Task> all();
    }

    static class InMemoryRepository implements Repository {
        private final Map<Integer, Task> store = new HashMap<>();
        private final IdGenerator idGenerator;

        public InMemoryRepository(IdGenerator idGenerator) {
            this.idGenerator = idGenerator;
        }

        @Override
        public void reset() {
            store.clear();
            idGenerator.reset();
        }

        @Override
        public int create(Task task) {
            int id = idGenerator.nextId();
            store.put(id, task.copyWithChanges(task.isCompleted(), task.getTitle(), task.getPriority(), task.getDueDate(), task.getTags()));
            return id;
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

    static class IdGenerator {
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

    static class Validator {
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
            if (dueIso == null) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid ISO date format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    static class Filters {
        public Predicate<Task> byCompleted(Boolean completed) {
            if (completed == null) {
                return t -> true;
            }
            return t -> t.isCompleted() == completed;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null) {
                return t -> true;
            }
            return t -> t.getTags().contains(tag.toLowerCase());
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return t -> true;
            }
            return t -> {
                boolean greaterOrEqualMin = (minP == null) || (t.getPriority() >= minP);
                boolean lesserOrEqualMax = (maxP == null) || (t.getPriority() <= maxP);
                return greaterOrEqualMin && lesserOrEqualMax;
            };
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return t -> true;
            }
            return t -> {
                boolean onOrBeforeDue = (before == null) || (t.getDueDate() != null && !t.getDueDate().isAfter(before));
                boolean onOrAfterDue = (after == null) || (t.getDueDate() != null && !t.getDueDate().isBefore(after));
                return onOrBeforeDue && onOrAfterDue;
            };
        }
    }

    static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task task) -> task.getDueDate(), Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing((Task task) -> -task.getPriority())
                    .thenComparing(Task::getId);
        }
    }

    public static class API {
        private final Repository repository;
        private final Validator validator;
        private final Filters filters;
        private final Sorters sorters;

        public API(Repository repository, Validator validator, Filters filters, Sorters sorters) {
            this.repository = repository;
            this.validator = validator;
            this.filters = filters;
            this.sorters = sorters;
        }

        public void reset() {
            repository.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            title = validator.normalizeTitle(title);
            validator.validatePriority(priority);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            SortedSet<String> tagSet = validator.normalizeTags(tags);

            return repository.create(new Task(-1, title, false, priority, dueDate, tagSet));
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> existingTask = repository.findById(id);
            if (!existingTask.isPresent()) {
                throw new IllegalArgumentException("Task not found with ID: " + id);
            }
            Task updatedTask = existingTask.get();

            String validatedTitle = Objects.requireNonNullElseGet(newTitle, updatedTask::getTitle);
            if (validatedTitle != updatedTask.getTitle()) {
                validatedTitle = validator.normalizeTitle(validatedTitle);
            }

            Integer validatedPriority = Objects.requireNonNullElse(newPriority, updatedTask.getPriority());
            if (validatedPriority != updatedTask.getPriority()) {
                validator.validatePriority(validatedPriority);
            }

            LocalDate validatedDueDate = Objects.requireNonNullElseGet(newDueIso, s -> null == updatedTask.getDueDate() ? null : updatedTask.getDueDate());
            if (validatedDueDate != updatedTask.getDueDate()) {
                validatedDueDate = validator.parseDateOrNull(validatedDueIso);
            }

            SortedSet<String> validatedTags = Objects.requireNonNullElseGet(newTags, t -> new TreeSet<>(updatedTask.getTags()));
            if (!Arrays.equals(newTags, updatedTask.getTags().toArray(new String[0])) {
                validatedTags = validator.normalizeTags(newTags);
            }

            repository.update(updatedTask.copyWithChanges(updatedTask.isCompleted(), validatedTitle, validatedPriority, validatedDueDate, validatedTags));
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            repository.findById(id)
                    .ifPresent(task -> repository.update(task.copyWithChanges(completed, null, null, null, null)));
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> combinedFilter = tasks ->
                    filters.byCompleted(completed).and(filters.byTag(tag))
                            .and(filters.byPriorityRange(minPriority, maxPriority))
                            .and(filters.byDueBounds(validator.parseDateOrNull(dueBeforeIso), validator.parseDateOrNull(dueAfterIso))).test(tasks);

            Comparator<Task> comparator;
            if (sortSpec != null) {
                // Custom sortSpec can be handled here if needed, defaulting to existing for now
                comparator = sorters.defaultComparator();
            } else {
                comparator = sorters.defaultComparator();
            }

            return repository.all()
                    .stream()
                    .filter(combinedFilter)
                    .sorted(comparator)
                    .map(TaskView::new)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(task -> String.format("%d|%s|%d|%s|%b|%s", task.id, task.title, task.priority,
                            task.dueIso, task.completed, task.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }
    }

    public static void main(String[] args) {
        // No side effects, returns immediately
    }
}