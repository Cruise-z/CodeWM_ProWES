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
                    title != null ? title : this.title,
                    priority != null ? priority : this.priority,
                    dueDate != null ? dueDate : this.dueDate,
                    tags != null ? tags : this.tags
            );
        }

        public Task markCompleted(boolean completed) {
            return this.copyWithChanges(this.title, this.priority, this.dueDate, this.tags);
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

    public static class InMemoryRepository implements Repository {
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
            store.put(task.getId(), task);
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
            if (title == null) {
                throw new IllegalArgumentException("Title cannot be null");
            }
            title = title.trim();
            if (title.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be blank after trimming");
            }
            return title;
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
                throw new IllegalArgumentException("Invalid due date format. Expected ISO yyyy-MM-dd", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            SortedSet<String> normalizedTags = new TreeSet<>();
            if (tags != null) {
                for (String tag : tags) {
                    String trimmedLowercase = tag.trim().toLowerCase();
                    if (!trimmedLowercase.isEmpty()) {
                        normalizedTags.add(trimmedLowercase);
                    }
                }
            }
            return normalizedTags;
        }
    }

    public static class Filters {
        public Predicate<Task> byCompleted(Boolean completed) {
            if (completed == null) {
                return task -> true;
            }
            return task -> task.isCompleted() == completed;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null) {
                return task -> true;
            }
            return task -> task.getTags().contains(new Validator().normalizeTags(tag).first());
        }

        public Predicate<Task> byPriorityRange(Integer minPriority, Integer maxPriority) {
            return task -> {
                if (minPriority != null && task.getPriority() < minPriority) {
                    return false;
                }
                if (maxPriority != null && task.getPriority() > maxPriority) {
                    return false;
                }
                return true;
            };
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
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

    public static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task task) -> task.getDueDate()).thenComparing(task -> -task.getPriority())
                    .thenComparing(Task::getId);
        }
    }

    public static class API {
        private final Repository repository;
        private final Validator validator;
        private final Filters filters;
        private final Sorters sorters;

        public API(Repository repository, Validator validator) {
            this.repository = repository;
            this.validator = validator;
            this.filters = new Filters();
            this.sorters = new Sorters();
        }

        public void reset() {
            repository.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            title = validator.normalizeTitle(title);
            validator.validatePriority(priority);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            SortedSet<String> tagSet = validator.normalizeTags(tags);

            Task newTask = new Task(repository.create(null), title, false, priority, dueDate, tagSet);
            return repository.create(newTask);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            repository.findById(id)
                    .map(task -> {
                        String title = newTitle != null ? validator.normalizeTitle(newTitle) : task.getTitle();
                        if (newPriority != null) {
                            validator.validatePriority(newPriority);
                        }
                        LocalDate dueDate = validator.parseDateOrNull(newDueIso);
                        SortedSet<String> tagSet = validator.normalizeTags(newTags);
                        return task.copyWithChanges(title, newPriority, dueDate, tagSet);
                    })
                    .ifPresent(task -> repository.update(task));
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            repository.findById(id)
                    .map(task -> task.markCompleted(completed))
                    .ifPresent(task -> repository.update(task));
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag,
                                     String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Comparator<Task> comparator = sortSpec != null ?
                    TaskView.class.getMethod(sortSpec).getDeclaredAnnotations()[0] :
                    sorters.defaultComparator();

            Predicate<Task> byCompletedPredicate = filters.byCompleted(completed);
            Predicate<Task> byTagPredicate = filters.byTag(tag);
            Predicate<Task> byPriorityRangePredicate = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> byDueBoundsPredicate = filters.byDueBounds(validator.parseDateOrNull(dueBeforeIso),
                    validator.parseDateOrNull(dueAfterIso));

            return repository.all()
                    .stream()
                    .filter(byCompletedPredicate)
                    .filter(byTagPredicate)
                    .filter(byPriorityRangePredicate)
                    .filter(byDueBoundsPredicate)
                    .sorted(comparator)
                    .map(task -> new TaskView(
                            task.getId(),
                            task.getTitle(),
                            task.isCompleted(),
                            task.getPriority(),
                            task.getDueDate(),
                            task.getTags()))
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