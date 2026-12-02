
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
            String normalizedNewTitle = newTitle != null ? validator.normalizeTitle(newTitle) : null;
            Set<String> normalizedNewTags = newTags != null ? validator.normalizeTags(newTags) : null;

            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task with id " + id + " not found");
            }

            Task task = optionalTask.get();
            Task updatedTask = new Task(task.getId(),
                    normalizedNewTitle != null ? normalizedNewTitle : task.getTitle(),
                    task.isCompleted(),
                    newPriority != null ? newPriority : task.getPriority(),
                    newDueDate != null ? newDueDate : task.getDueDate(),
                    normalizedNewTags != null ? normalizedNewTags : task.getTags());
            repository.update(updatedTask);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task with id " + id + " not found");
            }
            Task task = optionalTask.get();
            Task updatedTask = new Task(task.getId(), task.getTitle(), completed, task.getPriority(), task.getDueDate(), task.getTags());
            repository.update(updatedTask);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);
            Predicate<Task> byCompleted = filters.byCompleted(completed);
            Predicate<Task> byTag = filters.byTag(tag);
            Predicate<Task> byPriorityRange = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> byDueBounds = filters.byDueBounds(dueBefore, dueAfter);

            Comparator<Task> sortBy = sortSpec != null ? Sorters.compileSortSpec(sortSpec) : sorters.defaultComparator();

            List<Task> tasks = repository.all();
            return tasks.stream()
                    .filter(byCompleted.and(byTag.and(byPriorityRange.and(byDueBounds))))
                    .sorted(sortBy)
                    .map(TaskView::new)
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

    public static class Task {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final LocalDate dueDate;
        private final Set<String> tags;

        public Task(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueDate = dueDate;
            this.tags = Collections.unmodifiableSet(tags);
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

    public static class TaskView {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final String dueIso;
        private final String tagsCsv;

        public TaskView(Task task) {
            this.id = task.getId();
            this.title = task.getTitle();
            this.completed = task.isCompleted();
            this.priority = task.getPriority();
            this.dueIso = task.getDueDate() != null ? task.getDueDate().toString() : null;
            this.tagsCsv = String.join(",", task.getTags());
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
        private final Map<Integer, Task> store;

        public InMemoryRepository() {
            this.store = new HashMap<>();
        }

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
        private int next;

        public IdGenerator() {
            this.next = 1;
        }

        public void reset() {
            this.next = 1;
        }

        public int nextId() {
            return next++;
        }
    }

    private static class Validator {
        public static DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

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
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso.trim(), FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format, expected ISO YYYY-MM-DD", e);
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return new TreeSet<>();
            }
            return Arrays.stream(tags)
                    .map(tag -> tag.trim().toLowerCase(Locale.ROOT))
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
            String normalizedTag = new Validator().normalizeTags(tag).first();
            return task -> task.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return task -> true;
            }
            Validator validator = new Validator();
            validator.validatePriority(minP != null ? minP : maxP);
            validator.validatePriority(maxP != null ? maxP : minP);
            return task -> (minP == null || task.getPriority() >= minP) && (maxP == null || task.getPriority() <= maxP);
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return task -> true;
            }
            return task -> (before == null || (task.getDueDate() != null && !task.getDueDate().isAfter(before))) &&
                         (after == null || (task.getDueDate() != null && !task.getDueDate().isBefore(after)));
        }
    }

    private static class Sorters {
        public static DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task task) -> (task.getDueDate() != null ? task.getDueDate().toString() : ""), Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing(task -> -task.getPriority())
                    .thenComparing(task -> task.getId());
        }

        public static Comparator<Task> compileSortSpec(String spec) {
            // Implement this method based on sortSpec logic if needed
            return defaultComparator();
        }
    }

    public static void main(String[] args) {
        // Thin entry point, intended to return immediately
    }
}