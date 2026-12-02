
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        // Initialization code if necessary
    }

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
            Set<String> normalizedTags = validator.normalizeTags(tags);
            Task task = new Task(idGenerator.nextId(), validator.normalizeTitle(title), false, priority, dueDate, normalizedTags);
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            validator.validatePriority(newPriority);
            LocalDate newDueDate = validator.parseDateOrNull(newDueIso);
            Set<String> newNormalizedTags = validator.normalizeTags(newTags);
            Task task = new Task(id, validator.normalizeTitle(newTitle), false, newPriority, newDueDate, newNormalizedTags);
            repository.update(task);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Task not found"));
            task.setCompleted(completed);
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> filterByCompleted = filters.byCompleted(completed);
            Predicate<Task> filterByTag = filters.byTag(tag);
            Predicate<Task> filterByPriorityRange = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> filterByDueBounds = filters.byDueBounds(
                    validator.parseDateOrNull(dueBeforeIso),
                    validator.parseDateOrNull(dueAfterIso)
            );

            Comparator<Task> comparator = sortSpec != null ? Sorters.fromString(sortSpec) : sorters.defaultComparator();

            return repository.all().stream()
                    .filter(filterByCompleted)
                    .filter(filterByTag)
                    .filter(filterByPriorityRange)
                    .filter(filterByDueBounds)
                    .sorted(comparator)
                    .map(TaskView::fromTask)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                            taskView.getId(),
                            taskView.getTitle(),
                            taskView.getPriority(),
                            taskView.getDueIso(),
                            taskView.isCompleted(),
                            taskView.getTagsCsv()))
                    .collect(Collectors.joining("\n"));
        }
    }

    static class Task {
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
            this.tags = new TreeSet<>(tags);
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

        public void setCompleted(boolean completed) {
            this.completed = completed;
        }
    }

    static class TaskView {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final String dueIso;
        private final String tagsCsv;

        private TaskView(Task task) {
            this.id = task.getId();
            this.title = task.getTitle();
            this.completed = task.isCompleted();
            this.priority = task.getPriority();
            this.dueIso = task.getDueDate() != null ? task.getDueDate().toString() : "";
            this.tagsCsv = String.join(",", task.getTags());
        }

        public static TaskView fromTask(Task task) {
            return new TaskView(task);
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

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    static class Validator {
        public static DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        public String normalizeTitle(String title) {
            return Objects.requireNonNullElse(title, "").trim();
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            try {
                return dueIso != null ? LocalDate.parse(dueIso.trim(), FORMATTER) : null;
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format, expected ISO format (yyyy-MM-dd)", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(String::strip)
                    .map(String::toLowerCase)
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    static class Filters {
        public static Predicate<Task> alwaysTrue = task -> true;

        public Predicate<Task> byCompleted(Boolean flag) {
            return flag == null ? alwaysTrue : task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            return tag == null ? alwaysTrue : task -> task.getTags().contains(tag.toLowerCase().trim());
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) return alwaysTrue;
            if (minP == null) minP = Integer.MIN_VALUE;
            if (maxP == null) maxP = Integer.MAX_VALUE;
            return task -> task.getPriority() >= minP && task.getPriority() <= maxP;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) return alwaysTrue;
            if (before == null) before = LocalDate.ofYearDay(Integer.MAX_VALUE, 1);
            if (after == null) after = LocalDate.ofYearDay(Integer.MIN_VALUE, 1);
            return task -> (task.getDueDate() != null && task.getDueDate().compareTo(before) <= 0 &&
                    task.getDueDate().compareTo(after) >= 0);
        }
    }

    static class Sorters {
        private static DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        public static Comparator<Task> defaultComparator() {
            return Comparator.comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing(Task::getPriority, Comparator.reverseOrder())
                    .thenComparingInt(Task::getId);
        }

        public static Comparator<Task> fromString(String spec) {
            // Implement this method based on your specification needs.
            // It's a simplification for now since no additional specification is provided in context.
            return defaultComparator();
        }
    }
}