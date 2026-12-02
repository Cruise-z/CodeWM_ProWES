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

        public void reset() {
            repository.reset();
            idGenerator.reset();
        }

        public int create(String title, int priority, String dueIso, String... tags) {
            Validator.validatePriority(priority);
            LocalDate dueDate = Validator.parseDateOrNull(dueIso);
            Set<String> normalizedTags = Validator.normalizeTags(tags);
            Task task = new Task(idGenerator.nextId(), title, false, priority, dueDate, normalizedTags);
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Task not found"));
            if (newPriority != null) {
                Validator.validatePriority(newPriority);
                task.setPriority(newPriority);
            }
            if (newTitle != null) {
                task.setTitle(newTitle);
            }
            if (newDueIso != null) {
                task.setDueDate(Validator.parseDateOrNull(newDueIso));
            }
            if (newTags != null) {
                task.setTags(Validator.normalizeTags(newTags));
            }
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
            Predicate<Task> byCompleted = Filters.byCompleted(completed);
            Predicate<Task> byTag = Filters.byTag(tag);
            Predicate<Task> byPriorityRange = Filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> byDueBounds = Filters.byDueBounds(Validator.parseDateOrNull(dueBeforeIso), Validator.parseDateOrNull(dueAfterIso));

            Comparator<Task> comparator = sortSpec != null ? Sorters.createComparator(sortSpec) : Sorters.defaultComparator();

            return repository.all().stream()
                    .filter(byCompleted)
                    .filter(byTag)
                    .filter(byPriorityRange)
                    .filter(byDueBounds)
                    .sorted(comparator)
                    .map(this::toTaskView)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                            taskView.id,
                            taskView.title,
                            taskView.priority,
                            Optional.ofNullable(taskView.dueIso).orElse(""),
                            taskView.completed,
                            taskView.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }

        private TaskView toTaskView(Task task) {
            return new TaskView(task.getId(),
                    task.getTitle(),
                    task.isCompleted(),
                    task.getPriority(),
                    task.getDueDate() != null ? DateTimeFormatter.ISO_LOCAL_DATE.format(task.getDueDate()) : null,
                    String.join(",", task.getTags()));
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
            this.tags = new TreeSet<>(tags);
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
            return Collections.unmodifiableSet(tags);
        }

        public void setTags(Set<String> tags) {
            this.tags = new TreeSet<>(tags);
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

    public static class Repository {
        public void reset() {
            throw new UnsupportedOperationException("Implement in subclass");
        }

        public int create(Task t) {
            throw new UnsupportedOperationException("Implement in subclass");
        }

        public Optional<Task> findById(int id) {
            throw new UnsupportedOperationException("Implement in subclass");
        }

        public void update(Task t) {
            throw new UnsupportedOperationException("Implement in subclass");
        }

        public void delete(int id) {
            throw new UnsupportedOperationException("Implement in subclass");
        }

        public List<Task> all() {
            throw new UnsupportedOperationException("Implement in subclass");
        }
    }

    public static class InMemoryRepository implements Repository {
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

    public static class IdGenerator {
        private int next = 1;

        public void reset() {
            next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    public static class Validator {
        public static String normalizeTitle(String title) {
            return Optional.ofNullable(title).map(String::strip).orElse("");
        }

        public static void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Invalid priority");
            }
        }

        public static LocalDate parseDateOrNull(String dueIso) {
            try {
                return Optional.ofNullable(dueIso).map(DateTimeFormatter.ISO_LOCAL_DATE::parse).orElse(null);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format");
            }
        }

        public static SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(String::strip)
                    .map(String::toLowerCase)
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    public static class Filters {
        public static Predicate<Task> byCompleted(Boolean flag) {
            return flag == null ? t -> true : t -> t.isCompleted() == flag;
        }

        public static Predicate<Task> byTag(String tag) {
            Set<String> normalizedTags = Validator.normalizeTags(tag);
            return normalizedTags.isEmpty() ? t -> true : t -> t.getTags().containsAll(normalizedTags);
        }

        public static Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            return minP == null && maxP == null ? t -> true :
                    t -> (minP == null || t.getPriority() >= minP) && (maxP == null || t.getPriority() <= maxP);
        }

        public static Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            return before == null && after == null ? t -> true :
                    t -> (before == null || (t.getDueDate() != null && !t.getDueDate().isAfter(before))) &&
                            (after == null || (t.getDueDate() != null && !t.getDueDate().isBefore(after)));
        }
    }

    public static class Sorters {
        public static Comparator<Task> defaultComparator() {
            return Comparator
                    .comparing((Task t) -> t.getDueDate(), Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing((Task t) -> -t.getPriority())
                    .thenComparing(Task::getId);
        }

        public static Comparator<Task> createComparator(String sortSpec) {
            // Implement sortSpec parsing here if needed
            return defaultComparator();
        }
    }

    public static void main(String[] args) {
        // Bootstrap code if any
    }
}