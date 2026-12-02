import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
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
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            String normalizedTitle = validator.normalizeTitle(title);
            Set<String> normalizedTags = validator.normalizeTags(tags);
            Task task = new Task(idGenerator.nextId(), normalizedTitle, false, priority, dueDate, normalizedTags);
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            validator.validatePriority(newPriority);
            LocalDate newDueDate = validator.parseDateOrNull(newDueIso);
            String normalizedNewTitle = validator.normalizeTitle(newTitle);
            Set<String> normalizedNewTags = validator.normalizeTags(newTags);
            Task task = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Task not found"));
            Task updatedTask = new Task(task.getId(), normalizedNewTitle, task.isCompleted(), newPriority, newDueDate, normalizedNewTags);
            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Task not found"));
            Task updatedTask = new Task(task.getId(), task.getTitle(), completed, task.getPriority(), task.getDueDate(), task.getTags());
            repository.update(updatedTask);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
           (LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);
            Predicate<Task> completedPredicate = filters.byCompleted(completed);
            Predicate<Task> tagPredicate = filters.byTag(tag);
            Predicate<Task> priorityPredicate = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> duePredicate = filters.byDueBounds(dueBefore, dueAfter);

            Comparator<Task> comparator = sortSpec != null ? Sorters.compileFromString(sortSpec) : sorters.defaultComparator();

            return repository.all().stream()
                    .filter(completedPredicate)
                    .filter(tagPredicate)
                    .filter(priorityPredicate)
                    .filter(duePredicate)
                    .sorted(comparator)
                    .map(TaskView::fromTask)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(view -> String.format("%d|%s|%d|%s|%s|%s",
                            view.id, view.title, view.priority,
                            isNotNull(view.dueIso) ? view.dueIso : "?",
                            view.completed ? "T" : "F",
                            isNotNull(view.tagsCsv) ? view.tagsCsv : ""))
                    .collect(Collectors.joining("\n"));
        }

        private boolean isNotNull(String str) {
            return str != null && !str.isEmpty();
        }
    }

    static class Task {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final LocalDate dueDate;
        private final Set<String> tags;

        Task(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueDate = dueDate;
            this.tags = new TreeSet<>(tags);
        }

        int getId() {
            return id;
        }

        String getTitle() {
            return title;
        }

        boolean isCompleted() {
            return completed;
        }

        int getPriority() {
            return priority;
        }

        LocalDate getDueDate() {
            return dueDate;
        }

        Set<String> getTags() {
            return tags;
        }
    }

    static class TaskView {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final String dueIso;
        private final String tagsCsv;

        TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }

        static TaskView fromTask(Task task) {
            return new TaskView(
                    task.getId(),
                    task.getTitle(),
                    task.isCompleted(),
                    task.getPriority(),
                    task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : null,
                    String.join(",", task.getTags())
            );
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

        void reset() {
            next = 1;
        }

        int nextId() {
            return next++;
        }
    }

    static class Validator {
        String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title.trim();
        }

        void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso.trim(), DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format, expected isoLocalDate. Provided: " + dueIso);
            }
        }

        SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(s -> s.trim().toLowerCase(Locale.ROOT))
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    static class Filters {
        Predicate<Task> byCompleted(Boolean flag) {
            return flag == null ? ((task) -> true) : (task -> task.isCompleted() == flag);
        }

        Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return (task) -> true;
            }
            String normalizedTag = tag.trim().toLowerCase(Locale.ROOT);
            return (task -> task.getTags().contains(normalizedTag));
        }

        Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return byOptionalRange(Function.identity(), minP, maxP);
        }

        Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return byOptionalRange(Task::getDueDate, after, before);
        }

        private <T extends Comparable<T>> Predicate<Task> byOptionalRange(Function<Task, T> extract, T min, T max) {
            if (min == null && max == null) {
                return (task) -> true;
            }
            if (min == null) {
                return (task) -> (extract.apply(task) != null && extract.apply(task).compareTo(max) <= 0);
            }
            if (max == null) {
                return (task) -> (extract.apply(task) != null && extract.apply(task).compareTo(min) >= 0);
            }
            return (task) -> (extract.apply(task) != null && extract.apply(task).compareTo(min) >= 0 && extract.apply(task).compareTo(max) <= 0);
        }
    }

    static class Sorters {
        Comparator<Task> defaultComparator() {
            return Comparator.<Task, LocalDate>comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing(task -> -task.getPriority())
                    .thenComparing(task -> task.getId());
        }

        static Comparator<Task> compileFromString(String sortSpec) {
            // Implement this for non-default comparator if needed
            return null;
        }
    }

    public static void main(String[] args) {
        // Initialization - minimal to ensure correctness of behavior and idempotence for headless unit tests, etc.
    }
}