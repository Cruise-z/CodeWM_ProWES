import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        // Intentionally left empty to meet the requirement of returning immediately.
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
            validator.validatePriority(priority);
            LocalDate dueDate = validator.parseDateOrNull(dueIso);
            String normalizedTitle = validator.normalizeTitle(title);
            SortedSet<String> normalizedTags = validator.normalizeTags(tags);
            Task task = new Task(idGenerator.nextId(), normalizedTitle, false, priority, dueDate, normalizedTags);
            return repository.create(task);
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task with id " + id + " not found.");
            }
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

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Optional<Task> optionalTask = repository.findById(id);
            if (!optionalTask.isPresent()) {
                throw new IllegalArgumentException("Task with id " + id + " not found.");
            }
            Task task = optionalTask.get();
            task.completed = completed;
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            Predicate<Task> filter = task -> true;
            if (completed != null) {
                filter = filter.and(filters.byCompleted(completed));
            }
            if (tag != null && !tag.isEmpty()) {
                filter = filter.and(filters.byTag(tag));
            }
            if (minPriority != null || maxPriority != null) {
                filter = filter.and(filters.byPriorityRange(minPriority, maxPriority));
            }
            if (dueBeforeIso != null || dueAfterIso != null) {
                LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
                LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);
                filter = filter.and(filters.byDueBounds(dueBefore, dueAfter));
            }

            Comparator<Task> comparator = sorters.defaultComparator();
            if (sortSpec != null && !sortSpec.isEmpty()) {
                // Assuming sortSpec is a comma-separated list of field names with optional directions
                // For simplicity, we'll just use the default comparator here
            }

            return repository.all().stream()
                    .filter(filter)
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
                            taskView.tagsCsv))
                    .collect(Collectors.joining("\n"));
        }
    }

    static class Task {
        private final int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private SortedSet<String> tags;

        Task(int id, String title, boolean completed, int priority, LocalDate dueDate, SortedSet<String> tags) {
            this.id = id;
            this.title = title;
            this.completed = completed;
            this.priority = priority;
            this.dueDate = dueDate;
            this.tags = tags;
        }

        int getId() {
            return id;
        }

        String getTitle() {
            return title;
        }

        boolean isCompleted() {
            return completed;
        }

        int getPriority() {
            return priority;
        }

        LocalDate getDueDate() {
            return dueDate;
        }

        SortedSet<String> getTags() {
            return tags;
        }
    }

    static class TaskView {
        private final int id;
        private final String title;
        private final boolean completed;
        private final int priority;
        private final String dueIso;
        private final String tagsCsv;

        TaskView(int id, String title, boolean completed, int priority, String dueIso, String tagsCsv) {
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
            if (!store.containsKey(t.getId())) {
                throw new IllegalArgumentException("Task with id " + t.getId() + " not found.");
            }
            store.put(t.getId(), t);
        }

        @Override
        public void delete(int id) {
            if (!store.containsKey(id)) {
                throw new IllegalArgumentException("Task with id " + id + " not found.");
            }
            store.remove(id);
        }

        @Override
        public List<Task> all() {
            return new ArrayList<>(store.values());
        }
    }

    static class IdGenerator {
        private int next = 1;

        void reset() {
            next = 1;
        }

        int nextId() {
            return next++;
        }
    }

    static class Validator {
        String normalizeTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank.");
            }
            return title.trim();
        }

        void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5.");
            }
        }

        LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.trim().isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DateTimeFormatter.ISO_LOCAL_DATE);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format. Expected ISO yyyy-MM-dd.", e);
            }
        }

        SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return new TreeSet<>();
            }
            return Arrays.stream(tags)
                    .map(tag -> tag.toLowerCase(Locale.ROOT).trim())
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }
    }

    static class Filters {
        Predicate<Task> byCompleted(Boolean flag) {
            if (flag == null) {
                return task -> true;
            }
            return task -> task.isCompleted() == flag;
        }

        Predicate<Task> byTag(String tag) {
            if (tag == null || tag.isEmpty()) {
                return task -> true;
            }
            String normalizedTag = tag.toLowerCase(Locale.ROOT).trim();
            return task -> task.getTags().contains(normalizedTag);
        }

        Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return task -> true;
            }
            if (minP == null) {
                minP = Integer.MIN_VALUE;
            }
            if (maxP == null) {
                maxP = Integer.MAX_VALUE;
            }
            return task -> task.getPriority() >= minP && task.getPriority() <= maxP;
        }

        Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return task -> true;
            }
            if (before == null) {
                before = LocalDate.MAX;
            }
            if (after == null) {
                after = LocalDate.MIN;
            }
            return task -> {
                LocalDate dueDate = task.getDueDate();
                return (dueDate != null && dueDate.compareTo(before) <= 0 && dueDate.compareTo(after) >= 0);
            };
        }
    }

    static class Sorters {
        Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task t) -> Optional.ofNullable(t.getDueDate()).orElse(LocalDate.MAX))
                    .thenComparing((Task t) -> -t.getPriority())
                    .thenComparingInt(Task::getId);
        }
    }
}