import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {

    // Runtime entry point that does nothing but initialize the application
    public static void main(String[] args) {}

    // Public static nested class that exposes the deterministic API
    public static class API {
        private static final Repository repository = new InMemoryRepository();
        private static final Validator validator = new Validator();
        private static final Filters filters = new Filters();
        private static final Sorters sorters = new Sorters();
        private static final IdGenerator idGenerator = new IdGenerator();

        // Resets the application state
        public static void reset() {
            repository.reset();
            idGenerator.reset();
        }

        // Creates a new task and returns its ID
        public static int create(String title, int priority, String dueIso, String... tags) {
            Task task = new Task(
                idGenerator.nextId(),
                validator.normalizeTitle(title),
                false,
                validator.validatePriority(priority),
                validator.parseDateOrNull(dueIso),
                validator.normalizeTags(tags)
            );
            repository.create(task);
            return task.getId();
        }

        // Edits an existing task
        public static void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isPresent()) {
                Task task = optionalTask.get();
                Task updatedTask = new Task(
                    task.getId(),
                    newTitle == null ? task.getTitle() : validator.normalizeTitle(newTitle),
                    task.isCompleted(),
                    newPriority != null ? validator.validatePriority(newPriority) : task.getPriority(),
                    newDueIso == null ? task.getDueDate() : validator.parseDateOrNull(newDueIso),
                    newTags.length == 0 ? task.getTags() : validator.normalizeTags(newTags)
                );
                repository.update(updatedTask);
            }
        }

        // Deletes a task by its ID
        public static void delete(int id) {
            repository.delete(id);
        }

        // Sets the completed status of a task
        public static void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            optionalTask.ifPresent(task -> {
                Task updatedTask = new Task(
                    task.getId(),
                    task.getTitle(),
                    completed,
                    task.getPriority(),
                    task.getDueDate(),
                    task.getTags()
                );
                repository.update(updatedTask);
            });
        }

        // Lists tasks based on various criteria and sorts them
        public static List<TaskView> list(
            Boolean completed, Integer minPriority, Integer maxPriority,
            String tag, String dueBeforeIso, String dueAfterIso, String sortSpec
        ) {
            Predicate<Task> predicate = t -> true;
            if (completed != null) predicate = predicate.and(filters.byCompleted(completed));
            if (tag != null) predicate = predicate.and(filters.byTag(tag));
            if (minPriority != null || maxPriority != null) predicate = predicate.and(filters.byPriorityRange(minPriority, maxPriority));
            if (dueBeforeIso != null || dueAfterIso != null) predicate = predicate.and(filters.byDueBounds(validator.parseDateOrNull(dueBeforeIso), validator.parseDateOrNull(dueAfterIso)));

            Comparator<Task> comparator = sorters.defaultComparator();

            return repository.all().stream()
                .filter(predicate)
                .sorted(comparator)
                .map(toTaskView())
                .collect(Collectors.toList());
        }

        // Summarizes a list of task views into a stable string format
        public static String summarize(List<TaskView> tasks) {
            StringBuilder sb = new StringBuilder();
            for (TaskView taskView : tasks) {
                if (sb.length() > 0) sb.append('\n');
                sb.append(taskView.getId()).append('|')
                    .append(taskView.getTitle()).append('|')
                    .append(taskView.getPriority()).append('|')
                    .append(taskView.getDueIso()).append('|')
                    .append(taskView.isCompleted() ? "true" : "false").append('|')
                    .append(taskView.getTagsCsv());
            }
            return sb.toString();
        }

        // Helper function to map a task to its corresponding TaskView
        private static Function<Task, TaskView> toTaskView() {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            return t -> {
                String due Iso = t.getDueDate() != null ? t.getDueDate().format(formatter) : "";
                return new TaskView(
                    t.getId(),
                    t.getTitle(),
                    t.isCompleted(),
                    t.getPriority(),
                    dueIso,
                    t.getTags().stream().collect(Collectors.joining(","))
                );
            };
        }
    }

    // Domain entity representing a task
    private static class Task {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final LocalDate dueDate;
        private final SortedSet<String> tags;

        public Task(
            int id, String title, boolean completed, int priority, LocalDate dueDate, SortedSet<String> tags) {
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
    }

    // Data transfer object representing a task view
    private static class TaskView {
        public int id;
        public String title;
        public boolean completed;
        public int priority;
        public String dueIso;
        public String tagsCsv;

        public TaskView(
            int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueIso = dueIso;
            this.tagsCsv = tagsCsv;
        }
    }

    // Repository boundary for task persistence
    private static interface Repository {
        void reset();
        void create(Task task);
        Optional<Task> findById(int id);
        void update(Task task);
        void delete(int id);
        List<Task> all();
    }

    // In-memory repository implementing the Repository interface
    private static class InMemoryRepository implements Repository {
        private Map<Integer, Task> store = new HashMap<>();

        @Override
        public void reset() {
            store.clear();
        }

        @Override
        public void create(Task task) {
            store.put(task.getId(), task);
        }

        @Override
        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public void update(Task task) {
            if (store.containsKey(task.getId())) {
                store.put(task.getId(), task);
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

    // Deterministic ID generator that resets and starts at 1
    private static class IdGenerator {
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    // Validation utilities to normalize and validate task fields
    private static class Validator {
        public String normalizeTitle(String title) {
            if (title == null) throw new IllegalArgumentException("Title cannot be null");
            String trimmedTitle = title.trim();
            if (trimmedTitle.isEmpty()) throw new IllegalArgumentException("Title cannot be empty");
            return trimmedTitle;
        }

        public int validatePriority(int priority) {
            if (priority < 1 || priority > 5) throw new IllegalArgumentException("Invalid priority: " + priority);
            return priority;
        }

        public LocalDate parseDateOrNull(String isoString) {
            if (isoString == null) return null;
            try {
                return LocalDate.parse(isoString, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid due date: " + isoString, e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) return new TreeSet<>();
            SortedSet<String> normalizedTags = new TreeSet<>();
            for (String tag : tags) {
                if (tag != null) normalizedTags.add(tag.trim().toLowerCase());
            }
            return normalizedTags;
        }
    }

    // Filtering utility predicates for task queries
    private static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) return t -> true;
            else return t -> t.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null) return t -> true;
            String lowerCaseTag = tag.trim().toLowerCase();
            return t -> t.getTags().contains(lowerCaseTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) return t -> true;
            Predicate<Task> predicate = t -> true;
            if (minP != null) predicate = predicate.and(t -> t.getPriority() >= minP);
            if (maxP != null) predicate = predicate.and(t -> t.getPriority() <= maxP);
            return predicate;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) return t -> true;
            Predicate<Task> predicate = t -> true;
            if (after != null) predicate = predicate.and(t -> t.getDueDate() != null && !t.getDueDate().isBefore(after));
            if (before != null) predicate = predicate.and(t -> t.getDueDate() != null && !t.getDueDate().isAfter(before));
            return predicate;
        }
    }

    // Sorting utility for task queries
    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            Comparator<Task> dueComparator = Comparator.comparing((Task t) -> t.getDueDate() != null)
                    .thenComparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()));
            Comparator<Task> priorityComparator = Comparator.comparingInt(Task::getPriority).reversed();
            Comparator<Task> idComparator = Comparator.comparingInt(Task::getId);
            return dueComparator.thenComparing(priorityComparator).thenComparing(idComparator);
        }
    }
}