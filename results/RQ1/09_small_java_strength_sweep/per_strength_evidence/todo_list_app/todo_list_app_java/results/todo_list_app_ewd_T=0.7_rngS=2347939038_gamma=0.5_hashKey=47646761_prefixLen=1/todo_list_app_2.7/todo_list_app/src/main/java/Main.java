import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Main {

    static class API {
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
            Set<String> normalizedTags = validator.normalizeTags(tags);
            int id = idGenerator.nextId();
            Task task = new Task(id, validator.normalizeTitle(title), false, priority, dueDate, normalizedTags);
            repository.create(task);
            return id;
        }

        public void edit(int id, String newTitle, Integer newPriority, String newDueIso, String... newTags) {
            Optional<Task> optionalTask = repository.findById(id);
            if (optionalTask.isEmpty()) {
                throw new IllegalArgumentException("Task with id " + id + " does not exist.");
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
            if (optionalTask.isEmpty()) {
                throw new IllegalArgumentException("Task with id " + id + " does not exist.");
            }
            Task task = optionalTask.get();
            task.completed = completed;
            repository.update(task);
        }

        public List<TaskView> list(Boolean completed, Integer minPriority, Integer maxPriority, String tag, String dueBeforeIso, String dueAfterIso, String sortSpec) {
            LocalDate dueBefore = validator.parseDateOrNull(dueBeforeIso);
            LocalDate dueAfter = validator.parseDateOrNull(dueAfterIso);
            Predicate<Task> byCompletedPred = filters.byCompleted(completed);
            Predicate<Task> byTagPred = filters.byTag(tag);
            Predicate<Task> byPriorityPred = filters.byPriorityRange(minPriority, maxPriority);
            Predicate<Task> byDuePred = filters.byDueBounds(dueBefore, dueAfter);

            Comparator<Task> comparator = Optional.ofNullable(sortSpec)
                    .map(sortSpecString -> Sorters.parseCustomComparator(sortSpecString))
                    .orElseGet(sorters::defaultComparator);

            return repository.all().stream()
                    .filter(byCompletedPred.and(byTagPred).and(byPriorityPred).and(byDuePred))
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
                            Optional.ofNullable(taskView.dueIso).orElse(""),
                            Boolean.toString(taskView.completed),
                            taskView.tagsCsv
                    ))
                    .collect(Collectors.joining("\n"));
        }
    }

    static class Task {
        private final int id;
        private String title;
        private boolean completed;
        private int priority;
        private LocalDate dueDate;
        private Set<String> tags;

        Task(int id, String title, boolean completed, int priority, LocalDate dueDate, Set<String> tags) {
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

        Set<String> getTags() {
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

        static TaskView fromTask(Task task) {
            String dueIso = task.getDueDate() == null ? null : task.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE);
            String tagsCsv = String.join(",", task.getTags());
            return new TaskView(task.getId(), task.getTitle(), task.isCompleted(), task.getPriority(), dueIso, tagsCsv);
        }
    }

    static interface Repository {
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
                throw new IllegalArgumentException("Task with id " + t.getId() + " does not exist.");
            }
            store.put(t.getId(), t);
        }

        @Override
        public void delete(int id) {
            if (!store.containsKey(id)) {
                throw new IllegalArgumentException("Task with id " + id + " does not exist.");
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
        private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

        String normalizeTitle(String title) {
            if (title == null) {
                throw new IllegalArgumentException("Title cannot be null.");
            }
            String trimmedTitle = title.trim();
            if (trimmedTitle.isEmpty()) {
                throw new IllegalArgumentException("Title cannot be empty or blank.");
            }
            return trimmedTitle;
        }

        void validatePriority(int priority) {
            if (priority < 1 || priority > 5) {
                throw new IllegalArgumentException("Priority must be between 1 and 5.");
            }
        }

        LocalDate parseDateOrNull(String dueIso) {
            if (dueIso == null) {
                return null;
            }
            try {
                return LocalDate.parse(dueIso, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid date format: " + dueIso, e);
            }
        }

        SortedSet<String> normalizeTags(String... tags) {
            if (tags == null) {
                return new TreeSet<>();
            }
            return Arrays.stream(tags)
                    .map(String::trim)
                    .filter(tag -> !tag.isEmpty())
                    .map(String::toLowerCase)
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
            if (tag == null) {
                return task -> true;
            }
            String normalizedTag = tag.toLowerCase().trim();
            if (normalizedTag.isEmpty()) {
                return task -> true;
            }
            return task -> task.getTags().contains(normalizedTag);
        }

        Predicate<Task> byPriorityRange(Integer minP, Integer maxP) {
            if (minP == null && maxP == null) {
                return task -> true;
            }
            int min = minP != null ? minP : Integer.MIN_VALUE;
            int max = maxP != null ? maxP : Integer.MAX_VALUE;
            return task -> task.getPriority() >= min && task.getPriority() <= max;
        }

        Predicate<Task> byDueBounds(LocalDate before, LocalDate after) {
            if (before == null && after == null) {
                return task -> true;
            }
            return task -> {
                LocalDate taskDue = task.getDueDate();
                return (before == null || (taskDue != null && !taskDue.isAfter(before))) &&
                       (after == null || (taskDue != null && !taskDue.isBefore(after)));
            };
        }
    }

    static class Sorters {
        Comparator<Task> defaultComparator() {
            return Comparator.comparing((Function<Task, LocalDate>) Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()))
                    .thenComparing((Function<Task, Integer>) Task::getPriority).reversed()
                    .thenComparingInt(Task::getId);
        }

        static Comparator<Task> parseCustomComparator(String sortSpec) {
            // For simplicity, assume sortSpec is a comma-separated list of field:order (asc|desc)
            // Example: "priority:desc,due:asc,id:asc"
            Comparator<Task> comparator = null;
            for (String part : sortSpec.split(",")) {
                String[] split = part.split(":");
                if (split.length != 2) {
                    throw new IllegalArgumentException("Invalid sort specification part: " + part);
                }
                String field = split[0].trim();
                String order = split[1].trim();
                Comparator<Task> fieldComparator;
                switch (field) {
                    case "id":
                        fieldComparator = Comparator.comparingInt(Task::getId);
                        break;
                    case "title":
                        fieldComparator = Comparator.comparing(Task::getTitle);
                        break;
                    case "priority":
                        fieldComparator = Comparator.comparingInt(Task::getPriority).reversed();
                        break;
                    case "due":
                        fieldComparator = Comparator.comparing((Function<Task, LocalDate>) Task::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()));
                        break;
                    case "done":
                        fieldComparator = Comparator.comparing(Task::isCompleted);
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid sort field: " + field);
                }
                if ("asc".equalsIgnoreCase(order)) {
                    fieldComparator = fieldComparator;
                } else if ("desc".equalsIgnoreCase(order)) {
                    fieldComparator = fieldComparator.reversed();
                } else {
                    throw new IllegalArgumentException("Invalid sort order: " + order);
                }
                comparator = comparator == null ? fieldComparator : comparator.thenComparing(fieldComparator);
            }
            return comparator;
        }
    }

    public static void main(String[] args) {
        // Intentionally left blank to satisfy the requirement of returning immediately.
    }
}