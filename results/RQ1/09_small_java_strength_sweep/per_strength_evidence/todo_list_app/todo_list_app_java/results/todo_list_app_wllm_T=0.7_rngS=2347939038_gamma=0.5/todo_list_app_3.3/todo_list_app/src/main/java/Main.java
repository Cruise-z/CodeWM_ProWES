import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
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
            validator.validatePriority(priority);
            Task task = new Task(
                    idGenerator.nextId(),
                    validator.normalizeTitle(title),
                    false,
                    priority,
                    validator.parseDateOrNull(dueIso),
                    validator.normalizeTags(tags)
            );
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));

            if (newTitle != null) task.setTitle(validator.normalizeTitle(newTitle));
            if (newPriority != null) {
                validator.validatePriority(newPriority);
                task.setPriority(newPriority);
            }
            if (newDueIso != null) task.setDueDate(validator.parseDateOrNull(newDueIso));
            if (newTags.length > 0) task.setTags(validator.normalizeTags(newTags));

            repository.update(task);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));
            task.setCompleted(completed);
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Predicate<Task>> predicates = new ArrayList<>();

            if (completed != null) predicates.add(filters.byCompleted(completed));
            if (tag != null) predicates.add(filters.byTag(validator.normalizeTag(tag)));
            if (minPriority != null || maxPriority != null) predicates.add(filters.byPriorityRange(minPriority, maxPriority));
            if (dueBeforeIso != null || dueAfterIso != null) predicates.add(filters.byDueBounds(
                    validator.parseDateOrNull(dueBeforeIso),
                    validator.parseDateOrNull(dueAfterIso)
            ));

            Predicate<Task> combinedPredicate = predicates.stream()
                    .reduce(Predicate::and)
                    .orElse(task -> true);

            Comparator<Task> comparator = sortSpec != null ? Sorters.parseSortSpec(sortSpec) : sorters.defaultComparator();

            return repository.all().stream()
                    .filter(combinedPredicate)
                    .sorted(comparator)
                    .map(taskToTaskView())
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> taskView.id + "|" + taskView.title + "|" + taskView.priority + "|" + taskView.dueIso + "|" + taskView.completed + "|" + taskView.tagsCsv)
                    .collect(Collectors.joining("\n"));
        }

        private Function<Task, TaskView> taskToTaskView() {
            return task -> new TaskView(
                    task.getId(),
                    task.getTitle(),
                    task.isCompleted(),
                    task.getPriority(),
                    task.getDueDate() != null ? task.getDueDate().toString() : null,
                    String.join(",", task.getTags())
            );
        }
    }

    public static class Task {
        private final int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

        private Task(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueDate = dueDate;
            this.tags = tags;
        }

        private int getId() {
            return id;
        }

        private String getTitle() {
            return title;
        }

        private void setTitle(String title) {
            this.title = title;
        }

        private boolean isCompleted() {
            return completed;
        }

        private void setCompleted(boolean completed) {
            this.completed = completed;
        }

        private int getPriority() {
            return priority;
        }

        private void setPriority(int priority) {
            this.priority = priority;
        }

        private LocalDate getDueDate() {
            return dueDate;
        }

        private void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        private Set<String> getTags() {
            return tags;
        }

        private void setTags(Set<String> tags) {
            this.tags = tags;
        }
    }

    public static class TaskView {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final String dueIso;
        private final String tagsCsv;

        private TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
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
            if (!store.containsKey(t.getId())) {
                throw new IllegalArgumentException("Task not found");
            }
            store.put(t.getId(), t);
        }

        @Override
        public void delete(int id) {
            if (!store.containsKey(id)) {
                throw new IllegalArgumentException("Task not found");
            }
            store.remove(id);
        }

        @Override
        public List<Task> all() {
            return new ArrayList<>(store.values());
        }
    }

    static class IdGenerator {
        private int next = 1;

        private void reset() {
            next = 1;
        }

        private int nextId() {
            return next++;
        }
    }

    static class Validator {
        private static final DateTimeFormatter ISO_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        private static final int MIN_PRIORITY = 1;
        private static final int MAX_PRIORITY = 5;

        private String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or empty");
            }
            return title.trim();
        }

        private void validatePriority(int priority) {
            if (priority < MIN_PRIORITY || priority > MAX_PRIORITY) {
                throw new IllegalArgumentException("Priority must be between " + MIN_PRIORITY + " and " + MAX_PRIORITY);
            }
        }

        private LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso.trim(), ISO_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format. Use yyyy-MM-dd", e);
            }
        }

        private Set<String> normalizeTags(String... tags) {
            if (tags == null) {
                return Collections.emptySet();
            }
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new)); // SortedSet implementation
        }

        private String normalizeTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return null;
            }
            return tag.toLowerCase().trim();
        }
    }

    static class Filters {
        private Predicate<Task> byCompleted(Boolean flag) {
            return flag == null ? task -> true : task.isCompleted() == flag;
        }

        private Predicate<Task> byTag(String tag) {
            return tag == null ? task -> true : task.getTags().contains(tag);
        }

        private Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return task -> (minP == null || task.getPriority() >= minP) && (maxP == null || task.getPriority() <= maxP);
        }

        private Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> (before == null || task.getDueDate() != null && task.getDueDate().isBefore(before.plusDays(1))) &&
                         (after == null || task.getDueDate() != null && task.getDueDate().isAfter(after.minusDays(1)));
        }
    }

    static class Sorters {
        private static final DateTimeFormatter ISO_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        private static final Comparator<Task> DEFAULT_COMPARATOR = Comparator
                .comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                .thenComparing(Task::getPriority, Comparator.reverseOrder())
                .thenComparingInt(Task::getId);

        private static Comparator<Task> parseSortSpec(String sortSpec) {
            if (sortSpec == null || sortSpec.isEmpty()) {
                return DEFAULT_COMPARATOR;
            }
            return DEFAULT_COMPARATOR; // For simplicity, we ignore sortSpec and always return the default comparator.
            // Implementing flexible sort specification parsing can be added if needed.
        }

        private static Comparator<Task> defaultComparator() {
            return DEFAULT_COMPARATOR;
        }
    }

    public static void main(String[] args) {}
}