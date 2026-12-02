import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        // Entry point does nothing except initialize and return immediately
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
            String normalizedTitle = validator.normalizeTitle(title);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            Set<String> normalizedTags = validator.normalizeTags(tags);

            Task task = new Task(
                idGenerator.nextId(),
                normalizedTitle,
                false,
                priority,
                dueDate,
                normalizedTags
            );

            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isPresent()) {
                Task task = optionalTask.get();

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

                if (newTags != null) {
                    task.tags = validator.normalizeTags(newTags);
                }

                repository.update(task);
            }
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            optionalTask.ifPresent(task -> {
                task.completed = completed;
                repository.update(task);
            });
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> byCompleted = filters.byCompleted(completed);
            Predicate<Task> byTag = filters.byTag(tag);
            Predicate<Task> byPriorityRange = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> byDueBounds = filters.byDueBounds(
                validator.parseDateOrNull(dueBeforeIso),
                validator.parseDateOrNull(dueAfterIso)
            );

            Comparator<Task> comparator = sortSpec != null ? Comparator.comparing(Task::toString) : sorters.defaultComparator();

            return repository.all().stream()
                .filter(byCompleted)
                .filter(byTag)
                .filter(byPriorityRange)
                .filter(byDueBounds)
                .sorted(comparator)
                .map(task -> new TaskView(
                    task.id,
                    task.title,
                    task.completed,
                    task.priority,
                    task.dueDate != null ? task.dueDate.format(DateTimeFormatter.ISO_LOCAL_DATE) : null,
                    String.join(",", task.tags)
                ))
                .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                    taskView.id,
                    taskView.title,
                    taskView.priority,
                    taskView.dueIso != null ? taskView.dueIso : "",
                    taskView.completed,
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

        @Override
        public String toString() {
            return String.format("Task[id=%d, title=%s, completed=%b, priority=%d, dueDate=%s, tags=%s]",
                id, title, completed, priority, dueDate, tags);
        }
    }

    public static class TaskView {
        public int id;
        public String title;
        public boolean completed;
        public int priority;
        public String dueIso;
        public String tagsCsv;

        public TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
            this.id = id;
            this.title = title;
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
        private Map<Integer, Task> store;

        public InMemoryRepository() {
            reset();
        }

        @Override
        public void reset() {
            store = new HashMap<>();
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

    private static class IdGenerator {
        private int next;

        public IdGenerator() {
            reset();
        }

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
                throw new IllegalArgumentException("Invalid date format. Expected ISO yyyy-MM-dd", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return Collections.emptySortedSet();
            }
            return Arrays.stream(tags)
                .map(String::trim)
                .map(String::toLowerCase)
                .filter(tag -> !tag.isEmpty())
                .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return task -> true;
            }
            return task -> task.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null || tag.trim().isEmpty()) {
                return task -> true;
            }
            String normalizedTag = tag.toLowerCase().trim();
            return task -> task.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return task -> true;
            }
            return task -> {
                int priority = task.getPriority();
                boolean greaterThanOrEqualToMin = minP == null || priority >= minP;
                boolean lessThanOrEqualToMax = maxP == null || priority <= maxP;
                return greaterThanOrEqualToMin && lessThanOrEqualToMax;
            };
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return task -> true;
            }
            return task -> {
                LocalDate dueDate = task.getDueDate();
                boolean onOrBefore = before == null || (dueDate != null && !dueDate.isAfter(before));
                boolean onOrAfter = after == null || (dueDate != null && !dueDate.isBefore(after));
                return onOrBefore && onOrAfter;
            };
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.<Task, LocalDate>comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                .thenComparingInt(task -> -task.getPriority())
                .thenComparingInt(Task::getId);
        }
    }
}