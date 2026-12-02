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
        return;
    }

    public static class API {
        private final Repository repository;
        private final Validator validator;
        private final IdGenerator idGenerator;
        private final Filters filters;
        private final Sorters sorters;

        public API() {
            this.repository = new InMemoryRepository();
            this.validator = new Validator();
            this.idGenerator = new IdGenerator();
            this.filters = new Filters();
            this.sorters = new Sorters();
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
                if (newTitle != null) {
                    task.setTitle(validator.normalizeTitle(newTitle));
                }
                if (newPriority != null) {
                    task.setPriority(validator.validatePriority(newPriority));
                }
                if (newDueIso != null) {
                    task.setDueDate(validator.parseDateOrNull(newDueIso));
                }
                if (newTags != null && newTags.length > 0) {
                    task.setTags(validator.normalizeTags(newTags));
                }
                repository.update(task);
            } else {
                throw new IllegalArgumentException("Task not found with ID: " + id);
            }
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isPresent()) {
                Task task = optionalTask.get();
                task.setCompleted(completed);
                repository.update(task);
            } else {
                throw new IllegalArgumentException("Task not found with ID: " + id);
            }
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> filter = t -> true;
            if (completed != null) {
                filter = filter.and(filters.byCompleted(completed));
            }
            if (minPriority != null || maxPriority != null) {
                filter = filter.and(filters.byPriorityRange(minPriority, maxPriority));
            }
            if (tag != null) {
                filter = filter.and(filters.byTag(tag));
            }
            if (dueBeforeIso != null || dueAfterIso != null) {
                LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
                LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);
                filter = filter.and(filters.byDueBounds(dueBefore, dueAfter));
            }

            Comparator<Task> sorter = comparatorForSortSpec(sortSpec);

            return repository.all().stream()
                    .filter(filter)
                    .sorted(sorter)
                    .map(toTaskView())
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%s|%s",
                            taskView.id,
                            taskView.title,
                            taskView.priority,
                            Optional.ofNullable(taskView.dueIso).orElse(""),
                            taskView.completed ? "true" : "false",
                            String.join(",", taskView.tagsCsv)))
                    .collect(Collectors.joining(System.lineSeparator()));
        }

        private Comparator<Task> comparatorForSortSpec(String sortSpec) {
            if (sortSpec == null || sortSpec.isEmpty()) {
                return sorters.defaultComparator();
            }
            // Parse custom comparator if needed, default for now.
            return sorters.defaultComparator();
        }

        private Function<Task, TaskView> toTaskView() {
            return t -> new TaskView(
                    t.getId(),
                    t.getTitle(),
                    t.isCompleted(),
                    t.getPriority(),
                    t.getDueDate().toString(), // ISO format
                    String.join(",", t.getTags())
            );
        }
    }

    static class Task {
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

    static class TaskView {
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

    interface Repository {
        void reset();
        int create(Task t);
        Optional<Task> findById(int id);
        void update(Task t);
        void delete(int id);
        List<Task> all();
    }

    static class InMemoryRepository implements Repository {
        private Map<Integer, Task> store = new HashMap<>();

        @Override
        public void reset() {
            store.clear();
        }

        @Override
        public int create(Task t) {
            int id = t.getId();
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
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        public String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or empty.");
            }
            return title.trim();
        }

        public int validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5.");
            }
            return priority;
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
            if (tags == null) {
                return new TreeSet<>();
            }
            return Arrays.stream(tags)
                    .filter(Objects::nonNull)
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .map(String::toLowerCase)
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    static class Filters {
        public Predicate<Task> byCompleted(Boolean completed) {
            return t -> completed == null || t.isCompleted() == completed;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null || tag.isEmpty()) {
                return t -> true;
            }
            String normTag = tag.toLowerCase().trim();
            return t -> t.getTags().stream().anyMatch(normTag::equals);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return t -> true;
            }
            return t -> (minP == null || t.getPriority() >= minP) && (maxP == null || t.getPriority() <= maxP);
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return t -> true;
            }
            return t -> (before == null || t.getDueDate().compareTo(before) <= 0) &&
                        (after == null || t.getDueDate().compareTo(after) >= 0);
        }
    }

    static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.<Task, LocalDate>comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing((Task t) -> -t.getPriority()) // Priority descending
                    .thenComparing(Task::getId);
        }
    }
}