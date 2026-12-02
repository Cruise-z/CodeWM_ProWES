import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        // Entry point intentionally does nothing except return immediately.
    }

    public static class API {
        private final Repository repository;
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
            validator.normalizeTitle(title);
            validator.validatePriority(priority);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            SortedSet<String> normalizedTags = validator.normalizeTags(tags);
            int id = idGenerator.nextId();
            Task task = new Task(id, title, false, priority, dueDate, normalizedTags);
            repository.create(task);
            return id;
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isPresent()) {
                Task task = optionalTask.get();
                String title = newTitle != null ? validator.normalizeTitle(newTitle) : task.getTitle();
                int priority = newPriority != null ? validator.validatePriority(newPriority) : task.getPriority();
                LocalDate dueDate = newDueIso != null ? validator.parseDateOrNull(newDueIso) : task.getDueDate();
                SortedSet<String> tags = newTags.length > 0 ? validator.normalizeTags(newTags) : task.getTags();
                Task updatedTask = new Task(task.getId(), title, task.isCompleted(), priority, dueDate, tags);
                repository.update(updatedTask);
            }
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isPresent()) {
                Task task = optionalTask.get();
                Task updatedTask = new Task(task.getId(), task.getTitle(), completed, task.getPriority(), task.getDueDate(), task.getTags());
                repository.update(updatedTask);
            }
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> byCompleted = completed != null ? filters.byCompleted(completed) : task -> true;
            Predicate<Task> byTag = tag != null ? filters.byTag(tag) : task -> true;
            Predicate<Task> byPriority = minPriority != null || maxPriority != null ? filters.byPriorityRange(minPriority, maxPriority) : task -> true;
            Predicate<Task> byDueBounds = (dueBeforeIso != null || dueAfterIso != null) ? filters.byDueBounds(
                    dueBeforeIso != null ? validator.parseDateOrNull(dueBeforeIso) : null,
                    dueAfterIso != null ? validator.parseDateOrNull(dueAfterIso) : null
            ) : task -> true;

            Comparator<Task> comparator = sortSpec == null ? sorters.defaultComparator() : Comparator.comparingInt(task -> 0);

            return repository.all().stream()
                    .filter(byCompleted.and(byTag).and(byPriority).and(byDueBounds))
                    .sorted(comparator)
                    .map(task -> new TaskView(task.getId(), task.getTitle(), task.isCompleted(),
                            task.getPriority(),
                            task.getDueDate() != null ? DateTimeFormatter.ISO_LOCAL_DATE.format(task.getDueDate()) : null,
                            String.join(",", task.getTags())))
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%s|%s",
                            taskView.id, taskView.title, taskView.priority,
                            taskView.dueIso != null ? taskView.dueIso : "",
                            taskView.completed ? "done" : "pending",
                            taskView.tagsCsv))
                    .collect(Collectors.joining(System.lineSeparator()));
        }
    }

    private static class Task {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final LocalDate dueDate;
        private final SortedSet<String> tags;

        public Task(int id, String title, boolean completed, int priority, LocalDate dueDate, SortedSet<String> tags) {
            this.id = id;
            this.title = Objects.requireNonNull(title, "Title cannot be null");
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
            this.title = Objects.requireNonNull(title, "Title cannot be null");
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
        private final Map<Integer, Task> store = new HashMap<>();
        private int nextId = 1;

        @Override
        public void reset() {
            store.clear();
            nextId = 1;
        }

        @Override
        public int create(Task t) {
            int id = nextId++;
            t = new Task(nextId, t.getTitle(), t.isCompleted(), t.getPriority(), t.getDueDate(), t.getTags());
            store.put(id, t);
            return id;
        }

        @Override
        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public void update(Task t) {
            if (store.containsKey(t.getId())) {
                store.put(t.getId(), t);
            }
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
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso.trim(), DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid ISO date format", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .filter(tag -> tag != null && !tag.trim().isEmpty())
                    .map(tag -> tag.toLowerCase(Locale.ROOT).trim())
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean completed) {
            return completed != null ? task -> completed == task.isCompleted() : task -> true;
        }

        public Predicate<Task> byTag(String tag) {
            return tag != null ? task -> validator.normalizeTags(tag).stream().anyMatch(nTag -> task.getTags().contains(nTag)) : task -> true;
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return (minP != null || maxP != null) ? task -> {
                int min = minP != null ? minP : Integer.MIN_VALUE;
                int max = maxP != null ? maxP : Integer.MAX_VALUE;
                return task.getPriority() >= min && task.getPriority() <= max;
            } : task -> true;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return (before != null || after != null) ? task -> {
                LocalDate due = task.getDueDate();
                if (due == null) {
                    return false;
                }
                boolean matchesBefore = before == null || due.isBefore(before) || due.isEqual(before);
                boolean matchesAfter = after == null || due.isAfter(after) || due.isEqual(after);
                return matchesBefore && matchesAfter;
            } : task -> true;
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.<Task, Integer>comparing(task -> Optional.ofNullable(task.getDueDate()).map(LocalDate::toEpochDay).orElse(Integer.MAX_VALUE))
                    .thenComparing(task -> -task.getPriority())
                    .thenComparing(Task::getId);
        }
    }
}