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
            Task task = validator.validateAndNormalizeTask(title, priority, dueIso, tags);
            task.setId(idGenerator.nextId());
            repository.create(task);
            return task.getId();
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Task task = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));
            if (newTitle != null) task.setTitle(validator.normalizeTitle(newTitle));
            if (newPriority != null) validator.validatePriority(newPriority);
            task.setPriority(newPriority != null ? newPriority : task.getPriority());
            task.setDueDate(validator.parseDateOrNull(newDueIso));
            task.setTags(validator.normalizeTags(newTags));
            repository.update(task);
        }

        public void delete(int id) {
            repository.delete(id);
        }

        public void setCompleted(int id, boolean completed) {
            Task task = repository.findById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Task not found"));
            task.setCompleted(completed);
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag,
                                   String dueBeforeIso, String dueAfterIso, String sortSpec) {
            LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);

            Predicate<Task> completedPredicate = filters.byCompleted(completed);
            Predicate<Task> tagPredicate = filters.byTag(tag);
            Predicate<Task> priorityPredicate = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> duePredicate = filters.byDueBounds(dueBefore, dueAfter);

            Comparator<Task> comparator = sortSpec != null ? sorters.parseSortSpec(sortSpec) : sorters.defaultComparator();

            return repository.all().stream()
                    .filter(completedPredicate)
                    .filter(tagPredicate)
                    .filter(priorityPredicate)
                    .filter(duePredicate)
                    .sorted(comparator)
                    .map(TaskView::fromTask)
                    .collect(Collectors.toList());
        }

        public String summarize(List<TaskView> tasks) {
            return tasks.stream()
                    .map(taskView -> String.format("%d|%s|%d|%s|%b|%s",
                            taskView.id, taskView.title, taskView.priority,
                            taskView.dueIso, taskView.completed, taskView.tagsCsv))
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

        public Task() {}

        public int getId() { return id; }
        public void setId(int id) { this.id = id; }

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public boolean isCompleted() { return completed; }
        public void setCompleted(boolean completed) { this.completed = completed; }

        public int getPriority() { return priority; }
        public void setPriority(int priority) { this.priority = priority; }

        public LocalDate getDueDate() { return dueDate; }
        public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

        public Set<String> getTags() { return tags; }
        public void setTags(Set<String> tags) { this.tags = tags; }
    }

    public static class TaskView {
        private int id;
        private String title;
        private boolean completed;
        private int priority;
        private String dueIso;
        private String tagsCsv;

        private TaskView() {}

        public static TaskView fromTask(Task task) {
            TaskView view = new TaskView();
            view.id = task.getId();
            view.title = task.getTitle();
            view.completed = task.isCompleted();
            view.priority = task.getPriority();
            view.dueIso = task.getDueDate() != null ? task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE) : "";
            view.tagsCsv = task.getTags().stream().sorted().collect(Collectors.joining(","));
            return view;
        }
    }

    private interface Repository {
        void reset();
        void create(Task t);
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
        public void create(Task t) {
            store.put(t.getId(), t);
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
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        public String normalizeTitle(String title) {
            title = title.trim();
            if (title.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be null or blank");
            }
            return title;
        }

        public void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5");
            }
        }

        public LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null || dueIso.isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format, expected ISO format (yyyy-MM-dd)");
            }
        }

        public SortedSet<String> normalizeTags(String... tags) {
            return Arrays.stream(tags)
                    .map(String::trim)
                    .map(String::toLowerCase)
                    .filter(tag -> !tag.isEmpty())
                    .collect(Collectors.toCollection(TreeSet::new));
        }

        public Task validateAndNormalizeTask(String title, int priority, String dueIso, String... tags) {
            Task task = new Task();
            task.setTitle(normalizeTitle(title));
            validatePriority(priority);
            task.setPriority(priority);
            task.setDueDate(parseDateOrNull(dueIso));
            task.setTags(normalizeTags(tags));
            return task;
        }
    }

    private static class Filters {
        public Predicate<Task> byCompleted(Boolean completed) {
            if (completed == null) {
                return task -> true;
            }
            return task -> task.isCompleted() == completed;
        }

        public Predicate<Task> byTag(String tag) {
            if (tag == null || tag.isEmpty()) {
                return task -> true;
            }
            String normalizedTag = tag.trim().toLowerCase();
            return task -> task.getTags().contains(normalizedTag);
        }

        public Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return task -> true;
            }
            int minPriority = minP != null ? minP : Integer.MIN_VALUE;
            int maxPriority = maxP != null ? maxP : Integer.MAX_VALUE;
            return task -> task.getPriority() >= minPriority && task.getPriority() <= maxPriority;
        }

        public Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return task -> true;
            }
            return task -> {
                LocalDate dueDate = task.getDueDate();
                if (dueDate == null) {
                    return false;
                }
                if (before != null && dueDate.isAfter(before)) {
                    return false;
                }
                if (after != null && dueDate.isBefore(after)) {
                    return false;
                }
                return true;
            };
        }
    }

    private static class Sorters {
        public Comparator<Task> defaultComparator() {
            return Comparator.comparing((Task task) -> task.getDueDate() == null)
                    .thenComparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparingInt(task -> -task.getPriority())
                    .thenComparingInt(Task::getId);
        }

        public Comparator<Task> parseSortSpec(String sortSpec) {
            // This is a simple implementation, assuming sortSpec is a comma-separated list of fields with direction
            // Example: "dueDate:asc,priority:desc"
            Map<String, Comparator<Task>> fieldComparators = new HashMap<>();
            fieldComparators.put("id", Comparator.comparingInt(Task::getId));
            fieldComparators.put("title", Comparator.comparing(Task::getTitle));
            fieldComparators.put("completed", Comparator.comparing(Task::isCompleted));
            fieldComparators.put("priority", Comparator.comparingInt(task -> -task.getPriority()));
            fieldComparators.put("dueDate", Comparator.comparing(Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder())));

            String[] parts = sortSpec.split(",");
            Comparator<Task> result = null;
            for (String part : parts) {
                String[] fieldDir = part.split(":");
                if (fieldDir.length != 2) {
                    throw new IllegalArgumentException("Invalid sort spec: " + sortSpec);
                }
                String field = fieldDir[0].trim();
                String dir = fieldDir[1].trim();
                Comparator<Task> comparator = fieldComparators.get(field);
                if (comparator == null) {
                    throw new IllegalArgumentException("Unknown sort field: " + field);
                }
                if ("desc".equalsIgnoreCase(dir)) {
                    comparator = comparator.reversed();
                }
                if (result == null) {
                    result = comparator;
                } else {
                    result = result.thenComparing(comparator);
                }
            }
            return result;
        }
    }
}