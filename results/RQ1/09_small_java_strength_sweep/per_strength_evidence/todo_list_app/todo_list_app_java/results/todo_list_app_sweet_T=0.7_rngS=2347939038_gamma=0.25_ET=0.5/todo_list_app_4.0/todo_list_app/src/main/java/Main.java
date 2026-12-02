import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static class API {
        private static final Repository repository = new InMemoryRepository();
        private static final IdGenerator idGenerator = new IdGenerator();
        private static final Validator validator = new Validator();
        private static final Filters filters = new Filters();
        private static final Sorters sorters = new Sorters();

        public static void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public static int create(String title, int priority, String dueIso, String... tags) {
            validator.validatePriority(priority);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            Set<String> normalizedTags = validator.normalizeTags(tags);
            Task task = new Task(idGenerator.nextId(), title, false, priority, dueDate, normalizedTags);
            return repository.create(task);
        }

        public static void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task with id " + id + " not found");
            }
            Task task = optionalTask.get();
            task.setTitle(validator.normalizeTitle(newTitle));
            if (newPriority != null) {
                validator.validatePriority(newPriority);
                task.setPriority(newPriority);
            }
            task.setDueDate(validator.parseDateOrNull(newDueIso));
            task.setTags(validator.normalizeTags(newTags));
            repository.update(task);
        }

        public static void delete(int id) {
            repository.delete(id);
        }

        public static void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task with id " + id + " not found");
            }
            Task task = optionalTask.get();
            task.setCompleted(completed);
            repository.update(task);
        }

        public static List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);

            Predicate<Task> byCompleted = (completed == null) ? t -> true : filters.byCompleted(completed);
            Predicate<Task> byTag = (tag == null || tag.isEmpty()) ? t -> true : filters.byTag(tag);
            Predicate<Task> byPriorityRange = (minPriority == null && maxPriority == null) ? t -> true : filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> byDueBounds = (dueBefore == null && dueAfter == null) ? t -> true : filters.byDueBounds(dueBefore, dueAfter);

            Comparator<Task> comparator = sorters.defaultComparator();

            return repository.all().stream()
                    .filter(byCompleted)
                    .filter(byTag)
                    .filter(byPriorityRange)
                    .filter(byDueBounds)
                    .sorted(comparator)
                    .map(TaskView::fromTask)
                    .collect(Collectors.toList());
        }

        public static String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%s|%s",
                            taskView.id,
                            taskView.title,
                            taskView.priority,
                            Optional.ofNullable(taskView.dueIso).orElse(""),
                            taskView.completed ? "true" : "false",
                            taskView.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }
    }

    public static class Task {
        private final int id;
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

        public void setTitle(String title) {
            this.title = title;
        }

        public boolean isCompleted() {
            return completed;
        }

        public void setCompleted(boolean completed) {
            this.completed = completed;
        }

        public int getPriority() {
            return priority;
        }

        public void setPriority(int priority) {
            this.priority = priority;
        }

        public LocalDate getDueDate() {
            return dueDate;
        }

        public void setDueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
        }

        public Set<String> getTags() {
            return tags;
        }

        public void setTags(Set<String> tags) {
            this.tags = tags;
        }
    }

    public static class TaskView {
        public int id;
        public String title;
        public boolean completed;
        public int priority;
        public String dueIso;
        public String tagsCsv;

        private TaskView(Task task) {
            this.id = task.getId();
            this.title = task.getTitle();
            this.completed = task.isCompleted();
            this.priority = task.getPriority();
            this.dueIso = (task.getDueDate() != null) ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : null;
            this.tagsCsv = String.join(",", task.getTags());
        }

        public static TaskView fromTask(Task task) {
            return new TaskView(task);
        }
    }

    private static class Repository {
        abstract void reset();

        abstract int create(Task t);

        abstract Optional<Task> findById(int id);

        abstract void update(Task t);

        abstract void delete(int id);

        abstract List<Task> all();
    }

    private static class InMemoryRepository extends Repository {
        private final Map<Integer, Task> store = new HashMap<>();

        @Override
        void reset() {
            store.clear();
        }

        @Override
        int create(Task t) {
            store.put(t.getId(), t);
            return t.getId();
        }

        @Override
        Optional<Task> findById(int id) {
            return Optional.ofNullable(store.get(id));
        }

        @Override
        void update(Task t) {
            store.put(t.getId(), t);
        }

        @Override
        void delete(int id) {
            store.remove(id);
        }

        @Override
        List<Task> all() {
            return new ArrayList<>(store.values());
        }
    }

    private static class IdGenerator {
        private int next = 1;

        void reset() {
            next = 1;
        }

        int nextId() {
            return next++;
        }
    }

    private static class Validator {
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
                throw new IllegalArgumentException("Invalid date format, expected yyyy-MM-dd", e);
            }
        }

        SortedSet<String> normalizeTags(String... tags) {
            Set<String> tagSet = Arrays.stream(tags)
                    .map(s -> s.toLowerCase().trim())
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
            return Collections.unmodifiableSortedSet(tagSet);
        }
    }

    private static class Filters {
        Predicate<Task> byCompleted(Boolean flag) {
            return task -> flag.equals(task.isCompleted());
        }

        Predicate<Task> byTag(String tag) {
            Set<String> normalizedTagSet = new Validator().normalizeTags(tag);
            return task -> task.getTags().stream().anyMatch(normalizedTagSet::contains);
        }

        Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return task -> (minP == null || task.getPriority() >= minP) && (maxP == null || task.getPriority() <= maxP);
        }

        Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return task -> (before == null || task.getDueDate() != null && !task.getDueDate().isAfter(before)) &&
                         (after == null || task.getDueDate() != null && !task.getDueDate().isBefore(after));
        }
    }

    private static class Sorters {
        Comparator<Task> defaultComparator() {
            return Comparator
                    .comparing((Task t) -> t.getDueDate(), Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparingInt((Task t) -> -t.getPriority())
                    .thenComparingInt(Task::getId);
        }
    }

    public static void main(String[] args) {
        // Bootstrap any necessary state here if needed. This function should return immediately.
    }
}