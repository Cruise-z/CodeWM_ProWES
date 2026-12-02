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

        public Set<String> normalizeTags(String... tags) {
            if (tags == null) {
                return Collections.emptySet();
            }
            return Arrays.stream(tags)
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .map(String::toLowerCase)
                    .distinct()
                    .sorted()
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    public static class Filters {
        public Predicate<Task> byCompleted(Boolean completed) {
            return completed != null
                    ? task -> completed.equals(task.isCompleted())
                    : ignored -> true;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null) {
                return ignored -> true;
            }
            final String normalTag = tag.trim().toLowerCase();
            return task -> task.getTags().contains(normalTag);
        }

        public Predicate<Task> byPriorityRange(Integer minPriority, Integer maxPriority) {
            return (minPriority != null && maxPriority != null)
                    ? task -> minPriority <= task.getPriority() && task.getPriority() <= maxPriority
                    : (minPriority != null)
                    ? task -> minPriority <= task.getPriority()
                    : (maxPriority != null)
                    ? task -> task.getPriority() <= maxPriority
                    : ignored -> true;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return (before != null && after != null)
                    ? task -> Objects.requireNonNullElse(task.getDueDate(), after).isBefore(before.plusDays(1))
                            && Objects.requireNonNullElse(task.getDueDate(), after).isAfter(after.minusDays(1))
                    : (before != null)
                    ? task -> Objects.requireNonNullElse(task.getDueDate(), after).isBefore(before.plusDays(1))
                    : (after != null)
                    ? task -> Objects.requireNonNullElse(task.getDueDate(), after).isAfter(after.minusDays(1))
                    : ignored -> true;
        }
    }

    public static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task task) -> task.getDueDate(), Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing(Task::getPriority, Comparator.reverseOrder())
                    .thenComparing(Task::getId);
        }
    }

    public static class API {
        private final Repository repository = new InMemoryRepository(new IdGenerator());
        private final Validator validator = new Validator();
        private final Filters filters = new Filters();
        private final Sorters sorters = new Sorters();

        public API() {}

        public void reset() {
            repository.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            title = validator.normalizeTitle(title);
            validator.validatePriority(priority);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            Set<String> tagSet = validator.normalizeTags(tags);
            return repository.create(new Task(
                    repository instanceof InMemoryRepository repo ? repo.idGenerator.nextId() : 0,
                    title,
                    false,
                    priority,
                    dueDate,
                    tagSet
            ));
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            repository.findById(id)
                    .map(task -> new Task(
                            task.getId(),
                            newTitle != null ? validator.normalizeTitle(newTitle) : task.getTitle(),
                            newPriority != null ? task.isCompleted() : task.isCompleted(),  // Completion unchanged in edit
                            newPriority != null ? validator.validatePriority(newPriority) : task.getPriority(),
                            newDueIso != null ? validator.parseDateOrNull(newDueIso) : task.getDueDate(),
                            newTags != null && newTags.length > 0 ? validator.normalizeTags(newTags) : task.getTags()
                    )).ifPresent(repository::update);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            repository.findById(id)
                    .map(task -> new Task(
                            task.getId(),
                            task.getTitle(),
                            completed,
                            task.getPriority(),
                            task.getDueDate(),
                            task.getTags()
                    )).ifPresent(repository::update);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> byCompletedPredicate = filters.byCompleted(completed);
            Predicate<Task> byTagPredicate = filters.byTag(tag);
            Predicate<Task> byPriorityRangePredicate = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> byDueBoundsPredicate = filters.byDueBounds(validator.parseDateOrNull(dueBeforeIso), validator.parseDateOrNull(dueAfterIso));

            Comparator<Task> sorter = sortSpec != null
                    ? // Custom sorting if needed, placeholder here
                    sorters.defaultComparator()
                    : sorters.defaultComparator();

            return repository.all()
                    .stream()
                    .filter(byCompletedPredicate
                            .and(byTagPredicate)
                            .and(byPriorityRangePredicate)
                            .and(byDueBoundsPredicate))
                    .sorted(sorter)
                    .map(task -> new TaskView(
                            task.getId(),
                            task.getTitle(),
                            task.isCompleted(),
                            task.getPriority(),
                            task.getDueDate(),
                            task.getTags()
                    ))
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(task -> String.format("%d|%s|%d|%s|%b|%s",
                            task.id,
                            task.title,
                            task.priority,
                            task.dueIso,
                            task.completed,
                            task.tagsCsv
                    )).collect(Collectors.joining("\n"));
        }
    }

    public static void main(String[] args) {
        // Intentionally empty, returns immediately without side effects
    }
}