import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        // No-op main method
    }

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
            Task task = new Task(
                    idGenerator.nextId(),
                    validator.normalizeTitle(title),
                    false,
                    validator.validatePriority(priority),
                    validator.parseDateOrNull(dueIso),
                    validator.normalizeTags(tags)
            );
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isPresent()) {
                Task existingTask = optionalTask.get();
                Task updatedTask = new Task(
                        existingTask.getId(), // ID remains immutable
                        newTitle != null ? validator.normalizeTitle(newTitle) : existingTask.getTitle(),
                        existingTask.isCompleted(),
                        newPriority != null ? validator.validatePriority(newPriority) : existingTask.getPriority(),
                        newDueIso != null ? validator.parseDateOrNull(newDueIso) : existingTask.getDueDate(),
                        newTags.length > 0 ? validator.normalizeTags(newTags) : existingTask.getTags()
                );
                repository.update(updatedTask);
            } else {
                throw new NoSuchElementException("Task with id " + id + " not found");
            }
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isPresent()) {
                Task existingTask = optionalTask.get();
                Task updatedTask = new Task(
                        existingTask.getId(),
                        existingTask.getTitle(),
                        completed,
                        existingTask.getPriority(),
                        existingTask.getDueDate(),
                        existingTask.getTags()
                );
                repository.update(updatedTask);
            } else {
                throw new NoSuchElementException("Task with id " + id + " not found");
            }
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag,
                                   String dueBeforeIso, String dueAfterIso, String sortSpec) {
            List<Task> tasks = repository.all().stream()
                    .filter(filters.byCompleted(completed))
                    .filter(filters.byTag(tag))
                    .filter(filters.byPriorityRange(minPriority, maxPriority))
                    .filter(filters.byDueBounds(
                            dueBeforeIso != null ? LocalDate.parse(dueBeforeIso) : null,
                            dueAfterIso != null ? LocalDate.parse(dueAfterIso) : null
                    ))
                    .sorted(sortSpec != null ? getCustomComparator(sortSpec) : sorters.defaultComparator())
                    .collect(Collectors.toList());

            return tasks.stream()
                    .map(task -> new TaskView(
                            task.getId(),
                            task.getTitle(),
                            task.isCompleted(),
                            task.getPriority(),
                            task.getDueDate() != null ? task.getDueDate().toString() : null,
                            String.join(",", task.getTags()))
                    )
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(task -> String.format("%d|%s|%d|%s|%b|%s",
                            task.getId(),
                            task.getTitle(),
                            task.getPriority(),
                            task.getDueIso() != null ? task.getDueIso() : "",
                            task.isCompleted(),
                            task.getTagsCsv()))
                    .collect(Collectors.joining("\n"));
        }

        private Comparator<Task> getCustomComparator(String sortSpec) {
            // Implement custom sortSpec parsing if needed
            // For now, default to the default comparator
            return sorters.defaultComparator();
        }
    }

    private static class Task {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final LocalDate dueDate;
        private final Set<String> tags;

        public Task(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = Objects.requireNonNull(title, "Title cannot be null");
            this.completed = completed;
            this.priority = priority;
            this.dueDate = dueDate;
            this.tags = Objects.requireNonNull(tags, "Tags cannot be null");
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
            return Collections.unmodifiableSet(tags);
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
            this.tagsCsv = Objects.requireNonNull(tagsCsv, "Tags CSV cannot be null");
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
        private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ISO_DATE;

        public String normalizeTitle(String title) {
            String trimmedTitle = Objects.requireNonNull(title, "Title cannot be null").trim();
            if (trimmedTitle.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be blank");
            }
            return trimmedTitle;
        }

        public int validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
            return priority;
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, dateFormatter);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format: " + dueIso, e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(tag -> Objects.requireNonNull(tag, "Tag cannot be null").trim().toLowerCase(Locale.ROOT))
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new)); // TreeSet for natural ordering
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return t -> true; // No filter applied
            }
            return t -> t.isCompleted() == flag;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null || tag.isEmpty()) {
                return t -> true; // No filter applied
            }
            String normalizedTag = tag.trim().toLowerCase(Locale.ROOT);
            return t -> t.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return t -> true; // No filter applied
            }
            return t -> (minP == null || t.getPriority() >= minP) && (maxP == null || t.getPriority() <= maxP);
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return t -> true; // No filter applied
            }
            return t -> (before == null || t.getDueDate() != null && !t.getDueDate().isAfter(before)) &&
                          (after == null || t.getDueDate() != null && !t.getDueDate().isBefore(after));
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator
                    .comparing((Task t) -> t.getDueDate() == null, Comparator.naturalOrder()) // nulls last
                    .thenComparing(Comparator.comparing((Task t) -> t.getDueDate(), Comparator.reverseOrder())) // dueDate desc
                    .thenComparingInt(Task::getPriority).reversed() // priority desc
                    .thenComparingInt(Task::getId); // id asc
        }
    }
}