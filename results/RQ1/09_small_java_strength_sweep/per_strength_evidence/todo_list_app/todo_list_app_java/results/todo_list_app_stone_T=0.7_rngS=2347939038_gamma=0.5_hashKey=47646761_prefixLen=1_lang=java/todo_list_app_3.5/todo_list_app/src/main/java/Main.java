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
            validator.validatePriority(priority);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            Set<String> normalizedTags = validator.normalizeTags(tags);
            Task task = new Task(
                    idGenerator.nextId(),
                    validator.normalizeTitle(title),
                    false,
                    priority,
                    dueDate,
                    normalizedTags
            );
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> taskOptional = repository.findById(id);
            if (!taskOptional.isPresent()) {
                throw new IllegalArgumentException("Task with ID " + id + " does not exist.");
            }
            Task task = taskOptional.get();
            if (newPriority != null) {
                validator.validatePriority(newPriority);
                task.priority = newPriority;
            }
            if (newTitle != null) {
                task.title = validator.normalizeTitle(newTitle);
            }
            if (newDueIso != null) {
                task.dueDate = validator.parseDateOrNull(newDueIso);
            }
            if (newTags != null && newTags.length > 0) {
                task.tags = validator.normalizeTags(newTags);
            }
            repository.update(task);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> taskOptional = repository.findById(id);
            if (!taskOptional.isPresent()) {
                throw new IllegalArgumentException("Task with ID " + id + " does not exist.");
            }
            Task task = taskOptional.get();
            task.completed = completed;
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);
            List<Predicate<Task>> predicates = new ArrayList<>();
            if (completed != null) {
                predicates.add(filters.byCompleted(completed));
            }
            if (minPriority != null || maxPriority != null) {
                predicates.add(filters.byPriorityRange(minPriority, maxPriority));
            }
            if (tag != null) {
                predicates.add(filters.byTag(tag));
            }
            if (dueBefore != null || dueAfter != null) {
                predicates.add(filters.byDueBounds(dueBefore, dueAfter));
            }

            Comparator<Task> comparator = sorters.defaultComparator();
            return repository.all().stream()
                    .filter(predicates.stream().reduce(x -> true, Predicate::and))
                    .sorted(comparator)
                    .map(TaskView::fromTask)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%s|%s",
                            taskView.id,
                            taskView.title,
                            taskView.priority,
                            Optional.ofNullable(taskView.dueIso).orElse("null"),
                            taskView.completed ? "true" : "false",
                            taskView.tagsCsv
                    ))
                    .collect(Collectors.joining("\n"));
        }
    }

    private static class Task {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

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
    }

    private static class TaskView {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private String dueIso;
        private String tagsCsv;

        private TaskView() {}

        private static TaskView fromTask(Task task) {
            TaskView view = new TaskView();
            view.id = task.getId();
            view.title = task.getTitle();
            view.completed = task.isCompleted();
            view.priority = task.getPriority();
            if (task.getDueDate() != null) {
                view.dueIso = task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE);
            }
            view.tagsCsv = String.join(",", task.getTags());
            return view;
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
        private final Map<Integer, Task> store;

        public InMemoryRepository() {
            this.store = new TreeMap<>();
        }

        @Override
        public void reset() {
            store.clear();
        }

        @Override
        public int create(Task t) {
            int id = t.getId();
            if (store.containsKey(id)) {
                throw new IllegalStateException("Task with ID " + id + " already exists.");
            }
            store.put(id, t);
            return id;
        }

        @Override
        public Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        public void update(Task t) {
            int id = t.getId();
            if (!store.containsKey(id)) {
                throw new IllegalArgumentException("Task with ID " + id + " does not exist.");
            }
            store.put(id, t);
        }

        @Override
        public void delete(int id) {
            if (!store.containsKey(id)) {
                throw new IllegalArgumentException("Task with ID " + id + " does not exist.");
            }
            store.remove(id);
        }

        @Override
        public List<Task> all() {
            return new ArrayList<>(store.values());
        }
    }

    private static class IdGenerator {
        private int next;

        public IdGenerator() {
            this.reset();
        }

        public void reset() {
            this.next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    private static class Validator {
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
        private static final int MIN_PRIORITY = 1;
        private static final int MAX_PRIORITY = 5;

        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or empty.");
            }
            return title.trim();
        }

        public void validatePriority(int priority) {
            if (priority < MIN_PRIORITY || priority > MAX_PRIORITY) {
                throw new IllegalArgumentException("Priority must be between " + MIN_PRIORITY + " and " + MAX_PRIORITY + ".");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso.trim(), DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid ISO date format: " + dueIso, e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .filter(tag -> tag != null && !tag.trim().isEmpty())
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean completed) {
            return task -> completed == null || task.isCompleted() == completed;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null || tag.isEmpty()) {
                return x -> true;
            }
            String normalizedTag = tag.toLowerCase().trim();
            return task -> task.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return task -> {
                int taskPriority = task.getPriority();
                boolean withinMin = minP == null || taskPriority >= minP;
                boolean withinMax = maxP == null || taskPriority <= maxP;
                return withinMin && withinMax;
            };
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> {
                LocalDate taskDueDate = task.getDueDate();
                boolean withinBefore = before == null || (taskDueDate != null && !taskDueDate.isAfter(before));
                boolean withinAfter = after == null || (taskDueDate != null && !taskDueDate.isBefore(after));
                return withinBefore && withinAfter;
            };
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.<Task, LocalDate>comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing((Task t) -> -t.getPriority())
                    .thenComparing(Task::getId);
        }
    }
}